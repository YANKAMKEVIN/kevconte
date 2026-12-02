package dev.kevin.kevconte.game

import dev.kevin.kevconte.domain.campaign.Campaign
import dev.kevin.kevconte.domain.campaign.Daily
import dev.kevin.kevconte.domain.campaign.Feature
import dev.kevin.kevconte.domain.campaign.Lesson
import dev.kevin.kevconte.domain.model.Level
import dev.kevin.kevconte.domain.model.MoveResult
import dev.kevin.kevconte.domain.model.Status
import dev.kevin.kevconte.domain.model.TellResult
import dev.kevin.kevconte.domain.session.GameSession
import dev.kevin.kevconte.domain.session.SavedRun
import dev.kevin.kevconte.domain.usecase.ObserveProgressUseCase
import dev.kevin.kevconte.domain.usecase.RecordDailyWinUseCase
import dev.kevin.kevconte.domain.usecase.RecordWinUseCase
import dev.kevin.kevconte.domain.usecase.SaveDailyRunUseCase
import dev.kevin.kevconte.domain.usecase.SaveRunUseCase
import dev.kevin.kevconte.scene.BoardScene
import dev.kevin.kevconte.scene.Cue
import dev.kevin.kevconte.scene.CueKind
import dev.kevin.kevconte.scene.Timing
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Ce dont une partie a besoin, fourni par l'appli. */
class GameDeps(
    val observeProgress: ObserveProgressUseCase,
    val saveRun: SaveRunUseCase,
    val saveDailyRun: SaveDailyRunUseCase,
    val recordWin: RecordWinUseCase,
    val recordDailyWin: RecordDailyWinUseCase,
    val feedback: BoardFeedback,
    val timing: Timing,
    /** Horloge monotone en millisecondes, partagée avec l'écran qui dessine la scène. */
    val clock: () -> Long,
)

/**
 * Le déroulé d'une partie, en Kotlin pur : il applique touchers et glissés aux règles, programme la scène
 * animée et les sons, sauvegarde à chaque échange, fait raconter le griot et présente victoire ou échec
 * une fois le récit fini.
 */
