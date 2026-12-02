package dev.kevin.kevconte.android

import android.content.Intent
import android.graphics.Bitmap
import android.os.SystemClock
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import dev.kevin.kevconte.domain.campaign.Campaign
import dev.kevin.kit.i18n.AppLanguage
import dev.kevin.kit.i18n.LanguagePreference
import dev.kevin.kit.ui.AndroidStore
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

/**
 * Parcours complet sur un vrai Android : accueil, premier conte gagné d'un toucher, contes suivants,
 * image clouée, récit raté puis corrigé, retour système (pause), reprise après fermeture, recueil et réglages.
 * Mesure le temps jusqu'au premier geste et prend une capture à chaque étape (récupérées par la CI).
 */
@RunWith(AndroidJUnit4::class)
class GameJourneyTest {
    @get:Rule
    val rule = createEmptyComposeRule()

    private lateinit var scenario: ActivityScenario<MainActivity>
    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private val context = instrumentation.targetContext
    private var launchedAt = 0L

    @Before
    fun launch() {
        context
            .getSharedPreferences("kevconte", 0)
            .edit()
            .clear()
            .commit()
        // L'émulateur de la CI est en anglais : le parcours se joue dans la langue d'origine.
        LanguagePreference(AndroidStore(context, "kevconte")).select(AppLanguage.FRENCH)
        launchedAt = SystemClock.elapsedRealtime()
        scenario = ActivityScenario.launch(Intent(context, MainActivity::class.java).putExtra(MainActivity.EXTRA_FAST, true))
    }

    @After
    fun close() = scenario.close()

    private fun ComposeTestRule.exists(tag: String) = onAllNodes(hasTestTag(tag)).fetchSemanticsNodes().isNotEmpty()

    private fun ComposeTestRule.waitTag(tag: String) = waitUntil(TIMEOUT) { exists(tag) }

    private fun ComposeTestRule.waitGone(tag: String) = waitUntil(TIMEOUT) { !exists(tag) }

    private fun ComposeTestRule.tap(tag: String) {
        waitTag(tag)
        onNodeWithTag(tag).performClick()
        waitForIdle()
    }

    private fun capture(name: String) {
        rule.waitForIdle()
        val shot: Bitmap = instrumentation.uiAutomation.takeScreenshot() ?: return
        val dir = File(context.getExternalFilesDir(null), "captures").apply { mkdirs() }
        File(dir, "$name.png").outputStream().use { shot.compress(Bitmap.CompressFormat.PNG, PNG_QUALITY, it) }
    }

    /** Les échanges (case de départ, case d'arrivée) qui remettent [order] dans l'ordre. */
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

    private fun swap(move: Pair<Int, Int>) {
        rule.tap("case-${move.first}")
        rule.tap("case-${move.second}")
    }

    private fun win(number: Int) {
        swaps(Campaign.level(number).start).forEach(::swap)
        rule.tap("raconter")
        rule.waitTag("victoire")
    }

    @Test
    fun deLAccueilAuSixiemeConte() {
        // Premier geste : accueil, un bouton, le plateau. Moins de dix secondes, deux écrans.
        rule.waitTag("ecran-accueil")
        capture("01-accueil")
        rule.tap("jouer")
        rule.waitTag("case-0")
        val firstGesture = SystemClock.elapsedRealtime() - launchedAt
        assertTrue("Premier geste possible après $firstGesture ms", firstGesture < FIRST_GESTURE_MS)
        capture("02-conte-1")
        rule.tap("raconter")
        rule.waitTag("victoire")
        capture("03-victoire")
        rule.tap("suivant")
        rule.waitGone("victoire")

        // Conte 2 : toucher l'image clouée l'explique.
        rule.tap("case-0")
        capture("04-cloue")
        win(2)
        rule.tap("suivant")
        rule.waitGone("victoire")
        win(LAST_LESSON - 1)
        rule.tap("suivant")
        rule.waitGone("victoire")
        capture("05-conte-4")
        win(LAST_LESSON)
        rule.tap("suivant")
        rule.waitGone("victoire")

        // Conte 5 : récit raté, expliqué, corrigé.
        rule.tap("raconter")
        rule.waitTag("echec")
        capture("06-echec")
        rule.tap("corriger")
        rule.waitGone("echec")
        win(FAIL_LEVEL)
        rule.tap("suivant")
        rule.waitGone("victoire")

        // Conte 6 : un échange, retour système (pause), puis l'appli se ferme et reprend la partie.
        val six = swaps(Campaign.level(FAIL_LEVEL + 1).start)
        swap(six.first())
        scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        rule.waitTag("pause-fenetre")
        capture("07-pause")
        rule.tap("accueil")
        rule.waitTag("ecran-accueil")
        capture("08-accueil-en-cours")
        scenario.recreate()
        rule.waitTag("ecran-accueil")
        rule.tap("jouer")
        rule.waitTag("ecran-partie")
        capture("09-reprise")
        // Les échanges qui restent suffisent : la partie a bien repris là où elle en était.
        six.drop(1).forEach(::swap)
        rule.tap("raconter")
        rule.waitTag("victoire")
        rule.tap("victoire-accueil")
        rule.waitTag("ecran-accueil")

        // Recueil et réglages.
        rule.tap("carnet")
        rule.waitTag("ecran-carnet")
        capture("10-recueil")
        rule.tap("retour")
        rule.waitTag("ecran-accueil")
        rule.tap("reglages")
        rule.waitTag("ecran-reglages")
        capture("11-reglages")
        rule.tap("retour")
        rule.waitTag("ecran-accueil")
    }

    private companion object {
        const val TIMEOUT = 30_000L
        const val PNG_QUALITY = 100
        const val FIRST_GESTURE_MS = 10_000L
        const val LAST_LESSON = 4
        const val FAIL_LEVEL = 5
    }
}
