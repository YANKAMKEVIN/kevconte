package dev.kevin.kevconte.domain

import dev.kevin.kevconte.domain.campaign.Campaign
import dev.kevin.kevconte.domain.campaign.Daily
import dev.kevin.kevconte.domain.campaign.Feature
import dev.kevin.kevconte.domain.campaign.Lesson
import dev.kevin.kevconte.domain.rules.Rules
import dev.kevin.kevconte.domain.solver.Solver
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class CampaignTest {
    @Test
    fun `les soixante niveaux partent d'un ordre valide`() {
        for (number in 1..Campaign.LEVELS) {
            val level = Campaign.level(number)
            val state = Rules.initial(level)
            assertNull(Rules.validate(level.story), "niveau $number")
            assertEquals(Campaign.pins(number), level.pinned, "niveau $number")
            if (number > 1) assertFalse(state.solved, "niveau $number")
        }
    }

    @Test
    fun `les premiers niveaux apprennent une regle a la fois`() {
        assertEquals(listOf(Lesson.TELL, Lesson.SWAP, Lesson.CLUES, Lesson.STOP, null), (1..5).map(Campaign::lesson))
        val first = Campaign.level(1)
        assertTrue(Rules.initial(first).solved)
        assertEquals(emptySet(), first.pinned)
        val second = Campaign.level(2)
        val n = second.size
        assertEquals((0 until n - 2).toList() + listOf(n - 1, n - 2), second.start)
        assertEquals(setOf(0), second.pinned)
    }

    @Test
    fun `la premiere image est clouee tant qu'on apprend`() {
        assertEquals(setOf(0), Campaign.pins(3))
        assertEquals(setOf(0), Campaign.pins(11))
        assertEquals(emptySet(), Campaign.pins(10))
        assertEquals(emptySet(), Campaign.pins(Feature.NO_PIN.level))
        assertEquals(emptySet(), Campaign.pins(45))
    }

    @Test
    fun `les niveaux corses deplacent toutes les images`() {
        val hard = (1..Campaign.LEVELS).filter(Campaign::isHard)
        assertEquals(11, hard.size)
        for (number in hard) {
            val level = Campaign.level(number)
            assertTrue(level.start.indices.all { level.start[it] != it }, "niveau $number")
        }
    }

    @Test
    fun `les contes s'allongent au niveau annonce`() {
        val sizes = (1..Campaign.LEVELS).map { Campaign.level(it).size }
        assertTrue(sizes.take(Feature.FIVE.level - 1).all { it in 3..4 }, "$sizes")
        assertEquals(5, sizes[Feature.FIVE.level - 1])
        assertEquals(6, sizes[Feature.SIX.level - 1])
        assertEquals(7, sizes[Feature.SEVEN.level - 1])
        for (i in 1 until sizes.size) assertTrue(sizes[i] >= sizes[i - 1], "niveau ${i + 1}")
        assertEquals(Feature.NO_PIN, Campaign.unlockedAt(21))
        assertNull(Campaign.unlockedAt(22))
    }

    @Test
    fun `veillees coffres et niveaux corses`() {
        assertEquals(0, Campaign.stage(1))
        assertEquals(0, Campaign.stage(10))
        assertEquals(1, Campaign.stage(11))
        assertEquals(5, Campaign.stage(60))
        assertEquals(5, Campaign.stage(75))
        assertFalse(Campaign.isHard(5))
        assertTrue(Campaign.isHard(10))
        assertTrue(Campaign.isHard(15))
        assertFalse(Campaign.isHard(16))
        assertEquals(9, Campaign.toNextChest(1))
        assertEquals(1, Campaign.toNextChest(9))
        assertEquals(10, Campaign.toNextChest(10))
        assertEquals(0, Campaign.chests(9))
        assertEquals(1, Campaign.chests(10))
        assertEquals(6, Campaign.chests(200))
    }

    @Test
    fun `la route continue apres le dernier niveau`() {
        for (number in listOf(61, 62, 100, 365)) {
            val level = Campaign.level(number)
            assertNull(Rules.validate(level.story), "niveau $number")
            assertTrue(Solver.isUnique(level.story), "niveau $number")
            assertTrue(level.size in 6..7, "niveau $number")
            assertFalse(Rules.initial(level).solved, "niveau $number")
        }
        assertEquals(Campaign.level(80), Campaign.level(80))
        assertFailsWith<IllegalArgumentException> { Campaign.level(0) }
    }

    @Test
    fun `le conte du jour est le meme pour tous et change chaque jour`() {
        assertEquals(Daily.level(20_800), Daily.level(20_800))
        assertNotEquals(Daily.level(20_800).story, Daily.level(20_801).story)
        for (day in 20_800L until 20_860L) {
            val level = Daily.level(day)
            assertNull(Rules.validate(level.story), "jour $day")
            assertTrue(Solver.isUnique(level.story), "jour $day")
            assertEquals(Daily.PANELS, level.size)
            assertTrue(level.start.indices.all { level.start[it] != it }, "jour $day")
        }
    }

    @Test
    fun `la serie avance d'un jour sur l'autre et tombe apres un jour saute`() {
        assertEquals(1, Daily.nextStreak(100, -1, 0))
        assertEquals(4, Daily.nextStreak(100, 99, 3))
        assertEquals(3, Daily.nextStreak(100, 100, 3))
        assertEquals(1, Daily.nextStreak(100, 97, 3))
        assertEquals(3, Daily.liveStreak(100, 99, 3))
        assertEquals(3, Daily.liveStreak(100, 100, 3))
        assertEquals(0, Daily.liveStreak(101, 99, 3))
    }
}
