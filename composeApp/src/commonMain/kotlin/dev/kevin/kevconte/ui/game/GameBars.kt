package dev.kevin.kevconte.ui.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import dev.kevin.kevconte.domain.campaign.Campaign
import dev.kevin.kevconte.domain.model.Status
import dev.kevin.kevconte.game.GameEvent
import dev.kevin.kevconte.game.GameMode
import dev.kevin.kevconte.game.GameUiState
import dev.kevin.kevconte.game.Overlay
import dev.kevin.kevconte.game.Pointer
import dev.kevin.kevconte.resources.Res
import dev.kevin.kevconte.resources.game_daily
import dev.kevin.kevconte.resources.game_hard
import dev.kevin.kevconte.resources.game_level
import dev.kevin.kevconte.resources.game_pause
import dev.kevin.kevconte.resources.tool_hint
import dev.kevin.kevconte.resources.tool_tell
import dev.kevin.kevconte.resources.tool_undo
import dev.kevin.kevconte.ui.components.AppButton
import dev.kevin.kevconte.ui.components.ButtonStyle
import dev.kevin.kevconte.ui.components.ConteIcons
import dev.kevin.kevconte.ui.components.RoundIconButton
import dev.kevin.kevconte.ui.components.pulse
import dev.kevin.kevconte.ui.text.rememberGriot
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.ConteTheme
import dev.kevin.kevconte.ui.theme.Dimens
import dev.kevin.kevconte.ui.theme.Spacing
import org.jetbrains.compose.resources.stringResource

/** Barre du haut : pause à gauche, numéro et titre du conte au centre, « corsé » à droite s'il y a lieu. */
@Composable
fun GameTopBar(
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
) {
    Box(Modifier.fillMaxWidth().height(Dimens.topBar).padding(horizontal = Spacing.m)) {
        RoundIconButton(
            ConteIcons.Pause,
            stringResource(Res.string.game_pause),
            { onEvent(GameEvent.PauseClicked) },
            Modifier.align(Alignment.CenterStart).testTag("pause"),
        )
        Column(
            Modifier.align(Alignment.Center).padding(horizontal = Dimens.iconButton + Spacing.s),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            val mode = state.mode
            Text(
                when (mode) {
                    is GameMode.Route -> stringResource(Res.string.game_level, mode.number)
                    is GameMode.Daily -> stringResource(Res.string.game_daily)
                },
                style = ConteTheme.type.heading,
                modifier = Modifier.semantics { heading() },
            )
            Text(
                rememberGriot().title(state.game.level.story.title),
                style = ConteTheme.type.label,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        val mode = state.mode
        if (mode is GameMode.Route && Campaign.isHard(mode.number)) {
            Text(
                stringResource(Res.string.game_hard),
                style = ConteTheme.type.label.copy(color = ConteColors.Ink),
                modifier =
                    Modifier
                        .align(Alignment.CenterEnd)
                        .clip(CircleShape)
                        .background(ConteColors.Gold)
                        .padding(horizontal = Spacing.m, vertical = Spacing.xs),
            )
        }
    }
}

/**
 * Sous le pouce : annuler, raconter (la seule action indigo de l'écran), indice. Annuler et l'indice
 * sont gratuits ; l'indice coûte seulement l'étoile du « sans aide ».
 */
@Composable
fun GameToolBar(
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
) {
    val playing = state.game.status == Status.PLAYING && state.overlay == Overlay.None
    Row(
        Modifier.fillMaxWidth().height(Dimens.toolBar).padding(horizontal = Spacing.m),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Tool(ConteIcons.Undo, stringResource(Res.string.tool_undo), "annuler", enabled = state.canUndo) { onEvent(GameEvent.UndoClicked) }
        TellButton(state, playing, onEvent)
        Tool(ConteIcons.Hint, stringResource(Res.string.tool_hint), "indice", enabled = playing) { onEvent(GameEvent.HintClicked) }
    }
}

/** « Raconter » : il bat doucement quand le tutoriel le montre, une main posée dessus. */
@Composable
private fun TellButton(
    state: GameUiState,
    playing: Boolean,
    onEvent: (GameEvent) -> Unit,
) {
    val shown = state.pointAt == Pointer.Tell && playing
    val beat by pulse(shown)
    Box(contentAlignment = Alignment.Center) {
        AppButton(
            stringResource(Res.string.tool_tell),
            { onEvent(GameEvent.TellClicked) },
            Modifier
                .widthIn(min = Dimens.tellWidth)
                .testTag("raconter")
                .graphicsLayer {
                    scaleX = 1f + beat * TELL_GROW
                    scaleY = 1f + beat * TELL_GROW
                },
            ButtonStyle.PRIMARY,
            enabled = playing,
        )
        if (shown) {
            Icon(
                ConteIcons.Hand,
                contentDescription = null,
                tint = ConteColors.Ink,
                modifier = Modifier.align(Alignment.BottomEnd).offset(y = Spacing.l + Spacing.l * beat).size(Dimens.hand),
            )
        }
    }
}

/** Un outil : bouton rond et son nom dessous. */
@Composable
private fun Tool(
    icon: ImageVector,
    label: String,
    tag: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    Column(
        Modifier.widthIn(min = Dimens.toolWidth),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.xxs),
    ) {
        RoundIconButton(
            icon = icon,
            contentDescription = label,
            onClick = onClick,
            enabled = enabled,
            size = Dimens.toolButton,
            modifier = Modifier.testTag(tag),
        )
        Text(
            label,
            style = ConteTheme.type.label.copy(color = if (enabled) ConteColors.Ink else ConteColors.InkSoft),
            modifier = Modifier.clearAndSetSemantics {},
        )
    }
}

private const val TELL_GROW = 0.06f
