package dev.kevin.kevconte

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.compose.LocalLifecycleOwner
import dev.kevin.kevconte.di.appModules
import dev.kevin.kevconte.domain.campaign.Campaign
import dev.kevin.kevconte.domain.campaign.Daily
import dev.kevin.kevconte.domain.model.Level
import dev.kevin.kevconte.domain.model.Progress
import dev.kevin.kevconte.domain.repository.ProgressRepository
import dev.kevin.kevconte.domain.usecase.TodayUseCase
import dev.kevin.kevconte.presentation.AppConfig
import dev.kevin.kevconte.presentation.home.HomeViewModel
import dev.kevin.kit.i18n.AppLanguage
import dev.kevin.kit.i18n.LanguagePreference
import dev.kevin.kit.save.MemoryStore
import dev.kevin.kit.ui.NoHaptics
import dev.kevin.kit.ui.NoSounds
import dev.kevin.kit.ui.PlatformServices
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.minutes

/**
 * Parcours de l'interface complète (bureau, écran de téléphone en portrait) : du premier lancement au
 * premier coffre, avec récit raté puis corrigé, pause, reprise, indice, conte du jour, recueil et réglages.
 * Puis les contrôles d'ergonomie de la grille QA : écrans avant de jouer, taille des cibles, place du
 * bouton principal, aucun toucher sans effet.
 */
@OptIn(ExperimentalTestApi::class)
class AppJourneyTest {
    @BeforeTest
    fun start() {
        stopKoin()
        // La CI tourne en anglais : le parcours se joue dans la langue d'origine.
        val store = MemoryStore()
        LanguagePreference(store).select(AppLanguage.FRENCH)
        startKoin {
            modules(
                appModules(
                    PlatformServices(store, NoHaptics, NoSounds, edgeSwipeBack = false),
                    AppConfig(fast = true, version = "test"),
                ),
            )
        }
    }

    @AfterTest
    fun stop() = stopKoin()

    private val progress: Progress
        get() =
            GlobalContext
                .get()
                .get<ProgressRepository>()
                .progress.value

    private fun ComposeUiTest.exists(tag: String) = onAllNodes(hasTestTag(tag)).fetchSemanticsNodes().isNotEmpty()

    private fun ComposeUiTest.waitTag(tag: String) = waitUntil(timeoutMillis = TIMEOUT) { exists(tag) }

    private fun ComposeUiTest.waitGone(tag: String) = waitUntil(timeoutMillis = TIMEOUT) { !exists(tag) }

    /** Touche un bouton ; [scroll] l'amène d'abord à l'écran quand il vit dans un écran qui défile. */
    private fun ComposeUiTest.tap(
        tag: String,
        scroll: Boolean = false,
    ) {
        waitTag(tag)
        if (scroll) onNodeWithTag(tag).performScrollTo()
        onNodeWithTag(tag).performClick()
        waitForIdle()
    }

    /** Les échanges (case de départ, case d'arrivée) qui remettent [order] dans l'ordre, case après case. */
    private fun swaps(order: List<Int>): List<Pair<Int, Int>> {
        val o = order.toMutableList()
        val out = ArrayList<Pair<Int, Int>>()
        for (slot in o.indices) {
            if (o[slot] == slot) continue
            val from = o.indexOf(slot)
            out += from to slot
            o[from] = o[slot]
            o[slot] = slot
        }
        return out
    }

    /** Échange deux images d'un toucher sur chacune. */
    private fun ComposeUiTest.swap(move: Pair<Int, Int>) {
        tap("case-${move.first}")
        tap("case-${move.second}")
    }

    /** Remet les images dans l'ordre puis fait raconter le griot, jusqu'à la victoire. */
    private fun ComposeUiTest.win(
        level: Level,
        order: List<Int> = level.start,
    ) {
        swaps(order).forEach { swap(it) }
        tap("raconter")
        waitTag("victoire")
    }

    @Test
    fun `du premier lancement au premier coffre - puis conte du jour - recueil et reglages`() =
        runComposeUiTest(testTimeout = TEST_TIMEOUT) {
            setContent { Phone { App() } }
            firstLevels()
            failThenFix()
            pauseThenResume()
            reachFirstChest()
            dailyRun()
            albumAndSettings()
        }

