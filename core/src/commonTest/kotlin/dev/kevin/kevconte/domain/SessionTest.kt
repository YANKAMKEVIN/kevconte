package dev.kevin.kevconte.domain

import dev.kevin.kevconte.SUN_AND_POT
import dev.kevin.kevconte.domain.model.MoveResult
import dev.kevin.kevconte.domain.model.Status
import dev.kevin.kevconte.domain.model.TellResult
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.session.GameSession
import dev.kevin.kevconte.domain.session.Hint
import dev.kevin.kevconte.domain.session.SavedRun
import dev.kevin.kevconte.level
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SessionTest {
    private val start = listOf(0, 3, 2, 1)

    @Test
    fun `chaque echange est garde pour annuler et sauvegarder`() {
        val s = GameSession(level(start = start))
        assertFalse(s.canUndo)
        assertIs<MoveResult.Moved>(s.swap(1, 3))
        assertEquals(listOf(1 * 8 + 3), s.moves)
        assertTrue(s.canUndo)
        assertTrue(s.undo())
        assertEquals(start, s.state.order)
        assertEquals(1, s.undos)
        assertFalse(s.undo())
        assertEquals(MoveResult.Ignored, s.swap(2, 2))
        assertTrue(s.moves.isEmpty())
    }

    @Test
    fun `une partie sauvegardee reprend la ou elle en etait`() {
        val s = GameSession(level(start = start), SavedRun(listOf(1 * 8 + 2), undos = 2, hints = 1, fails = 3))
        assertEquals(listOf(0, 2, 3, 1), s.state.order)
        assertEquals(SavedRun(listOf(10), 2, 1, 3), s.snapshot())
        assertTrue(s.canUndo)
    }

    @Test
    fun `une sauvegarde abimee s'arrete au premier echange impossible`() {
        val s = GameSession(level(start = start, pinned = setOf(0)), SavedRun(listOf(1 * 8 + 3, 0 * 8 + 1, 2 * 8 + 3)))
        assertEquals(listOf(0, 1, 2, 3), s.state.order)
        assertEquals(listOf(11), s.moves)
    }

    @Test
    fun `raconter un ordre faux compte un recit rate et la partie continue`() {
        val s = GameSession(level(start = start))
        assertIs<TellResult.Wrong>(s.tell())
        assertEquals(1, s.fails)
        assertEquals(Status.PLAYING, s.state.status)
        assertEquals(2, s.stars())
    }

    @Test
    fun `raconter l'ordre juste puis finir gagne la partie`() {
        val s = GameSession(level(start = start))
        s.swap(1, 3)
        assertIs<TellResult.Right>(s.tell())
        assertEquals(Status.TELLING, s.state.status)
        assertFalse(s.canUndo)
        assertEquals(TellResult.Ignored, s.tell())
        assertNull(s.hint())
        s.finish()
        assertEquals(Status.WON, s.state.status)
        assertEquals(3, s.stars())
    }

    @Test
    fun `l'indice montre la contradiction la plus resserree et coute une etoile`() {
        val s = GameSession(level(start = listOf(3, 1, 2, 0)))
        val hint = assertIs<Hint.Explain>(s.hint())
        assertEquals(1, hint.contradiction.late - hint.contradiction.early)
        assertEquals(1, s.hints)
        assertEquals(1, s.stars())
        // Le plus tôt possible parmi les plus serrées : cases 0 et 1.
        assertEquals(0, hint.contradiction.early)
        assertEquals(ThingKind.CANARI, hint.contradiction.kind)
    }

    @Test
    fun `un indice sur un ordre juste ne coute rien`() {
        val s = GameSession(level(start = listOf(0, 1, 2, 3)))
        assertEquals(Hint.Ready, s.hint())
        assertEquals(0, s.hints)
        assertEquals(Hint.Ready, GameSession.hintFor(s.state))
    }

    @Test
    fun `recommencer efface tout`() {
        val s = GameSession(level(start = start), SavedRun(listOf(11), 1, 1, 1))
        s.restart()
        assertEquals(start, s.state.order)
        assertEquals(SavedRun(), s.snapshot())
        assertEquals(3, s.stars())
        assertEquals(SUN_AND_POT, s.level.story)
    }
}
