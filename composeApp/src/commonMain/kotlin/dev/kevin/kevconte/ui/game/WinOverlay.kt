package dev.kevin.kevconte.ui.game

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.min
import dev.kevin.kevconte.domain.campaign.Campaign
import dev.kevin.kevconte.game.GameEvent
import dev.kevin.kevconte.game.GameMode
import dev.kevin.kevconte.game.Overlay
import dev.kevin.kevconte.resources.Res
import dev.kevin.kevconte.resources.chest_in
import dev.kevin.kevconte.resources.game_level
import dev.kevin.kevconte.resources.pause_home
import dev.kevin.kevconte.resources.stars
import dev.kevin.kevconte.resources.streak
import dev.kevin.kevconte.resources.win_chest_open
import dev.kevin.kevconte.resources.win_chute
import dev.kevin.kevconte.resources.win_continue
import dev.kevin.kevconte.resources.win_praise_1
import dev.kevin.kevconte.resources.win_praise_2
import dev.kevin.kevconte.resources.win_praise_3
import dev.kevin.kevconte.resources.win_unlock
import dev.kevin.kevconte.ui.components.AppButton
import dev.kevin.kevconte.ui.components.ButtonStyle
import dev.kevin.kevconte.ui.components.ConteIcons
import dev.kevin.kevconte.ui.components.LocalAnimated
import dev.kevin.kevconte.ui.components.MAX_STARS
import dev.kevin.kevconte.ui.components.Mascot
import dev.kevin.kevconte.ui.components.Mood
import dev.kevin.kevconte.ui.components.OutlinedText
import dev.kevin.kevconte.ui.components.Panel
import dev.kevin.kevconte.ui.components.ProgressPill
import dev.kevin.kevconte.ui.text.label
import dev.kevin.kevconte.ui.text.rememberGriot
import dev.kevin.kevconte.ui.text.stageName
import dev.kevin.kevconte.ui.text.victoryTitle
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.ConteTheme
import dev.kevin.kevconte.ui.theme.Dimens
import dev.kevin.kevconte.ui.theme.Spacing
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource

/**
 * Victoire. Le bouton « conte suivant » est là tout de suite, sous le pouce : la fête (titre, Djéli,
 * la chute du conte, étoiles qui tombent une à une, confettis) se joue autour sans jamais faire attendre.
 */
@Suppress("LongMethod")
@Composable
fun WinOverlay(
    overlay: Overlay.Won,
    mode: GameMode,
    onEvent: (GameEvent) -> Unit,
    onStar: (Int) -> Unit,
    onChest: () -> Unit,
) {
    val animated = LocalAnimated.current
    var shown by remember { mutableIntStateOf(if (animated) 0 else overlay.stars) }
    LaunchedEffect(Unit) {
        if (animated) {
            repeat(overlay.stars) { i ->
                delay(STAGGER_MS)
                shown = i + 1
                onStar(i)
            }
            delay(STAGGER_MS)
        }
        if (overlay.chest >= 0) onChest()
    }
    Scrim(Modifier.testTag("victoire")) {
        if (animated) Confetti(Modifier.fillMaxSize())
        BoxWithConstraints(Modifier.fillMaxSize()) {
            val screen = maxHeight
            val buttonTop = screen * BUTTON_AT
            Column(
                Modifier
                    .fillMaxWidth()
                    .height(buttonTop)
                    .padding(horizontal = Spacing.l)
                    .padding(top = Spacing.l),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.m, Alignment.CenterVertically),
            ) {
                OutlinedText(
                    stringResource(victoryTitle(overlay.title)),
                    ConteTheme.type.display,
                    ConteColors.Ink,
                    Modifier.semantics { heading() },
                    fill = Brush.verticalGradient(listOf(ConteColors.White, ConteColors.Gold)),
                    outlineWidth = Dimens.titleOutline,
                )
                Text(
                    stringResource(Res.string.win_chute, rememberGriot().caption(overlay.chute)),
                    style = ConteTheme.type.bodyStrong.copy(color = ConteColors.White),
                    textAlign = TextAlign.Center,
                    maxLines = 3,
                    modifier = Modifier.widthIn(max = Dimens.contentMaxWidth).testTag("chute"),
                )
                Mascot(Mood.CHEER, Modifier.size(min(Dimens.mascot, screen * MASCOT_SHARE)))
                Stars(overlay.stars, shown)
                Panel(Modifier.widthIn(max = Dimens.menuMaxWidth).fillMaxWidth()) { Rewards(overlay) }
            }
            Column(
                Modifier.align(Alignment.TopCenter).offset(y = buttonTop),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.s),
            ) {
                AppButton(
                    when (mode) {
                        is GameMode.Route -> stringResource(Res.string.game_level, mode.number + 1)
                        is GameMode.Daily -> stringResource(Res.string.win_continue)
                    },
                    { onEvent(GameEvent.NextClicked) },
                    Modifier.widthIn(min = Dimens.buttonMinWidth).testTag("suivant"),
                    ButtonStyle.PRIMARY,
                )
                if (mode is GameMode.Route) {
                    AppButton(
                        stringResource(Res.string.pause_home),
                        { onEvent(GameEvent.HomeClicked) },
                        Modifier.testTag("victoire-accueil"),
                        ButtonStyle.GHOST,
                        small = true,
                    )
                }
            }
        }
    }
}

