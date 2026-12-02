package dev.kevin.kevconte.ui.game

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.IntOffset
import dev.kevin.kevconte.domain.model.Status
import dev.kevin.kevconte.domain.session.Hint
import dev.kevin.kevconte.game.GameEvent
import dev.kevin.kevconte.game.GameUiState
import dev.kevin.kevconte.game.Overlay
import dev.kevin.kevconte.game.Pointer
import dev.kevin.kevconte.resources.Res
import dev.kevin.kevconte.resources.panel_clash
import dev.kevin.kevconte.resources.panel_hinted
import dev.kevin.kevconte.resources.panel_label
import dev.kevin.kevconte.resources.panel_pinned
import dev.kevin.kevconte.resources.panel_selected
import dev.kevin.kevconte.scene.BoardGeometry
import dev.kevin.kevconte.scene.BoardScene
import dev.kevin.kevconte.scene.Pt
import dev.kevin.kevconte.ui.components.ConteIcons
import dev.kevin.kevconte.ui.components.LocalAnimated
import dev.kevin.kevconte.ui.text.rememberGriot
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.ConteTheme
import dev.kevin.kevconte.ui.theme.Dimens
import org.jetbrains.compose.resources.stringResource
import kotlin.math.PI
import kotlin.math.roundToInt
import kotlin.math.sin

/** Une image qu'on fait glisser : sa case de départ et le chemin parcouru par le doigt. */
private data class Drag(
    val slot: Int,
    val offset: Offset,
)

/**
 * Le plateau : les images du conte en grille, dessinées d'après la scène à l'instant présent. Il ne
 * redessine en continu que pendant une animation ou un glissé ; au repos, il ne coûte rien. Chaque case
 * est une cible tactile (toucher ou glisser) et un élément lu par les lecteurs d'écran.
 */
