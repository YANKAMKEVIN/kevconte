package dev.kevin.kevconte.domain.session

import dev.kevin.kevconte.domain.model.Contradiction
import dev.kevin.kevconte.domain.model.GameState
import dev.kevin.kevconte.domain.model.Level
import dev.kevin.kevconte.domain.model.MoveResult
import dev.kevin.kevconte.domain.model.Status
import dev.kevin.kevconte.domain.model.TellResult
import dev.kevin.kevconte.domain.rules.Rules

/** Un indice qui s'explique. */
sealed interface Hint {
    /** Deux images dans le mauvais ordre, et ce qui le prouve. */
    data class Explain(
        val contradiction: Contradiction,
    ) : Hint

    /** Tout se tient : il n'y a plus qu'à faire raconter le griot. */
    data object Ready : Hint
}

/** Partie en cours, telle qu'on la sauvegarde : les échanges joués et l'aide utilisée. */
data class SavedRun(
    val moves: List<Int> = emptyList(),
    val undos: Int = 0,
    val hints: Int = 0,
    val fails: Int = 0,
) {
    /** Rien à garder tant qu'on n'a ni échangé, ni demandé d'indice, ni raté de récit. */
    val started: Boolean get() = moves.isNotEmpty() || hints > 0 || fails > 0
}

/**
 * Une partie sur un niveau : ordre courant, historique pour annuler (gratuit et illimité), indices,
 * récits ratés, et décompte de l'aide pour les étoiles. Un échange se sauvegarde en un nombre : `de * 8 + vers`.
 */
class GameSession(
    val level: Level,
    saved: SavedRun = SavedRun(),
) {
    private val history = ArrayList<GameState>()
    private val played = ArrayList<Int>()

    var state: GameState = Rules.initial(level)
        private set

    var undos: Int = saved.undos
        private set

    var hints: Int = saved.hints
        private set

    var fails: Int = saved.fails
        private set

    val moves: List<Int> get() = played.toList()

    val canUndo: Boolean get() = history.isNotEmpty() && state.status == Status.PLAYING

    init {
        // Une sauvegarde abîmée s'arrête au premier échange impossible : la partie reste jouable.
        for (code in saved.moves) {
            if (swap(code / Level.MAX_PANELS, code % Level.MAX_PANELS) !is MoveResult.Moved) break
        }
    }

    fun swap(
        from: Int,
        to: Int,
    ): MoveResult {
        val result = Rules.swap(state, from, to)
        if (result is MoveResult.Moved) {
            history += state
            played += from * Level.MAX_PANELS + to
            state = result.state
        }
        return result
    }

    /** Le joueur demande au griot de raconter. Un ordre faux compte comme un récit raté. */
    fun tell(): TellResult {
        val result = Rules.tell(state)
        when (result) {
            is TellResult.Right -> state = result.state
            is TellResult.Wrong -> fails++
            TellResult.Ignored -> Unit
        }
        return result
    }

    /** Le conte raconté jusqu'à la chute : la partie est gagnée. */
    fun finish() {
        state = Rules.finish(state)
    }

    fun undo(): Boolean {
        if (!canUndo) return false
        state = history.removeAt(history.lastIndex)
        played.removeAt(played.lastIndex)
        undos++
        return true
    }

    fun restart() {
        history.clear()
        played.clear()
        state = Rules.initial(level)
        undos = 0
        hints = 0
        fails = 0
    }

    fun snapshot(): SavedRun = SavedRun(moves, undos, hints, fails)

    /** Demande un indice sur l'ordre actuel (il coûte une étoile, sauf s'il n'y a plus rien à corriger). */
    fun hint(): Hint? {
        if (state.status != Status.PLAYING) return null
        val hint = hintFor(state)
        if (hint is Hint.Explain) hints++
        return hint
    }

    /** Étoiles d'une victoire : 3 sans indice ni récit raté, 2 sans indice, 1 sinon. */
    fun stars(): Int =
        when {
            hints == 0 && fails == 0 -> 3
            hints == 0 -> 2
            else -> 1
        }

    companion object {
        /**
         * Indice pour l'ordre [state] : la contradiction la plus resserrée (deux images proches se comparent
         * d'un coup d'œil), sans déplacer aucune image à la place du joueur.
         */
        fun hintFor(state: GameState): Hint {
            val all = Rules.contradictions(state.level.story, state.order)
            val best = all.minWithOrNull(compareBy<Contradiction>({ it.late - it.early }, { it.late })) ?: return Hint.Ready
            return Hint.Explain(best)
        }
    }
}
