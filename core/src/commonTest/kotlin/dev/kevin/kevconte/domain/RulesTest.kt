package dev.kevin.kevconte.domain

import dev.kevin.kevconte.AMBIGUOUS
import dev.kevin.kevconte.SUN_AND_POT
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.MoveResult
import dev.kevin.kevconte.domain.model.Panel
import dev.kevin.kevconte.domain.model.Status
import dev.kevin.kevconte.domain.model.Story
import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.TellResult
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.rules.Rules
import dev.kevin.kevconte.domain.solver.Solver
import dev.kevin.kevconte.domain.story.conte
import dev.kevin.kevconte.level
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class RulesTest {
    @Test
    fun `le depart doit etre une permutation et les clous a leur place`() {
        assertFailsWith<IllegalArgumentException> { Rules.initial(level(start = listOf(0, 0, 1, 2))) }
        assertFailsWith<IllegalArgumentException> { Rules.initial(level(start = listOf(1, 0, 2, 3), pinned = setOf(0))) }
        assertFailsWith<IllegalArgumentException> { Rules.initial(level(start = listOf(0, 1, 2, 3), pinned = setOf(9))) }
        val state = Rules.initial(level(start = listOf(0, 3, 2, 1), pinned = setOf(0)))
        assertEquals(listOf(0, 3, 2, 1), state.order)
        assertEquals(Status.PLAYING, state.status)
    }

    @Test
    fun `un echange intervertit deux images libres`() {
        val state = Rules.initial(level(start = listOf(0, 3, 2, 1), pinned = setOf(0)))
        val moved = assertIs<MoveResult.Moved>(Rules.swap(state, 1, 3))
        assertEquals(listOf(0, 1, 2, 3), moved.state.order)
        assertTrue(moved.state.solved)
        assertEquals(1, moved.from)
        assertEquals(3, moved.to)
    }

    @Test
    fun `une image clouee ne bouge pas et les echanges sans objet sont ignores`() {
        val state = Rules.initial(level(start = listOf(0, 3, 2, 1), pinned = setOf(0)))
        assertEquals(MoveResult.Pinned(0), Rules.swap(state, 0, 2))
        assertEquals(MoveResult.Pinned(0), Rules.swap(state, 2, 0))
        assertEquals(MoveResult.Ignored, Rules.swap(state, 2, 2))
        assertEquals(MoveResult.Ignored, Rules.swap(state, -1, 2))
        assertEquals(MoveResult.Ignored, Rules.swap(state, 1, 4))
        assertEquals(MoveResult.Ignored, Rules.swap(state.copy(status = Status.WON), 1, 3))
    }

    @Test
    fun `raconter un ordre juste lance le recit puis la victoire`() {
        val state = Rules.initial(level(start = listOf(0, 1, 2, 3)))
        val right = assertIs<TellResult.Right>(Rules.tell(state))
        assertEquals(Status.TELLING, right.state.status)
        assertEquals(TellResult.Ignored, Rules.tell(right.state))
        assertEquals(Status.WON, Rules.finish(right.state).status)
        assertEquals(state, Rules.finish(state))
    }

    @Test
    fun `raconter un ordre faux s'arrete a la premiere image qui cloche`() {
        val state = Rules.initial(level(start = listOf(0, 3, 2, 1)))
        val wrong = assertIs<TellResult.Wrong>(Rules.tell(state))
        val c = wrong.contradiction
        // Le canari est cassé en case 1, fêlé en case 2 : le griot s'arrête en case 2.
        assertEquals(1, c.early)
        assertEquals(2, c.late)
        assertEquals(ThingKind.CANARI, c.kind)
        assertEquals(2, c.high)
        assertEquals(1, c.low)
        assertEquals(0, c.track)
    }

    @Test
    fun `le ciel est une piste comme les autres`() {
        val c = assertNotNull(Rules.firstContradiction(SUN_AND_POT, listOf(1, 0, 2, 3)))
        assertEquals(Rules.SKY, c.track)
        assertEquals(ThingKind.SOLEIL, c.kind)
        assertEquals(0 to 1, c.early to c.late)
        assertNull(Rules.firstContradiction(SUN_AND_POT, listOf(0, 1, 2, 3)))
    }

    @Test
    fun `toutes les contradictions sont listees de la plus proche du debut a la plus loin`() {
        val all = Rules.contradictions(SUN_AND_POT, listOf(3, 2, 1, 0))
        assertEquals(6, all.size)
        assertEquals(listOf(1, 2, 2, 3, 3, 3), all.map { it.late })
        assertTrue(all.all { it.early < it.late })
    }

    @Test
    fun `les objets du decor ne prouvent rien`() {
        val story =
            conte(TaleId.FLEUR_KOFI, Backdrop.COUR) {
                thing(ThingKind.TAMBOUR, 0.3f)
                thing(ThingKind.BALLON, 0.6f)
                beat()
                beat { set(ThingKind.BALLON, 1) }
            }
        assertEquals(setOf(Rules.SKY, 1), Rules.facts(story.panels[0]).keys)
        assertEquals(1, Rules.after(story.panels[1], story.panels[0]))
        assertNull(Rules.after(story.panels[0], story.panels[1]))
        assertNull(Rules.after(story.panels[0], story.panels[0]))
    }

    @Test
    fun `un conte bien forme passe la validation`() {
        assertNull(Rules.validate(SUN_AND_POT))
        assertNull(Rules.validate(AMBIGUOUS))
    }

    @Test
    fun `la validation refuse chaque defaut`() {
        val p = SUN_AND_POT.panels

        fun tale(panels: List<Panel>) = Story(SUN_AND_POT.title, Backdrop.COUR, panels)
        assertEquals("Conte vide", Rules.validate(tale(emptyList())))
        assertEquals("Nombre de vignettes hors limites", Rules.validate(tale(p.take(2))))
        assertEquals("Nombre de vignettes hors limites", Rules.validate(tale(p + p + p)))
        assertEquals("Objets différents d'une vignette à l'autre", Rules.validate(tale(p + p[0].copy(things = emptyList()))))
        assertEquals("Ciel invalide", Rules.validate(tale(p + p[0].copy(sky = 4))))
        val badThing = p[0].things[0].copy(state = 3)
        assertEquals("État d'objet invalide", Rules.validate(tale(p + p[0].copy(things = listOf(badThing)))))
        val farThing = p[0].things[0].copy(x = 1.2f)
        assertEquals("Position hors de la vignette", Rules.validate(tale(p + p[0].copy(things = listOf(farThing)))))
        val farActor = p[0].actors[0].copy(x = -0.1f)
        assertEquals("Position hors de la vignette", Rules.validate(tale(p + p[0].copy(actors = listOf(farActor)))))
        assertEquals("Vignette sans sa phrase", Rules.validate(tale(p + p[0])))
    }
}

class SolverTest {
    @Test
    fun `un conte bien ecrit n'admet que son ordre`() {
        assertEquals(listOf(listOf(0, 1, 2, 3)), Solver.consistentOrders(SUN_AND_POT))
        assertTrue(Solver.isUnique(SUN_AND_POT))
    }

    @Test
    fun `deux images sans difference laissent deux ordres possibles`() {
        assertEquals(listOf(listOf(0, 1, 2), listOf(1, 0, 2)), Solver.consistentOrders(AMBIGUOUS))
        assertEquals(1, Solver.consistentOrders(AMBIGUOUS, limit = 1).size)
        assertTrue(!Solver.isUnique(AMBIGUOUS))
    }

    @Test
    fun `les paires directes mesurent ce qui se voit d'un coup d'oeil`() {
        // Soleil : 0 avant 1, 2 et 3 ; canari : 0 et 1 avant 2 et 3, 2 avant 3.
        assertEquals(6, Solver.directPairs(SUN_AND_POT))
        assertEquals(1.0, Solver.directness(SUN_AND_POT))
        assertEquals(2, Solver.directPairs(AMBIGUOUS))
        assertEquals(2.0 / 3, Solver.directness(AMBIGUOUS))
    }
}
