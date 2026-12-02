package dev.kevin.kevconte.game

import dev.kevin.kevconte.FakeProgressRepository
import dev.kevin.kevconte.domain.campaign.Campaign
import dev.kevin.kevconte.domain.campaign.Daily
import dev.kevin.kevconte.domain.campaign.Feature
import dev.kevin.kevconte.domain.campaign.Lesson
import dev.kevin.kevconte.domain.model.DailyProgress
import dev.kevin.kevconte.domain.model.Progress
import dev.kevin.kevconte.domain.model.Status
import dev.kevin.kevconte.domain.session.Hint
import dev.kevin.kevconte.domain.session.SavedRun
import dev.kevin.kevconte.domain.usecase.ObserveProgressUseCase
import dev.kevin.kevconte.domain.usecase.RecordDailyWinUseCase
import dev.kevin.kevconte.domain.usecase.RecordWinUseCase
import dev.kevin.kevconte.domain.usecase.SaveDailyRunUseCase
import dev.kevin.kevconte.domain.usecase.SaveRunUseCase
import dev.kevin.kevconte.scene.Timing
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** Enregistre les sons demandés, dans l'ordre. */
private class RecordingFeedback : BoardFeedback {
    val log = ArrayList<String>()

    override fun deal() = log.add("deal").let { }

    override fun pick() = log.add("pick").let { }

    override fun swap() = log.add("swap").let { }

    override fun pinned() = log.add("pinned").let { }

    override fun tell(step: Int) = log.add("tell$step").let { }

    override fun told(right: Boolean) = log.add(if (right) "chute" else "stop").let { }

    override fun undo() = log.add("undo").let { }

    override fun hint() = log.add("hint").let { }

    override fun win() = log.add("win").let { }

    override fun lose() = log.add("lose").let { }
}

@OptIn(ExperimentalCoroutinesApi::class)
class GameControllerTest {
    private val feedback = RecordingFeedback()

    private fun TestScope.controller(
        mode: GameMode,
        repo: FakeProgressRepository = FakeProgressRepository(),
        timing: Timing = Timing.INSTANT,
    ): GameController {
        val deps =
            GameDeps(
                ObserveProgressUseCase(repo),
                SaveRunUseCase(repo),
                SaveDailyRunUseCase(repo),
                RecordWinUseCase(repo),
                RecordDailyWinUseCase(repo),
                feedback,
                timing,
                clock = { currentTime },
            )
        return GameController(mode, deps, backgroundScope).also { settle() }
    }

    private fun TestScope.settle() {
        advanceTimeBy(60_000)
        runCurrent()
    }

    private fun TestScope.send(
        c: GameController,
        vararg events: GameEvent,
    ) {
        events.forEach(c::onEvent)
        settle()
    }

    /** Remet l'ordre juste par échanges, case après case. */
    private fun TestScope.solve(c: GameController) {
        for (slot in 0 until c.level.size) {
            val order = c.state.value.game.order
            if (order[slot] != slot) send(c, GameEvent.Dropped(order.indexOf(slot), slot))
        }
    }

    @Test
    fun `le premier conte se gagne d'un toucher sur Raconter`() =
        runTest {
            val repo = FakeProgressRepository()
            val c = controller(GameMode.Route(1), repo)
            assertEquals(Lesson.TELL, c.state.value.lesson)
            assertEquals(Pointer.Tell, c.state.value.pointAt)
            assertEquals(Feature.FIVE, c.state.value.upcoming)
            send(c, GameEvent.TellClicked)
            val won = assertIs<Overlay.Won>(c.state.value.overlay)
            assertEquals(3, won.stars)
            assertEquals(9, won.toChest)
            assertEquals(-1, won.chest)
            assertEquals(c.level.story.title, won.story)
            assertEquals(
                c.level.story.panels
                    .last()
                    .caption,
                won.chute,
            )
            assertTrue(won.title in 0 until GameController.VICTORY_TITLES)
            assertEquals(Status.WON, c.state.value.game.status)
            assertEquals(2, repo.progress.value.level)
            assertNull(repo.progress.value.run)
            val tells = (0 until c.level.size).map { "tell$it" }
            assertEquals(listOf("deal") + tells + listOf("chute", "win"), feedback.log)
        }

    @Test
    fun `le deuxieme conte montre l'echange a faire`() =
        runTest {
            val c = controller(GameMode.Route(2))
            val n = c.level.size
            assertEquals(Lesson.SWAP, c.state.value.lesson)
            assertEquals(Pointer.Drag(n - 1, n - 2), c.state.value.pointAt)
            send(c, GameEvent.DragStarted(n - 1), GameEvent.Dropped(n - 1, n - 2))
            assertEquals(Pointer.Tell, c.state.value.pointAt)
            assertTrue(c.state.value.canUndo)
            assertEquals(listOf("deal", "pick", "swap"), feedback.log)
        }