@Composable
fun BoardView(
    state: GameUiState,
    scene: BoardScene,
    now: () -> Long,
    onEvent: (GameEvent) -> Unit,
    onTelling: (Int?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val level = state.game.level
    val animated = LocalAnimated.current
    val interactive = state.overlay == Overlay.None && state.game.status == Status.PLAYING
    var frame by remember { mutableLongStateOf(now()) }
    var drag by remember { mutableStateOf<Drag?>(null) }
    val pointing = animated && state.pointAt is Pointer.Drag
    val telling by rememberUpdatedState(onTelling)
    LaunchedEffect(state.game, state.overlay, state.pinned?.stamp, pointing) {
        do {
            withFrameNanos { }
            val t = now()
            frame = t
            telling(scene.telling(t)?.takeIf { !it.stopped }?.slot)
        } while (scene.animating(t) || pointing)
    }
    val measurer = rememberTextMeasurer()
    val numberStyle = ConteTheme.type.label.copy(color = ConteColors.Ink)
    BoxWithConstraints(modifier.fillMaxSize()) {
        val density = LocalDensity.current
        val g =
            remember(constraints.maxWidth, constraints.maxHeight, level.size) {
                BoardGeometry(constraints.maxWidth.toFloat(), constraints.maxHeight.toFloat(), level.size)
            }
        val marks = marksFor(state)
        Canvas(Modifier.fillMaxSize().testTag("plateau")) {
            drawBoard(g, state, scene, frame, drag, marks, measurer, numberStyle)
        }
        for (slot in 0 until level.size) {
            SlotTarget(
                slot = slot,
                g = g,
                state = state,
                mark = marks[slot],
                onEvent = { if (interactive) onEvent(it) },
                onDrag = { if (interactive && slot !in level.pinned) drag = it },
            )
        }
        val hand = state.pointAt as? Pointer.Drag
        if (hand != null && interactive) {
            val period = (frame % HAND_MS) / HAND_MS.toFloat()
            val t = if (animated) (period * HAND_TRAVEL).coerceAtMost(1f) else 0f
            val p = g.between(hand.from, hand.to, BoardScene.easeInOut(t))
            val size = with(density) { Dimens.hand.toPx() }
            Icon(
                ConteIcons.Hand,
                contentDescription = null,
                tint = ConteColors.Ink,
                modifier =
                    Modifier
                        .offset { IntOffset((p.x - size * HAND_TIP_X).roundToInt(), (p.y - size * HAND_TIP_Y).roundToInt()) }
                        .size(Dimens.hand),
            )
        }
    }
}

/** La marque de chaque case : choisie, montrée par l'indice, fautive, ou racontée. */
private fun marksFor(state: GameUiState): List<CardMark> {
    val hint = (state.hint as? Hint.Explain)?.contradiction
    val clash = state.clash ?: (state.overlay as? Overlay.Lost)?.contradiction
    return List(state.game.order.size) { slot ->
        when {
            clash != null && (slot == clash.early || slot == clash.late) -> CardMark.CLASH
            hint != null && (slot == hint.early || slot == hint.late) -> CardMark.HINT
            slot == state.selected -> CardMark.SELECTED
            else -> CardMark.NONE
        }
    }
}

/** Cible d'une case : un toucher choisit ou échange, un glissé emporte l'image et la lâche ailleurs. */
@Composable
private fun SlotTarget(
    slot: Int,
    g: BoardGeometry,
    state: GameUiState,
    mark: CardMark,
    onEvent: (GameEvent) -> Unit,
    onDrag: (Drag?) -> Unit,
) {
    val density = LocalDensity.current
    val frame = g.slot(slot)
    val panel = state.game.level.story.panels[state.game.order[slot]]
    val label = stringResource(Res.string.panel_label, slot + 1, rememberGriot().describe(panel))
    val states =
        listOfNotNull(
            stringResource(Res.string.panel_selected).takeIf { mark == CardMark.SELECTED },
            stringResource(Res.string.panel_pinned).takeIf { slot in state.game.level.pinned },
            stringResource(Res.string.panel_hinted).takeIf { mark == CardMark.HINT },
            stringResource(Res.string.panel_clash).takeIf { mark == CardMark.CLASH },
        ).joinToString(", ")
    val events by rememberUpdatedState(onEvent)
    val drags by rememberUpdatedState(onDrag)
    Box(
        Modifier
            .offset { IntOffset(frame.left.roundToInt(), frame.top.roundToInt()) }
            .size(with(density) { frame.width.toDp() }, with(density) { frame.height.toDp() })
            .testTag("case-$slot")
            .semantics {
                contentDescription = label
                stateDescription = states
                role = Role.Button
                onClick {
                    events(GameEvent.SlotTapped(slot))
                    true
                }
            }.pointerInput(slot, g) {
                awaitEachGesture {
                    val down = awaitFirstDown()
                    var moved = Offset.Zero
                    var dragging = false
                    while (true) {
                        val event = awaitPointerEvent()
                        val change = event.changes.firstOrNull { it.id == down.id } ?: break
                        if (!change.pressed) {
                            change.consume()
                            break
                        }
                        moved += change.position - change.previousPosition
                        if (!dragging && moved.getDistance() > viewConfiguration.touchSlop) {
                            dragging = true
                            events(GameEvent.DragStarted(slot))
                        }
                        if (dragging) {
                            change.consume()
                            drags(Drag(slot, moved))
                        }
                    }
                    if (dragging) {
                        val c = frame.center
                        drags(null)
                        events(GameEvent.Dropped(slot, g.dropTarget(Pt(c.x + moved.x, c.y + moved.y))))
                    } else {
                        events(GameEvent.SlotTapped(slot))
                    }
                }
            },
    )
}

@Suppress("LongParameterList", "CyclomaticComplexMethod")
private fun DrawScope.drawBoard(
    g: BoardGeometry,
    state: GameUiState,
    scene: BoardScene,
    t: Long,
    drag: Drag?,
    marks: List<CardMark>,
    measurer: TextMeasurer,
    numberStyle: TextStyle,
) {
    val level = state.game.level
    val told = scene.telling(t)
    val order = state.game.order
    // Pendant le récit, seule l'image racontée se distingue ; ce qui cloche s'allume quand le griot s'arrête.
    val telling = told != null && !told.stopped && !told.chute
    val shown = order.indices.map { if (telling) (if (told?.slot == it) CardMark.TOLD else CardMark.NONE) else marks[it] }
    // Les images au repos d'abord, celles qui bougent ensuite, celle qu'on tient par-dessus tout.
    val panels = order.indices.map { order[it] }
    val (still, moving) = panels.partition { scene.pose(it, t).progress >= 1f && order.indexOf(it) != drag?.slot }
    (still + moving).forEach { panel ->
        val pose = scene.pose(panel, t)
        val slot = pose.to
        val center = g.between(pose.from, pose.to, pose.progress)
        val held = drag?.slot == slot
        val shake = if (pose.shake >= 0f) sin(pose.shake * PI.toFloat() * SHAKES) * g.cardWidth * SHAKE * (1f - pose.shake) else 0f
        val cx = center.x + shake + (if (held) drag?.offset?.x ?: 0f else 0f)
        val cy = center.y + (if (held) drag?.offset?.y ?: 0f else 0f)
        val mark = shown[slot]
        val grow = pose.scale * (if (held || mark == CardMark.SELECTED) LIFT else 1f) * (if (mark == CardMark.TOLD) LIFT else 1f)
        val w = g.cardWidth
        val h = g.cardHeight
        withTransform({
            translate(cx - w / 2, cy - h / 2)
            scale(grow, grow, Offset(w / 2, h / 2))
        }) {
            drawCard(level.story.panels[panel], level.story.backdrop, w, h, mark, slot in level.pinned)
        }
    }
    for (slot in order.indices) {
        val sign =
            when (shown[slot]) {
                CardMark.CLASH -> measurer.measure("!", numberStyle)
                CardMark.HINT -> measurer.measure("?", numberStyle)
                else -> null
            }
        drawSlotBadges(g.slot(slot), measurer.measure("${slot + 1}", numberStyle), shown[slot], sign)
    }
}

private const val HAND_MS = 1600L
private const val HAND_TRAVEL = 1.4f
private const val HAND_TIP_X = 0.38f
private const val HAND_TIP_Y = 0.12f
private const val SHAKES = 6f
private const val SHAKE = 0.05f
private const val LIFT = 1.05f
