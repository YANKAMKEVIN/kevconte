package dev.kevin.kevconte.domain.model

/**
 * Un niveau : un conte, l'ordre de départ des vignettes ([start] : numéro de la vignette posée sur chaque case)
 * et les cases clouées ([pinned]) dont la vignette est déjà à sa place et ne bouge pas.
 */
data class Level(
    val story: Story,
    val start: List<Int>,
    val pinned: Set<Int> = emptySet(),
) {
    val size: Int get() = story.size

    companion object {
        /** Vignettes au plus dans un conte (une partie se rejoue coup par coup : un coup tient dans 0..63). */
        const val MAX_PANELS = 8
    }
}

enum class Status { PLAYING, TELLING, WON }

/**
 * État d'une partie : [order] donne, case par case, la vignette qui s'y trouve. [status] passe à TELLING
 * pendant que le griot raconte un ordre juste, puis à WON.
 */
data class GameState(
    val level: Level,
    val order: List<Int>,
    val status: Status = Status.PLAYING,
) {
    val solved: Boolean get() = order.indices.all { order[it] == it }
}

/**
 * Deux vignettes dans le mauvais ordre : la case [early] montre [track] dans l'état [high],
 * la case [late], plus loin, dans l'état [low] qui vient pourtant avant. [kind] dit de quel objet il s'agit.
 */
data class Contradiction(
    val early: Int,
    val late: Int,
    val track: Int,
    val kind: ThingKind,
    val high: Int,
    val low: Int,
)

/** Ce que donne un échange demandé par le joueur. */
sealed interface MoveResult {
    data class Moved(
        val state: GameState,
        val from: Int,
        val to: Int,
    ) : MoveResult

    /** Une des deux cases est clouée. */
    data class Pinned(
        val slot: Int,
    ) : MoveResult

    /** Échange sans objet (même case, case hors du plateau, partie finie). */
    data object Ignored : MoveResult
}

/** Ce que donne « Raconter ». */
sealed interface TellResult {
    /** L'ordre est juste : le griot raconte tout, jusqu'à la chute. */
    data class Right(
        val state: GameState,
    ) : TellResult

    /** Le griot s'arrête à la case [Contradiction.late] : quelque chose cloche. */
    data class Wrong(
        val contradiction: Contradiction,
    ) : TellResult

    data object Ignored : TellResult
}
