package dev.kevin.kevconte.presentation

import dev.kevin.kevconte.domain.usecase.ObserveProgressUseCase
import dev.kevin.kevconte.presentation.feedback.Sounds
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class AppControllerTest {
    private val repo = FakeProgressRepository()
    private val sounds = RecordingSounds()
    private val haptics = RecordingHaptics()
    private val feedback = feedbackFor(repo, sounds, haptics)
    private val controller = AppController(ObserveProgressUseCase(repo), feedback, sounds)

    @Test
    fun `charge toute la banque de sons - un fichier manquant n'empeche rien`() =
        runTest {
            controller.loadSounds { path ->
                if (path.endsWith("${Sounds.VICTORY}.wav")) error("absent") else path.encodeToByteArray()
            }
            assertTrue(controller.isLoaded)
            assertEquals(Sounds.ALL.size - 1, sounds.loaded.size)
            assertEquals("files/sons/chute.wav", sounds.loaded[Sounds.CHUTE]?.decodeToString())
        }

    @Test
    fun `la musique suit le reglage de volume et se coupe a zero`() =
        runTest(UnconfinedTestDispatcher()) {
            val job = launch { controller.followMusic() }
            assertEquals(Sounds.MUSIC, sounds.looping?.first)
            repo.update { it.copy(settings = it.settings.copy(music = 0.0)) }
            assertNull(sounds.looping)
            repo.update { it.copy(settings = it.settings.copy(music = 0.3)) }
            assertEquals(0.3f, sounds.looping?.second)
            job.cancel()
        }

    @Test
    fun `l'arriere-plan suspend le son`() {
        controller.onBackground(true)
        assertTrue(sounds.suspended)
        controller.onBackground(false)
        assertFalse(sounds.suspended)
        controller.uiTap()
        assertEquals(Sounds.UI, sounds.played.last())
    }

    @Test
    fun `chaque evenement du plateau a son bruit et sa vibration`() {
        feedback.deal()
        feedback.pick()
        feedback.swap()
        feedback.pinned()
        feedback.tell(2)
        feedback.tell(99)
        feedback.told(true)
        feedback.told(false)
        feedback.undo()
        feedback.hint()
        feedback.win()
        feedback.lose()
        feedback.star(1)
        feedback.chest()
        assertEquals(
            listOf(
                Sounds.DEAL,
                Sounds.PICK,
                Sounds.SWAP,
                Sounds.PINNED,
                Sounds.tell(2),
                Sounds.tell(Sounds.TELL_STEPS - 1),
                Sounds.CHUTE,
                Sounds.STOP,
                Sounds.UNDO,
                Sounds.HINT,
                Sounds.VICTORY,
                Sounds.DEFEAT,
                Sounds.star(1),
                Sounds.CHEST,
            ),
            sounds.played,
        )
        // La donne ne vibre pas : elle arrive sans geste du joueur.
        assertEquals(sounds.played.size - 1, haptics.calls.size)
    }

    @Test
    fun `sans vibrations seuls les sons restent`() {
        repo.update { it.copy(settings = it.settings.copy(haptics = false)) }
        feedback.swap()
        feedback.win()
        feedback.ui()
        assertEquals(3, sounds.played.size)
        assertTrue(haptics.calls.isEmpty())
    }

    @Test
    fun `tous les sons de la banque ont un nom distinct`() {
        assertEquals(Sounds.ALL.size, Sounds.ALL.toSet().size)
    }
}