    @Test
    fun `toucher puis toucher echange deux images`() =
        runTest {
            val repo = FakeProgressRepository(Progress(level = 3))
            val c = controller(GameMode.Route(3), repo)
            assertNull(c.state.value.pointAt)
            val order = c.state.value.game.order
            send(c, GameEvent.SlotTapped(1))
            assertEquals(1, c.state.value.selected)
            send(c, GameEvent.SlotTapped(1))
            assertNull(c.state.value.selected)
            send(c, GameEvent.SlotTapped(1), GameEvent.SlotTapped(2))
            assertNull(c.state.value.selected)
            assertEquals(order[2], c.state.value.game.order[1])
            assertEquals(
                listOf(1 * 8 + 2),
                repo.progress.value.run
                    ?.moves,
            )
            send(c, GameEvent.SlotTapped(99))
            assertNull(c.state.value.selected)
        }

    @Test
    fun `une image clouee tremble et le dit`() =
        runTest {
            val c = controller(GameMode.Route(3), FakeProgressRepository(Progress(level = 3)))
            send(c, GameEvent.SlotTapped(0))
            assertEquals(PinnedTap(0, 1), c.state.value.pinned)
            send(c, GameEvent.DragStarted(0))
            assertEquals(PinnedTap(0, 2), c.state.value.pinned)
            send(c, GameEvent.SlotTapped(1), GameEvent.SlotTapped(0))
            assertEquals(PinnedTap(0, 3), c.state.value.pinned)
            assertNull(c.state.value.selected)
            send(c, GameEvent.Dropped(2, 0))
            assertEquals(PinnedTap(0, 4), c.state.value.pinned)
            assertEquals(listOf("deal", "pinned", "pinned", "pick", "pinned", "pinned"), feedback.log)
        }

    @Test
    fun `un glisse lache hors de la grille ne change rien`() =
        runTest {
            val c = controller(GameMode.Route(3), FakeProgressRepository(Progress(level = 3)))
            val order = c.state.value.game.order
            send(c, GameEvent.SlotTapped(1), GameEvent.Dropped(1, null))
            assertNull(c.state.value.selected)
            send(c, GameEvent.Dropped(2, 2))
            assertEquals(order, c.state.value.game.order)
            assertFalse(c.state.value.canUndo)
        }

    @Test
    fun `un recit rate s'arrete sur l'image fautive puis on corrige`() =
        runTest {
            val repo = FakeProgressRepository(Progress(level = 4))
            val c = controller(GameMode.Route(4), repo, Timing())
            assertEquals(Lesson.STOP, c.state.value.lesson)
            send(c, GameEvent.TellClicked)
            val lost = assertIs<Overlay.Lost>(c.state.value.overlay)
            assertEquals(lost.contradiction, c.state.value.clash)
            assertEquals(
                1,
                repo.progress.value.run
                    ?.fails,
            )
            assertEquals("stop", feedback.log[feedback.log.size - 2])
            assertEquals("lose", feedback.log.last())
            // Pendant la fenêtre, le plateau ne répond pas.
            send(c, GameEvent.SlotTapped(1), GameEvent.TellClicked, GameEvent.HintClicked)
            assertNull(c.state.value.selected)
            send(c, GameEvent.FixClicked)
            assertEquals(Overlay.None, c.state.value.overlay)
            assertNotNull(c.state.value.clash)
            assertNull(c.scene.telling(currentTime))
            solve(c)
            assertNull(c.state.value.clash)
            send(c, GameEvent.TellClicked)
            assertEquals(2, assertIs<Overlay.Won>(c.state.value.overlay).stars)
        }

    @Test
    fun `l'indice explique sans deplacer et coute une etoile`() =
        runTest {
            val repo = FakeProgressRepository(Progress(level = 5))
            val c = controller(GameMode.Route(5), repo)
            val order = c.state.value.game.order
            send(c, GameEvent.HintClicked)
            assertIs<Hint.Explain>(c.state.value.hint)
            assertEquals(order, c.state.value.game.order)
            assertEquals(
                1,
                repo.progress.value.run
                    ?.hints,
            )
            send(c, GameEvent.HintDismissed)
            assertNull(c.state.value.hint)
            solve(c)
            send(c, GameEvent.HintClicked)
            assertEquals(Hint.Ready, c.state.value.hint)
            send(c, GameEvent.TellClicked)
            assertEquals(1, assertIs<Overlay.Won>(c.state.value.overlay).stars)
            assertEquals(
                listOf(1),
                repo.progress.value.stars
                    .takeLast(1),
            )
        }

    @Test
    fun `annuler revient en arriere meme apres un recit rate`() =
        runTest {
            val repo = FakeProgressRepository(Progress(level = 6))
            val c = controller(GameMode.Route(6), repo, Timing())
            val order = c.state.value.game.order
            send(c, GameEvent.UndoClicked)
            assertEquals(listOf("deal"), feedback.log.distinct())
            // Un échange qui laisse l'ordre faux.
            val swaps = listOf(1 to 2, 2 to 3, 1 to 3)
            val (a, b) =
                swaps.first { (x, y) ->
                    order.toMutableList().apply {
                        this[x] = order[y]
                        this[y] = order[x]
                    } != order.sorted()
                }
            send(c, GameEvent.Dropped(a, b), GameEvent.TellClicked)
            assertIs<Overlay.Lost>(c.state.value.overlay)
            c.onEvent(GameEvent.UndoClicked)
            settle()
            assertEquals(order, c.state.value.game.order)
            assertEquals(Overlay.None, c.state.value.overlay)
            assertFalse(c.state.value.canUndo)
            // Le récit raté reste compté.
            assertEquals(SavedRun(emptyList(), undos = 1, fails = 1), repo.progress.value.run)
            assertTrue("undo" in feedback.log)
        }

