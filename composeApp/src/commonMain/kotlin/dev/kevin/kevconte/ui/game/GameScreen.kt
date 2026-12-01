package dev.kevin.kevconte.ui.game

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.kevin.kevconte.game.GameEvent
import dev.kevin.kevconte.game.GameMode
import dev.kevin.kevconte.game.GameUiState
import dev.kevin.kevconte.game.Overlay
import dev.kevin.kevconte.presentation.game.GameViewModel
import dev.kevin.kevconte.scene.BoardScene
import dev.kevin.kevconte.ui.components.ScreenBackground
import dev.kevin.kevconte.ui.theme.Spacing
import dev.kevin.kit.ui.KeepScreenOn
import dev.kevin.kit.ui.PlatformBackHandler
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun GameScreen(
    mode: GameMode,
    viewModel: GameViewModel = koinViewModel { parametersOf(mode) },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    KeepScreenOn()
    PlatformBackHandler(enabled = true) { viewModel.onBack() }
    GameScreenContent(state, viewModel.scene, viewModel::now, viewModel::onEvent, viewModel::starShown, viewModel::chestShown)
}

/**
 * L'écran de jeu. De haut en bas, toujours au même endroit : la barre du conte, le bandeau (hauteur fixe :
 * le plateau ne bouge jamais), les images du conte, puis annuler, raconter et l'indice sous le pouce.
 */
@Composable
fun GameScreenContent(
    state: GameUiState,
    scene: BoardScene,
    now: () -> Long,
    onEvent: (GameEvent) -> Unit,
    onStar: (Int) -> Unit = {},
    onChest: () -> Unit = {},
) {
    var told by remember { mutableStateOf<Int?>(null) }
    ScreenBackground(Modifier.testTag("ecran-partie")) {
        Column(Modifier.fillMaxSize()) {
            GameTopBar(state, onEvent)
            MessageStrip(state, told)
            BoardView(
                state = state,
                scene = scene,
                now = now,
                onEvent = onEvent,
                onTelling = { told = it },
                modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = Spacing.s),
            )
            GameToolBar(state, onEvent)
        }
        when (val overlay = state.overlay) {
            Overlay.None -> Unit
            Overlay.Pause -> PauseSheet(onEvent)
            is Overlay.Won -> WinOverlay(overlay, state.mode, onEvent, onStar, onChest)
            is Overlay.Lost -> LostOverlay(overlay, onEvent)
        }
    }
}
