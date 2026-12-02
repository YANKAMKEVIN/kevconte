package dev.kevin.kevconte.domain

import dev.kevin.kevconte.domain.campaign.Campaign
import dev.kevin.kevconte.domain.model.Story
import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.Title
import dev.kevin.kevconte.domain.rules.Rules
import dev.kevin.kevconte.domain.solver.Solver
import dev.kevin.kevconte.domain.text.Storyteller
import dev.kevin.kit.i18n.AppLanguage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** Les 60 contes écrits à la main : jouables, à un seul ordre, et lisibles d'une image à la suivante. */
class StoriesTest {
    private val tales = Campaign.TALES
    private val griot = Storyteller.of(AppLanguage.FRENCH)

    private val Story.name: String get() = griot.title(title)

    /** Chaque image fait avancer au moins une chose visible par rapport à la précédente. */
    private fun Story.stepsAreVisible(): Boolean = (1 until size).all { Rules.after(panels[it], panels[it - 1]) != null }

    @Test
    fun `il y a soixante contes chacun le sien`() {
        assertEquals(Campaign.LEVELS, tales.size)
        assertEquals(TaleId.entries.map { Title.Written(it) }, tales.map { it.title })
        assertEquals(tales.size, tales.map { it.name }.toSet().size)
    }

    @Test
    fun `chaque conte est valide et n'a qu'un ordre`() {
        tales.forEachIndexed { i, story ->
            assertNull(Rules.validate(story), "conte ${i + 1}")
            assertTrue(story.stepsAreVisible(), "conte ${i + 1} ${story.name}")
            assertTrue(Solver.isUnique(story), "conte ${i + 1} ${story.name}")
        }
    }

    @Test
    fun `la taille des contes suit les veillees`() {
        val expected = listOf(3..4, 5..5, 5..5, 6..6, 6..6, 7..7)
        tales.forEachIndexed { i, story -> assertTrue(story.size in expected[i / Campaign.STAGE], "conte ${i + 1} ${story.size}") }
        assertEquals(3, tales[0].size)
    }

    @Test
    fun `chaque phrase finit comme une phrase`() {
        for (story in tales) {
            for (panel in story.panels) {
                val caption = griot.caption(panel.caption)
                assertTrue(caption.trim().last() in ".!?»…", "${story.name} $caption")
                assertTrue(caption.length <= MAX_CAPTION, "${story.name} $caption")
            }
        }
    }

    @Test
    fun `les personnages restent dans le cadre et ne se marchent pas dessus`() {
        for (story in tales) {
            for (panel in story.panels) {
                val xs = panel.actors.map { it.x }.sorted()
                for (k in 1 until xs.size) assertTrue(xs[k] - xs[k - 1] >= MIN_GAP, "${story.name} ${panel.caption}")
            }
        }
    }

    private companion object {
        const val MAX_CAPTION = 90
        const val MIN_GAP = 0.08f
    }
}