    /** Un écran, un bouton : le premier conte est déjà dans l'ordre, un toucher sur « Raconter » le gagne. */
    private fun ComposeUiTest.firstLevels() {
        waitTag("ecran-accueil")
        assertFalse(exists("jour"))
        tap("jouer")
        waitTag("ecran-partie")
        assertTrue(exists("conseil"))
        tap("raconter")
        waitTag("victoire")
        assertTrue(exists("chute"))
        assertEquals(2, progress.level)
        assertEquals(listOf(3), progress.stars)
        next()

        // Conte 2 : la première image est clouée ; la toucher le dit, sans rien changer.
        tap("case-0")
        assertTrue(exists("conseil"))
        assertNull(progress.run)
        for (n in 2..LAST_LESSON) {
            win(Campaign.level(n))
            next()
        }
    }

    /** Conte 5 (corsé) : un récit raté s'explique ; on corrige, on gagne avec deux étoiles. */
    private fun ComposeUiTest.failThenFix() {
        val five = Campaign.level(LAST_LESSON + 1)
        tap("raconter")
        waitTag("echec")
        assertEquals(1, progress.run?.fails)
        tap("corriger")
        waitGone("echec")
        win(five)
        assertEquals(2, progress.stars.last())
        next()
    }

    /** Conte 6 : un indice, un échange, pause, accueil ; la partie est gardée et reprend là où elle en était. */
    private fun ComposeUiTest.pauseThenResume() {
        val level = Campaign.level(LAST_LESSON + 2)
        val moves = swaps(level.start)
        val first = moves.first()
        // Les images sont mélangées : l'indice montre deux images dans le mauvais ordre et coûte une étoile.
        tap("indice")
        waitUntil(timeoutMillis = TIMEOUT) { progress.run?.hints == 1 }
        swap(first)
        tap("pause")
        waitTag("pause-fenetre")
        tap("reprendre")
        waitGone("pause-fenetre")
        tap("pause")
        tap("accueil")
        waitTag("ecran-accueil")
        assertEquals(listOf(first.first * Level.MAX_PANELS + first.second), progress.run?.moves)
        assertEquals(progress.level > HomeViewModel.DAILY_FROM, exists("jour"))
        tap("jouer")
        waitTag("ecran-partie")
        moves.drop(1).forEach { swap(it) }
        tap("raconter")
        waitTag("victoire")
        assertEquals(1, progress.stars.last())
        next()
    }

    /** Jusqu'au conte 10 : le coffre de la première veillée s'ouvre. */
    private fun ComposeUiTest.reachFirstChest() {
        for (n in LAST_LESSON + 3..Campaign.STAGE) {
            win(Campaign.level(n))
            if (n < Campaign.STAGE) next()
        }
        assertTrue(exists("coffre"))
        assertEquals(Campaign.STAGE + 1, progress.level)
        tap("victoire-accueil")
        waitTag("ecran-accueil")
    }

    /** Conte du jour : une victoire fait naître la série, puis il se ferme jusqu'à demain. */
    private fun ComposeUiTest.dailyRun() {
        val day = GlobalContext.get().get<TodayUseCase>()()
        tap("jour")
        waitTag("ecran-partie")
        win(Daily.level(day))
        assertEquals(1, progress.daily.streak)
        tap("suivant")
        waitTag("ecran-accueil")
        tap("jour")
        assertTrue(exists("ecran-accueil"))
    }

    private fun ComposeUiTest.albumAndSettings() {
        tap("carnet")
        waitTag("ecran-carnet")
        assertTrue(exists("veillee-0"))
        tap("retour")
        waitTag("ecran-accueil")
        tap("reglages")
        waitTag("ecran-reglages")
        tap("vibrations", scroll = true)
        assertFalse(progress.settings.haptics)
        tap("retour")
        waitTag("ecran-accueil")
    }

    private fun ComposeUiTest.next() {
        tap("suivant")
        waitGone("victoire")
    }

    @Test
    fun `ergonomie - un seul ecran avant de jouer - bouton principal sous le pouce - cibles d'au moins 44 dp`() =
        runComposeUiTest(testTimeout = TEST_TIMEOUT) {
            setContent { Phone { App() } }
            waitTag("ecran-accueil")

            // Le bouton principal : au moins 240 x 52 dp, centré entre 72 et 79 % de la hauteur.
            val play = onNodeWithTag("jouer").fetchSemanticsNode()
            assertTrue(play.size.width >= MAIN_WIDTH && play.size.height >= MAIN_HEIGHT, "bouton principal : ${play.size}")
            val center = play.boundsInRoot.center.y / PHONE_HEIGHT
            assertTrue(center in MAIN_FROM..MAIN_TO, "bouton principal à ${center * PERCENT} % de la hauteur")
            assertTargets("accueil")

            // Un toucher, et on joue : le plateau est le deuxième écran.
            tap("jouer")
            waitTag("ecran-partie")
            assertTrue(exists("case-0"))
            assertTargets("conte 1")
            tap("pause")
            waitTag("pause-fenetre")
            assertTargets("pause")
            tap("reprendre")
            tap("raconter")
            waitTag("victoire")
            assertTargets("victoire")
        }