    @Test
    fun `recommencer redonne les images et efface l'aide`() =
        runTest {
            val repo = FakeProgressRepository(Progress(level = 7))
            val c = controller(GameMode.Route(7), repo)
            val order = c.state.value.game.order
            send(c, GameEvent.HintClicked, GameEvent.Dropped(1, 2), GameEvent.RestartClicked)
            assertEquals(order, c.state.value.game.order)
            assertNull(c.state.value.hint)
            assertNull(repo.progress.value.run)
            assertEquals(2, feedback.log.count { it == "deal" })
        }

    @Test
    fun `pause et reprise`() =
        runTest {
            val c = controller(GameMode.Route(3), FakeProgressRepository(Progress(level = 3)))
            send(c, GameEvent.PauseClicked)
            assertEquals(Overlay.Pause, c.state.value.overlay)
            send(c, GameEvent.PauseClicked, GameEvent.FixClicked, GameEvent.Dropped(1, 2))
            assertEquals(Overlay.Pause, c.state.value.overlay)
            assertFalse(c.state.value.canUndo)
            send(c, GameEvent.ResumeClicked, GameEvent.ResumeClicked, GameEvent.NextClicked, GameEvent.HomeClicked)
            assertEquals(Overlay.None, c.state.value.overlay)
        }

    @Test
    fun `la partie sauvegardee reprend sur son niveau seulement`() =
        runTest {
            val saved = SavedRun(listOf(1 * 8 + 2), hints = 1)
            val c = controller(GameMode.Route(3), FakeProgressRepository(Progress(level = 3, run = saved)))
            assertTrue(c.state.value.canUndo)
            val other = controller(GameMode.Route(2), FakeProgressRepository(Progress(level = 3, run = saved)))
            assertFalse(other.state.value.canUndo)
        }

    @Test
    fun `le dixieme conte ouvre un coffre`() =
        runTest {
            val repo = FakeProgressRepository(Progress(level = 10, stars = List(9) { 3 }))
            val c = controller(GameMode.Route(10), repo)
            solve(c)
            send(c, GameEvent.TellClicked)
            val won = assertIs<Overlay.Won>(c.state.value.overlay)
            assertEquals(0, won.chest)
            assertEquals(0, won.toChest)
            assertEquals(Feature.FIVE, won.unlocks)
        }

    @Test
    fun `apres la route on ne compte plus les coffres`() =
        runTest {
            val c = controller(GameMode.Route(Campaign.LEVELS + 1), FakeProgressRepository(Progress(level = 61)))
            assertNull(c.state.value.upcoming)
            solve(c)
            send(c, GameEvent.TellClicked)
            val won = assertIs<Overlay.Won>(c.state.value.overlay)
            assertEquals(-1, won.chest)
            assertEquals(0, won.toChest)
        }

    @Test
    fun `le conte du jour fait avancer la serie`() =
        runTest {
            val day = 20_800L
            val repo = FakeProgressRepository(Progress(level = 8, daily = DailyProgress(lastWin = day - 1, streak = 2)))
            val c = controller(GameMode.Daily(day), repo)
            assertEquals(Daily.PANELS, c.level.size)
            assertNull(c.state.value.lesson)
            assertNull(c.state.value.upcoming)
            send(c, GameEvent.Dropped(0, 1))
            assertEquals(day, repo.progress.value.daily.runDay)
            assertNotNull(repo.progress.value.daily.run)
            val again = controller(GameMode.Daily(day), repo)
            assertTrue(again.state.value.canUndo)
            solve(again)
            send(again, GameEvent.TellClicked)
            val won = assertIs<Overlay.Won>(again.state.value.overlay)
            assertEquals(3, won.streak)
            assertEquals(-1, won.chest)
            assertNull(won.unlocks)
            assertNull(repo.progress.value.daily.run)
            assertEquals(8, repo.progress.value.level)
        }

    @Test
    fun `la frise resolue reste a l'ecran un instant avant la fenetre de victoire`() =
        runTest {
            val c = controller(GameMode.Route(1), timing = Timing())
            c.onEvent(GameEvent.TellClicked)
            runCurrent()
            advanceTimeBy(c.scene.settleAt - currentTime + 1)
            runCurrent()
            // Récit fini : la frise résolue reste seule à l'écran un moment.
            assertEquals(Overlay.None, c.state.value.overlay)
            advanceTimeBy(Timing().solvedHoldMs)
            runCurrent()
            assertIs<Overlay.Won>(c.state.value.overlay)
        }
}
