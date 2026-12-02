package dev.kevin.kevconte.domain

import dev.kevin.kevconte.domain.generator.Shuffle
import dev.kevin.kevconte.domain.generator.StoryGenerator
import dev.kevin.kevconte.domain.model.Caption
import dev.kevin.kevconte.domain.model.Title
import dev.kevin.kevconte.domain.rules.Rules
import dev.kevin.kevconte.domain.solver.Solver
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertNotEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class GeneratorTest {
    @Test
    fun `un conte genere est valide et n'a qu'un ordre`() {
        for (size in 3..7) {
            for (seed in 1L..120L) {
                val story = StoryGenerator.generate(size, seed * 31 + size)
                assertEquals(size, story.size)
                assertNull(Rules.validate(story), "taille $size graine $seed")
                assertTrue(Solver.isUnique(story), "taille $size graine $seed")
                for (i in 1 until size) assertTrue(Rules.after(story.panels[i], story.panels[i - 1]) != null, "taille $size graine $seed")
                assertTrue(
                    story.panels
                        .first()
                        .things.size in 1..3,
                )
                assertTrue(story.panels.all { p -> p.actors.size == 2 })
                assertIs<Caption.Opening>(story.panels[0].caption)
                assertEquals(1, story.panels.count { (it.caption as? Caption.Step)?.ending != null })
                assertIs<Title.Generated>(story.title)
            }
        }
    }

    @Test
    fun `meme graine meme conte`() {
        assertEquals(StoryGenerator.generate(6, 42), StoryGenerator.generate(6, 42))
        assertNotEquals(StoryGenerator.generate(6, 42), StoryGenerator.generate(6, 43))
        assertFailsWith<IllegalArgumentException> { StoryGenerator.generate(2, 1) }
        assertFailsWith<IllegalArgumentException> { StoryGenerator.generate(8, 1) }
    }

    @Test
    fun `le melange ne donne jamais l'ordre juste et garde les clous`() {
        for (seed in 1L..200L) {
            val order = Shuffle.deal(5, setOf(0), seed)
            assertEquals((0 until 5).toList(), order.sorted())
            assertEquals(0, order[0])
            assertNotEquals((0 until 5).toList(), order)
        }
    }

    @Test
    fun `le melange corse deplace toutes les images libres`() {
        for (seed in 1L..200L) {
            val order = Shuffle.deal(6, setOf(2), seed, derange = true)
            assertEquals(2, order[2])
            assertTrue((0 until 6).filter { it != 2 }.all { order[it] != it }, "graine $seed $order")
        }
        assertEquals(listOf(1, 0), Shuffle.deal(2, emptySet(), 7, derange = true))
        assertEquals(Shuffle.deal(7, emptySet(), 9), Shuffle.deal(7, emptySet(), 9))
        assertFailsWith<IllegalArgumentException> { Shuffle.deal(3, setOf(0, 1), 1) }
    }
}
