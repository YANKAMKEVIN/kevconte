package dev.kevin.kevconte.ui.game

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import dev.kevin.kevconte.game.GameEvent
import dev.kevin.kevconte.game.Overlay
import dev.kevin.kevconte.resources.Res
import dev.kevin.kevconte.resources.lost_fix
import dev.kevin.kevconte.resources.lost_restart
import dev.kevin.kevconte.resources.lost_title
import dev.kevin.kevconte.resources.pause_home
import dev.kevin.kevconte.resources.pause_restart
import dev.kevin.kevconte.resources.pause_resume
import dev.kevin.kevconte.resources.pause_saved
import dev.kevin.kevconte.resources.pause_title
import dev.kevin.kevconte.ui.components.AppButton
import dev.kevin.kevconte.ui.components.ButtonStyle
import dev.kevin.kevconte.ui.components.Mascot
import dev.kevin.kevconte.ui.components.Mood
import dev.kevin.kevconte.ui.components.Panel
import dev.kevin.kevconte.ui.text.rememberGriot
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.ConteTheme
import dev.kevin.kevconte.ui.theme.Dimens
import dev.kevin.kevconte.ui.theme.Spacing
import org.jetbrains.compose.resources.stringResource

/** Voile sombre qui arrête les touchers : le plateau reste visible dessous, à sa place. */
@Composable
fun Scrim(
    modifier: Modifier = Modifier,
    onDismiss: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier
            .fillMaxSize()
            .background(ConteColors.Scrim)
            .pointerInput(onDismiss) { detectTapGestures { onDismiss?.invoke() } },
        content = content,
    )
}

/** Pause : reprendre est le geste évident ; toucher à côté reprend aussi. */
@Composable
fun PauseSheet(onEvent: (GameEvent) -> Unit) {
    Scrim(Modifier.testTag("pause-fenetre"), onDismiss = { onEvent(GameEvent.ResumeClicked) }) {
        Panel(
            Modifier
                .align(Alignment.Center)
                .padding(Spacing.xl)
                .widthIn(max = Dimens.menuMaxWidth)
                .fillMaxWidth(),
        ) {
            Text(
                stringResource(Res.string.pause_title),
                style = ConteTheme.type.title,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().semantics { heading() },
            )
            Text(
                stringResource(Res.string.pause_saved),
                style = ConteTheme.type.body,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(bottom = Spacing.s),
            )
            AppButton(
                stringResource(Res.string.pause_resume),
                { onEvent(GameEvent.ResumeClicked) },
                Modifier.fillMaxWidth().testTag("reprendre"),
                ButtonStyle.PRIMARY,
            )
            AppButton(
                stringResource(Res.string.pause_restart),
                { onEvent(GameEvent.RestartClicked) },
                Modifier.fillMaxWidth(),
                small = true,
            )
            AppButton(
                stringResource(Res.string.pause_home),
                { onEvent(GameEvent.HomeClicked) },
                Modifier.fillMaxWidth().testTag("accueil"),
                small = true,
            )
        }
    }
}

/**
 * Échec : court, expliqué, sans punition. Le griot dit quelles images se contredisent et la règle de bon
 * sens oubliée ; « Corriger » referme la fenêtre en laissant les deux images signalées. Ni vies ni attente.
 */
@Composable
fun LostOverlay(
    overlay: Overlay.Lost,
    onEvent: (GameEvent) -> Unit,
) {
    val c = overlay.contradiction
    val griot = rememberGriot()
    Scrim(Modifier.testTag("echec")) {
        Column(
            Modifier
                .align(Alignment.BottomCenter)
                .padding(Spacing.l)
                .padding(bottom = Spacing.xxl)
                .widthIn(max = Dimens.contentMaxWidth),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Mascot(Mood.SAD, Modifier.size(Dimens.mascotSmall))
            Panel(Modifier.fillMaxWidth()) {
                Text(
                    stringResource(Res.string.lost_title),
                    style = ConteTheme.type.title,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().semantics { heading() },
                )
                Text(
                    griot.stop(c),
                    style = ConteTheme.type.bodyStrong,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(
                    griot.rule(c),
                    style = ConteTheme.type.body,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(bottom = Spacing.s),
                )
                Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(Spacing.s)) {
                    AppButton(
                        stringResource(Res.string.lost_fix),
                        { onEvent(GameEvent.FixClicked) },
                        Modifier.fillMaxWidth().testTag("corriger"),
                        ButtonStyle.PRIMARY,
                    )
                    AppButton(
                        stringResource(Res.string.lost_restart),
                        { onEvent(GameEvent.RestartClicked) },
                        Modifier.fillMaxWidth().testTag("rejouer"),
                        small = true,
                    )
                }
            }
        }
    }
}
