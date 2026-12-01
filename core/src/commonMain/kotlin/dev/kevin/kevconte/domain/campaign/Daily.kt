package dev.kevin.kevconte.domain.campaign

import dev.kevin.kevconte.domain.generator.Shuffle
import dev.kevin.kevconte.domain.generator.StoryGenerator
import dev.kevin.kevconte.domain.model.Level

/** Le conte du jour : un conte par jour, le même pour tout le monde (la graine est le jour). */
object Daily {
    const val PANELS = 6

    fun level(day: Long): Level {
        val story = StoryGenerator.generate(PANELS, DAY_SEED + day)
        return Level(story, Shuffle.deal(PANELS, emptySet(), DAY_SEED + day, derange = true))
    }

    /** Série après une victoire le jour [day], sachant la dernière victoire [lastDay] et la série [streak]. */
    fun nextStreak(
        day: Long,
        lastDay: Long,
        streak: Int,
    ): Int =
        when (day) {
            lastDay -> streak
            lastDay + 1 -> streak + 1
            else -> 1
        }

    /** Série encore vivante le jour [day] (elle tombe si un jour entier a été sauté). */
    fun liveStreak(
        day: Long,
        lastDay: Long,
        streak: Int,
    ): Int = if (day - lastDay <= 1) streak else 0

    private const val DAY_SEED = 500_000L
}
