package dev.kevin.kevconte.ui.album

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.kevin.kevconte.domain.campaign.Campaign
import dev.kevin.kevconte.presentation.album.AlbumUiState
import dev.kevin.kevconte.presentation.album.AlbumViewModel
import dev.kevin.kevconte.presentation.album.StageCard
import dev.kevin.kevconte.resources.Res
import dev.kevin.kevconte.resources.album_best_streak
import dev.kevin.kevconte.resources.album_beyond
import dev.kevin.kevconte.resources.album_locked
import dev.kevin.kevconte.resources.album_progress
import dev.kevin.kevconte.resources.album_stamp_done
import dev.kevin.kevconte.resources.album_stamp_todo
import dev.kevin.kevconte.resources.album_title
import dev.kevin.kevconte.resources.back
import dev.kevin.kevconte.resources.stars
import dev.kevin.kevconte.ui.components.ConteIcons
import dev.kevin.kevconte.ui.components.MenuScaffold
import dev.kevin.kevconte.ui.components.ProgressPill
import dev.kevin.kevconte.ui.scene.drawPanel
import dev.kevin.kevconte.ui.text.rememberGriot
import dev.kevin.kevconte.ui.text.stageName
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.ConteTheme
import dev.kevin.kevconte.ui.theme.Dimens
import dev.kevin.kevconte.ui.theme.Spacing
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AlbumScreen(viewModel: AlbumViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    AlbumScreenContent(state, viewModel::onBack)
}

/** Le recueil : une page par veillée, avec les titres des contes gagnés et son coffre une fois les dix contes justes. */
@Composable
fun AlbumScreenContent(
    state: AlbumUiState,
    onBack: () -> Unit,
) {
    MenuScaffold(stringResource(Res.string.album_title), stringResource(Res.string.back), onBack, "ecran-carnet") {
        Column(
            Modifier.verticalScroll(rememberScrollState()).padding(bottom = Spacing.xl),
            verticalArrangement = Arrangement.spacedBy(Spacing.m),
        ) {
            Text(
                pluralStringResource(Res.plurals.stars, state.stars, state.stars) + " · " +
                    pluralStringResource(Res.plurals.album_best_streak, state.bestStreak, state.bestStreak),
                style = ConteTheme.type.bodyStrong,
            )
            state.stages.forEach { Stage(it) }
            if (state.beyond > 0) {
                Text(pluralStringResource(Res.plurals.album_beyond, state.beyond, state.beyond), style = ConteTheme.type.body)
            }
        }
    }
}

@Composable
private fun Stage(card: StageCard) {
    val reached = card.won > 0 || card.current
    val shape = RoundedCornerShape(Dimens.cardRadius)
    Row(
        Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(if (reached) ConteColors.Paper else ConteColors.CreamDeep)
            .border(Dimens.border, if (card.current) ConteColors.Action else ConteColors.Line, shape)
            .padding(Spacing.m)
            .testTag("veillee-${card.index}"),
        horizontalArrangement = Arrangement.spacedBy(Spacing.m),
    ) {
        Stamp(card)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            Text(stringResource(stageName(card.index)), style = ConteTheme.type.heading)
            if (reached) {
                ProgressPill(card.won / Campaign.STAGE.toFloat(), Modifier.fillMaxWidth())
                Text(
                    stringResource(Res.string.album_progress, card.won, Campaign.STAGE) + " · " +
                        pluralStringResource(Res.plurals.stars, card.stars, card.stars),
                    style = ConteTheme.type.label,
                )
                val griot = rememberGriot()
                card.titles.forEach { Text("· ${griot.title(it)}", style = ConteTheme.type.caption) }
            } else {
                Text(stringResource(Res.string.album_locked, card.index * Campaign.STAGE + 1), style = ConteTheme.type.label)
            }
        }
    }
}

/** Le coffre de la veillée : une fois ouvert, la dernière image de son premier conte, en médaillon ; un cadenas sinon. */
@Composable
private fun Stamp(card: StageCard) {
    val label = stringResource(if (card.stamped) Res.string.album_stamp_done else Res.string.album_stamp_todo)
    val story = Campaign.TALES[card.index * Campaign.STAGE]
    Box(Modifier.size(Dimens.stamp).semantics { contentDescription = label }, contentAlignment = Alignment.Center) {
        if (card.stamped) {
            Canvas(Modifier.size(Dimens.stamp).clip(CircleShape).clearAndSetSemantics {}) {
                drawPanel(story.panels.last(), story.backdrop, size.width, size.height)
            }
            Box(Modifier.size(Dimens.stamp).border(Dimens.border * 2, ConteColors.Gold, CircleShape))
        } else {
            Icon(ConteIcons.Lock, contentDescription = null, tint = ConteColors.InkFaint, modifier = Modifier.size(Dimens.icon))
        }
    }
}
