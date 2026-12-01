package dev.kevin.kevconte.domain.campaign

import dev.kevin.kevconte.domain.generator.Shuffle
import dev.kevin.kevconte.domain.generator.StoryGenerator
import dev.kevin.kevconte.domain.model.Level
import dev.kevin.kevconte.domain.model.Story
import dev.kevin.kevconte.domain.story.TALES_1
import dev.kevin.kevconte.domain.story.TALES_2
import dev.kevin.kevconte.domain.story.TALES_3
import dev.kevin.kevconte.domain.story.TALES_4
import dev.kevin.kevconte.domain.story.TALES_5
import dev.kevin.kevconte.domain.story.TALES_6

/** Une nouveauté de la route, annoncée à l'avance puis débloquée à son niveau. */
enum class Feature(
    val level: Int,
) {
    FIVE(11),
    NO_PIN(21),
    SIX(31),
    SEVEN(51),
}

/** Ce que le premier passage d'un niveau apprend au joueur (une règle à la fois, par l'action). */
enum class Lesson { TELL, SWAP, CLUES, STOP }

/**
 * La route : 60 contes écrits à la main en 6 veillées de 10. Les quatre premiers apprennent les règles,
 * le 5e et le 10e de chaque veillée sont corsés (aucune image clouée, toutes en désordre). Après le 60e,
 * la route continue sans fin avec des contes générés : pas de mur.
 */
object Campaign {
    const val LEVELS = 60
    const val STAGE = 10
    const val STAGES = LEVELS / STAGE

    val TALES: List<Story> = TALES_1 + TALES_2 + TALES_3 + TALES_4 + TALES_5 + TALES_6

    fun story(number: Int): Story {
        require(number >= 1) { "Les niveaux commencent à 1" }
        return TALES.getOrNull(number - 1) ?: StoryGenerator.generate(endlessSize(number), seed(number))
    }

    fun level(number: Int): Level {
        val story = story(number)
        val pinned = pins(number)
        val start =
            when (number) {
                // Premier conte : déjà dans l'ordre, on apprend à le faire raconter.
                1 -> story.panels.indices.toList()
                // Deuxième : un seul échange à faire, les deux dernières images.
                2 ->
                    story.panels.indices
                        .toList()
                        .let { it.dropLast(2) + it.takeLast(2).reversed() }
                else -> Shuffle.deal(story.size, pinned, seed(number), derange = isHard(number))
            }
        return Level(story, start, pinned)
    }

    /** Cases clouées : la première image tant qu'on apprend, plus rien à partir de la 3e veillée ni sur les niveaux corsés. */
    fun pins(number: Int): Set<Int> =
        when {
            number == 1 -> emptySet()
            isHard(number) || number >= Feature.NO_PIN.level -> emptySet()
            else -> setOf(0)
        }

    fun lesson(number: Int): Lesson? = Lesson.entries.getOrNull(number - 1)

    /** Veillée (0..5) du niveau ; au-delà de la route, la dernière. */
    fun stage(number: Int): Int = ((number - 1) / STAGE).coerceIn(0, STAGES - 1)

    /** Niveaux corsés : le 5e et le 10e de chaque veillée. */
    fun isHard(number: Int): Boolean = number > STAGE / 2 && number % (STAGE / 2) == 0

    /** Nouveauté qui apparaît exactement à ce niveau. */
    fun unlockedAt(number: Int): Feature? = Feature.entries.firstOrNull { it.level == number }

    /** Niveaux qu'il reste à gagner avant le prochain coffre, une fois [won] niveaux gagnés (1..10). */
    fun toNextChest(won: Int): Int = STAGE - won % STAGE

    /** Coffres ouverts après [won] niveaux gagnés. */
    fun chests(won: Int): Int = (won / STAGE).coerceAtMost(STAGES)

    fun seed(number: Int): Long = SEED_BASE + number * SEED_STEP

    /** Au-delà de la route : six ou sept images, en alternance. */
    private fun endlessSize(number: Int): Int = if (number % 2 == 0) MAX_ENDLESS else MAX_ENDLESS - 1

    private const val SEED_BASE = 1_000L
    private const val SEED_STEP = 7_919L
    private const val MAX_ENDLESS = 7
}