class GameController(
    val mode: GameMode,
    private val deps: GameDeps,
    private val scope: CoroutineScope,
) {
    val level: Level
    private val session: GameSession
    val scene: BoardScene
    private val mutable: MutableStateFlow<GameUiState>
    private var pinnedStamp = 0
    private var outcome: Job? = null

    val state: StateFlow<GameUiState>

    init {
        val progress = deps.observeProgress().value
        val saved: SavedRun?
        when (mode) {
            is GameMode.Route -> {
                level = Campaign.level(mode.number)
                saved = progress.run.takeIf { mode.number == progress.level }
            }
            is GameMode.Daily -> {
                level = Daily.level(mode.day)
                saved = progress.daily.run.takeIf { progress.daily.runDay == mode.day }
            }
        }
        session = GameSession(level, saved ?: SavedRun())
        scene = BoardScene(level.size, deps.timing)
        play(scene.deal(session.state, deps.clock()))
        mutable = MutableStateFlow(snapshot(GameUiState(mode, session.state)))
        state = mutable.asStateFlow()
    }

    fun onEvent(event: GameEvent) {
        when (event) {
            is GameEvent.SlotTapped -> tapped(event.slot)
            is GameEvent.DragStarted -> dragStarted(event.slot)
            is GameEvent.Dropped -> dropped(event.from, event.to)
            GameEvent.TellClicked -> tell()
            GameEvent.UndoClicked -> undo()
            GameEvent.HintClicked -> hint()
            GameEvent.RestartClicked -> restart()
            GameEvent.PauseClicked -> if (state.value.overlay == Overlay.None) mutable.update { it.copy(overlay = Overlay.Pause) }
            GameEvent.ResumeClicked -> if (state.value.overlay == Overlay.Pause) mutable.update { it.copy(overlay = Overlay.None) }
            GameEvent.HintDismissed -> mutable.update { it.copy(hint = null) }
            GameEvent.FixClicked -> fix()
            GameEvent.NextClicked, GameEvent.HomeClicked -> Unit
        }
    }

    private val playing: Boolean get() = state.value.overlay == Overlay.None && session.state.status == Status.PLAYING

    private fun tapped(slot: Int) {
        if (!playing || slot !in session.state.order.indices) return
        val selected = state.value.selected
        when {
            selected == slot -> mutable.update { it.copy(selected = null) }
            selected != null -> swap(selected, slot)
            slot in level.pinned -> pinned(slot)
            else -> {
                deps.feedback.pick()
                mutable.update { it.copy(selected = slot) }
            }
        }
    }

    private fun dragStarted(slot: Int) {
        if (!playing) return
        if (slot in level.pinned) pinned(slot) else deps.feedback.pick()
    }

    private fun dropped(
        from: Int,
        to: Int?,
    ) {
        if (!playing) return
        if (to == null || to == from) {
            mutable.update { it.copy(selected = null) }
            return
        }
        swap(from, to)
    }

    private fun swap(
        from: Int,
        to: Int,
    ) {
        when (val result = session.swap(from, to)) {
            is MoveResult.Moved -> {
                play(scene.swap(result.state, from, to, deps.clock()))
                save()
                mutable.update { snapshot(it).copy(selected = null, hint = null, clash = null) }
            }
            is MoveResult.Pinned -> {
                mutable.update { it.copy(selected = null) }
                pinned(result.slot)
            }
            MoveResult.Ignored -> mutable.update { it.copy(selected = null) }
        }
    }

    private fun pinned(slot: Int) {
        scene.shake(session.state.order[slot], deps.clock())
        deps.feedback.pinned()
        mutable.update { it.copy(pinned = PinnedTap(slot, ++pinnedStamp)) }
    }

    private fun tell() {
        if (!playing) return
        when (val result = session.tell()) {
            is TellResult.Right -> {
                play(scene.tell(level.size - 1, true, deps.clock()))
                save()
                mutable.update { snapshot(it).copy(selected = null, hint = null, clash = null, pinned = null) }
                // Victoire : on savoure la frise résolue un instant avant que la fenêtre ne la recouvre.
                conclude(deps.timing.solvedHoldMs) { won() }
            }
            is TellResult.Wrong -> {
                val c = result.contradiction
                play(scene.tell(c.late, false, deps.clock()))
                save()
                // Les deux images fautives s'allument quand le griot s'arrête, puis la fenêtre explique.
                mutable.update { snapshot(it).copy(selected = null, hint = null, pinned = null, clash = c) }
                conclude {
                    deps.feedback.lose()
                    mutable.update { it.copy(overlay = Overlay.Lost(c)) }
                }
            }
            TellResult.Ignored -> Unit
        }
    }

    private fun fix() {
        if (state.value.overlay !is Overlay.Lost) return
        scene.stopTelling()
        mutable.update { it.copy(overlay = Overlay.None) }
    }

    private fun undo() {
        if (!session.undo()) return
        outcome?.cancel()
        scene.reset(session.state)
        deps.feedback.undo()
        save()
        mutable.update { snapshot(it).copy(overlay = Overlay.None, selected = null, hint = null, clash = null, pinned = null) }
    }

    private fun restart() {
        outcome?.cancel()
        session.restart()
        play(scene.deal(session.state, deps.clock()))
        save()
        mutable.update { snapshot(it).copy(overlay = Overlay.None, selected = null, hint = null, clash = null, pinned = null) }
    }

    private fun hint() {
        if (!playing) return
        val hint = session.hint() ?: return
        deps.feedback.hint()
        save()
        mutable.update { it.copy(hint = hint, selected = null) }
    }

    private fun won() {
        session.finish()
        val stars = session.stars()
        val chute =
            level.story.panels
                .last()
                .caption
        val overlay =
            when (mode) {
                is GameMode.Route -> {
                    deps.recordWin(mode.number, stars)
                    val onRoute = mode.number <= Campaign.LEVELS
                    Overlay.Won(
                        stars = stars,
                        title = (mode.number * TITLE_STEP + stars) % VICTORY_TITLES,
                        toChest = if (onRoute) Campaign.toNextChest(mode.number) % Campaign.STAGE else 0,
                        chest = if (onRoute && mode.number % Campaign.STAGE == 0) mode.number / Campaign.STAGE - 1 else -1,
                        unlocks = Campaign.unlockedAt(mode.number + 1),
                        streak = 0,
                        story = level.story.title,
                        chute = chute,
                    )
                }
                is GameMode.Daily -> {
                    deps.recordDailyWin(mode.day)
                    val streak =
                        deps
                            .observeProgress()
                            .value.daily.streak
                    val title = ((mode.day % VICTORY_TITLES).toInt() + stars) % VICTORY_TITLES
                    Overlay.Won(stars, title, 0, -1, null, streak, level.story.title, chute)
                }
            }
        deps.feedback.win()
        mutable.update { snapshot(it).copy(overlay = overlay) }
    }

    /** Présente l'issue une fois le récit du griot terminé. */
    private fun conclude(
        holdMs: Long = 0,
        show: () -> Unit,
    ) {
        outcome?.cancel()
        outcome =
            scope.launch {
                delay((scene.settleAt - deps.clock()).coerceAtLeast(0) + holdMs)
                show()
            }
    }

    private fun play(cues: List<Cue>) {
        if (cues.isEmpty()) return
        scope.launch {
            for (cue in cues) {
                delay((cue.at - deps.clock()).coerceAtLeast(0).coerceAtMost(MAX_CUE_DELAY))
                when (cue.kind) {
                    CueKind.DEAL -> deps.feedback.deal()
                    CueKind.SWAP -> deps.feedback.swap()
                    CueKind.TELL -> deps.feedback.tell(cue.step)
                    CueKind.CHUTE -> deps.feedback.told(true)
                    CueKind.STOP -> deps.feedback.told(false)
                }
            }
        }
    }

    private fun save() {
        val run = session.snapshot().takeIf { session.state.status == Status.PLAYING }
        when (mode) {
            is GameMode.Route -> deps.saveRun(run)
            is GameMode.Daily -> deps.saveDailyRun(mode.day, run)
        }
    }

    private fun lesson(): Lesson? = (mode as? GameMode.Route)?.let { Campaign.lesson(it.number) }

    private fun upcoming(): Feature? {
        val number = (mode as? GameMode.Route)?.number ?: return null
        return Feature.entries.firstOrNull { it.level > number }
    }

    /** La main du tutoriel : glisser l'image qui manque à la première case fausse, puis « Raconter ». */
    private fun pointer(lesson: Lesson?): Pointer? {
        if (lesson != Lesson.TELL && lesson != Lesson.SWAP) return null
        if (session.state.status != Status.PLAYING) return null
        val order = session.state.order
        val wrong = order.indices.firstOrNull { order[it] != it } ?: return Pointer.Tell
        return Pointer.Drag(order.indexOf(wrong), wrong)
    }

    private fun snapshot(previous: GameUiState): GameUiState {
        val lesson = lesson()
        return previous.copy(
            game = session.state,
            canUndo = session.canUndo,
            lesson = lesson,
            upcoming = upcoming(),
            pointAt = pointer(lesson),
        )
    }

    companion object {
        /** Nombre de titres de victoire différents. */
        const val VICTORY_TITLES = 8
        private const val TITLE_STEP = 3
        private const val MAX_CUE_DELAY = 8_000L
    }
}
