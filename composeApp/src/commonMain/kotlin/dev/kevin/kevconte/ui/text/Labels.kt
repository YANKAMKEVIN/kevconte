package dev.kevin.kevconte.ui.text

import dev.kevin.kevconte.domain.campaign.Feature
import dev.kevin.kevconte.domain.campaign.Lesson
import dev.kevin.kevconte.resources.Res
import dev.kevin.kevconte.resources.feature_five
import dev.kevin.kevconte.resources.feature_no_pin
import dev.kevin.kevconte.resources.feature_seven
import dev.kevin.kevconte.resources.feature_six
import dev.kevin.kevconte.resources.lesson_clues
import dev.kevin.kevconte.resources.lesson_stop
import dev.kevin.kevconte.resources.lesson_swap
import dev.kevin.kevconte.resources.lesson_tell
import dev.kevin.kevconte.resources.stage_0
import dev.kevin.kevconte.resources.stage_1
import dev.kevin.kevconte.resources.stage_2
import dev.kevin.kevconte.resources.stage_3
import dev.kevin.kevconte.resources.stage_4
import dev.kevin.kevconte.resources.stage_5
import dev.kevin.kevconte.resources.win_title_0
import dev.kevin.kevconte.resources.win_title_1
import dev.kevin.kevconte.resources.win_title_2
import dev.kevin.kevconte.resources.win_title_3
import dev.kevin.kevconte.resources.win_title_4
import dev.kevin.kevconte.resources.win_title_5
import dev.kevin.kevconte.resources.win_title_6
import dev.kevin.kevconte.resources.win_title_7
import org.jetbrains.compose.resources.StringResource

/** Nom d'une veillée de la route. */
fun stageName(stage: Int): StringResource =
    when (stage) {
        0 -> Res.string.stage_0
        1 -> Res.string.stage_1
        2 -> Res.string.stage_2
        3 -> Res.string.stage_3
        4 -> Res.string.stage_4
        else -> Res.string.stage_5
    }

/** Nom d'une nouveauté de la route. */
val Feature.label: StringResource
    get() =
        when (this) {
            Feature.FIVE -> Res.string.feature_five
            Feature.NO_PIN -> Res.string.feature_no_pin
            Feature.SIX -> Res.string.feature_six
            Feature.SEVEN -> Res.string.feature_seven
        }

/** Ce que dit le bandeau pendant une leçon. */
val Lesson.text: StringResource
    get() =
        when (this) {
            Lesson.TELL -> Res.string.lesson_tell
            Lesson.SWAP -> Res.string.lesson_swap
            Lesson.CLUES -> Res.string.lesson_clues
            Lesson.STOP -> Res.string.lesson_stop
        }

/** Titres de victoire : ils tournent d'un conte à l'autre. */
fun victoryTitle(index: Int): StringResource =
    when (index) {
        0 -> Res.string.win_title_0
        1 -> Res.string.win_title_1
        2 -> Res.string.win_title_2
        3 -> Res.string.win_title_3
        4 -> Res.string.win_title_4
        5 -> Res.string.win_title_5
        6 -> Res.string.win_title_6
        else -> Res.string.win_title_7
    }