/** Les étoiles gagnées tombent une à une, avec un rebond ; les autres restent creuses. */
@Composable
private fun Stars(
    earned: Int,
    shown: Int,
) {
    val label = pluralStringResource(Res.plurals.stars, earned, earned)
    Row(Modifier.semantics { contentDescription = label }, horizontalArrangement = Arrangement.spacedBy(Spacing.s)) {
        repeat(MAX_STARS) { i ->
            val lit = i < shown
            val scale = remember { Animatable(1f) }
            LaunchedEffect(lit) {
                if (lit) {
                    scale.snapTo(POP_FROM)
                    scale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
                }
            }
            Icon(
                ConteIcons.Star,
                contentDescription = null,
                tint = if (lit) ConteColors.Gold else ConteColors.White.copy(alpha = EMPTY_STAR),
                modifier =
                    Modifier.size(starSize(i)).graphicsLayer {
                        scaleX = scale.value
                        scaleY = scale.value
                    },
            )
        }
    }
}

private fun starSize(index: Int): Dp = if (index == 1) Dimens.starBig else Dimens.starBig * SIDE_STAR

/** Ce que la victoire rapporte : la phrase sur la performance, puis la prochaine récompense, toujours visible. */
@Composable
private fun Rewards(overlay: Overlay.Won) {
    Text(
        stringResource(
            when (overlay.stars) {
                MAX_STARS -> Res.string.win_praise_3
                2 -> Res.string.win_praise_2
                else -> Res.string.win_praise_1
            },
        ),
        style = ConteTheme.type.bodyStrong,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth(),
    )
    when {
        overlay.chest >= 0 ->
            Text(
                stringResource(Res.string.win_chest_open, stringResource(stageName(overlay.chest))),
                style = ConteTheme.type.body,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().testTag("coffre"),
            )
        overlay.toChest > 0 -> {
            ProgressPill((Campaign.STAGE - overlay.toChest) / Campaign.STAGE.toFloat(), Modifier.fillMaxWidth())
            Text(
                pluralStringResource(Res.plurals.chest_in, overlay.toChest, overlay.toChest),
                style = ConteTheme.type.label,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
    overlay.unlocks?.let {
        Text(
            stringResource(Res.string.win_unlock, stringResource(it.label)),
            style = ConteTheme.type.body,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
    }
    if (overlay.streak > 0) {
        Text(
            pluralStringResource(Res.plurals.streak, overlay.streak, overlay.streak),
            style = ConteTheme.type.body,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

private const val STAGGER_MS = 300L
private const val BUTTON_AT = 0.73f
private const val MASCOT_SHARE = 0.16f
private const val POP_FROM = 0.2f
private const val EMPTY_STAR = 0.35f
private const val SIDE_STAR = 0.8f
