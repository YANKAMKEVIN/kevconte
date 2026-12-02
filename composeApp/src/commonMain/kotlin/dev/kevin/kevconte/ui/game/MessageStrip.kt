package dev.kevin.kevconte.ui.game

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import dev.kevin.kevconte.domain.session.Hint
import dev.kevin.kevconte.game.GameUiState
import dev.kevin.kevconte.resources.Res
import dev.kevin.kevconte.resources.hint_ready
import dev.kevin.kevconte.resources.pinned_tap
import dev.kevin.kevconte.resources.selected_tap
import dev.kevin.kevconte.resources.told_caption
import dev.kevin.kevconte.resources.upcoming
import dev.kevin.kevconte.ui.components.ConteIcons
import dev.kevin.kevconte.ui.text.label
import dev.kevin.kevconte.ui.text.rememberGriot
import dev.kevin.kevconte.ui.text.text
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.ConteTheme
import dev.kevin.kevconte.ui.theme.Dimens
import dev.kevin.kevconte.ui.theme.Spacing
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.stringResource

private enum class Tone(
    val background: Color,
    val border: Color,
) {
    INFO(ConteColors.Paper, ConteColors.Line),
    TOLD(ConteColors.Paper, ConteColors.Ink),
    ADVICE(ConteColors.Paper, ConteColors.Gold),
    WARNING(ConteColors.Paper, ConteColors.Clash),
}

private class Message(
    val text: String,
    val tone: Tone,
    val icon: ImageVector?,
)

/**
 * Bandeau de hauteur fixe sous la barre du haut : une phrase à la fois, la plus utile sur le moment
 * (ce que dit le griot, l'indice, ce qui a cloché, l'image clouée, la leçon, la nouveauté qui approche).
 * Le plateau ne bouge jamais quand le bandeau change.
 */
@Composable
fun MessageStrip(
    state: GameUiState,
    told: Int?,
    modifier: Modifier = Modifier,
) {
    val message = messageFor(state, told)
    Box(
        modifier.fillMaxWidth().height(Dimens.messageStrip).padding(horizontal = Spacing.m, vertical = Spacing.xxs),
        contentAlignment = Alignment.Center,
    ) {
        if (message != null) {
            Row(
                Modifier
                    .clip(RoundedCornerShape(Dimens.cardRadius))
                    .background(message.tone.background)
                    .border(Dimens.border, message.tone.border, RoundedCornerShape(Dimens.cardRadius))
                    .padding(horizontal = Spacing.m, vertical = Spacing.xxs)
                    .testTag("conseil")
                    .semantics { liveRegion = LiveRegionMode.Polite },
                horizontalArrangement = Arrangement.spacedBy(Spacing.s),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (message.icon != null) {
                    Icon(message.icon, contentDescription = null, tint = ConteColors.Ink, modifier = Modifier.size(Dimens.star))
                }
                Text(message.text, style = ConteTheme.type.bodyStrong, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun messageFor(
    state: GameUiState,
    told: Int?,
): Message? {
    val hint = state.hint
    val clash = state.clash
    val lesson = state.lesson
    val upcoming = state.upcoming
    // Le message « clouée » s'efface de lui-même après un moment.
    var pinnedShown by remember { mutableStateOf(false) }
    LaunchedEffect(state.pinned?.stamp) {
        pinnedShown = state.pinned != null
        if (pinnedShown) {
            delay(PINNED_MS)
            pinnedShown = false
        }
    }
    val panels = state.game.level.story.panels
    val griot = rememberGriot()
    return when {
        told != null && told in state.game.order.indices ->
            Message(stringResource(Res.string.told_caption, griot.caption(panels[state.game.order[told]].caption)), Tone.TOLD, null)
        hint is Hint.Explain -> Message(griot.hint(hint.contradiction), Tone.ADVICE, ConteIcons.Hint)
        hint == Hint.Ready -> Message(stringResource(Res.string.hint_ready), Tone.ADVICE, ConteIcons.Hint)
        clash != null -> Message(griot.stop(clash), Tone.WARNING, null)
        pinnedShown -> Message(stringResource(Res.string.pinned_tap), Tone.WARNING, ConteIcons.Lock)
        state.selected != null -> Message(stringResource(Res.string.selected_tap), Tone.INFO, null)
        lesson != null -> Message(stringResource(lesson.text), Tone.ADVICE, null)
        upcoming != null ->
            Message(stringResource(Res.string.upcoming, upcoming.level, stringResource(upcoming.label)), Tone.INFO, ConteIcons.Lock)
        else -> null
    }
}

private const val PINNED_MS = 2_500L