    @Test
    fun `ergonomie - les cibles restent assez grandes sur les contes les plus longs`() =
        runComposeUiTest(testTimeout = TEST_TIMEOUT) {
            setContent { Phone { App() } }
            waitTag("ecran-accueil")
            for (level in listOf(Campaign.STAGE * 2, Campaign.STAGE * 4, Campaign.LEVELS)) {
                GlobalContext.get().get<ProgressRepository>().update { Progress(level = level, stars = List(level - 1) { 1 }) }
                waitForIdle()
                tap("jouer")
                waitTag("ecran-partie")
                assertTrue(exists("case-${Campaign.level(level).size - 1}"))
                assertTargets("conte $level")
                // Les images sont mélangées : le griot s'arrête, la fenêtre d'échec reste lisible.
                tap("raconter")
                waitTag("echec")
                assertTargets("échec du conte $level")
                tap("rejouer")
                waitGone("echec")
                tap("pause")
                tap("accueil")
                waitTag("ecran-accueil")
            }
        }

    @Test
    fun `aucun toucher sans effet a l'accueil - chaque bouton mene quelque part`() =
        runComposeUiTest(testTimeout = TEST_TIMEOUT) {
            GlobalContext.get().get<ProgressRepository>().update { Progress(level = 8, stars = List(7) { 2 }) }
            setContent { Phone { App() } }
            waitTag("ecran-accueil")
            val clickable = onAllNodes(hasClickAction()).fetchSemanticsNodes().size
            val destinations =
                listOf("jouer" to "ecran-partie", "jour" to "ecran-partie", "carnet" to "ecran-carnet", "reglages" to "ecran-reglages")
            assertEquals(destinations.size, clickable)
            destinations.forEach { (button, screen) ->
                tap(button)
                waitTag(screen)
                if (screen == "ecran-partie") {
                    tap("pause")
                    tap("accueil")
                } else {
                    tap("retour")
                }
                waitTag("ecran-accueil")
            }
        }

    /** Toute cible tactile à l'écran mesure au moins 44 dp dans ses deux dimensions. */
    private fun ComposeUiTest.assertTargets(where: String) {
        waitForIdle()
        val nodes = onAllNodes(hasClickAction()).fetchSemanticsNodes()
        assertTrue(nodes.isNotEmpty(), "$where : aucune cible")
        nodes.forEach { node ->
            val size = node.size
            assertTrue(size.width >= MIN_TARGET && size.height >= MIN_TARGET, "$where : cible de ${size.width} x ${size.height} dp")
        }
    }

    private companion object {
        const val TIMEOUT = 20_000L
        const val LAST_LESSON = 4
        const val MIN_TARGET = 44
        const val MAIN_WIDTH = 240
        const val MAIN_HEIGHT = 52
        const val MAIN_FROM = 0.72f
        const val MAIN_TO = 0.79f
        const val PERCENT = 100
        val TEST_TIMEOUT = 5.minutes
    }
}

private const val PHONE_WIDTH = 360
private const val PHONE_HEIGHT = 800

/** Cycle de vie « au premier plan » : la fenêtre de bureau le fournit, pas l'hôte de test. */
private class ResumedOwner : LifecycleOwner {
    private val registry = LifecycleRegistry.createUnsafe(this)
    override val lifecycle: Lifecycle get() = registry

    init {
        registry.currentState = Lifecycle.State.RESUMED
    }
}

/** L'appli dans un petit écran de téléphone en portrait, 360 x 800 dp (densité 1 : un pixel vaut un dp). */
@Composable
private fun Phone(content: @Composable () -> Unit) {
    val owner = remember { ResumedOwner() }
    CompositionLocalProvider(LocalLifecycleOwner provides owner) {
        Box(Modifier.size(PHONE_WIDTH.dp, PHONE_HEIGHT.dp)) { content() }
    }
}
