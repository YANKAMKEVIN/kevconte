package dev.kevin.kevconte.game

import dev.kevin.kevconte.domain.campaign.Feature
import dev.kevin.kevconte.domain.campaign.Lesson
import dev.kevin.kevconte.domain.model.Caption
import dev.kevin.kevconte.domain.model.Contradiction
import dev.kevin.kevconte.domain.model.GameState
import dev.kevin.kevconte.domain.model.Title
import dev.kevin.kevconte.domain.session.Hint

/** Ce qu'on joue : un niveau de la route, ou le conte du jour. */
sealed interface GameMode {
    data class Route(
        val number: Int,
    ) : GameMode

    data class Daily(
        val day: Long,
    ) : GameMode
}

/** Fenêtre affichée par-dessus le plateau (le plateau ne bouge jamais). */
sealed interface Overlay {
    data object None : Overlay

    data object Pause : Overlay

    data class Won(
        val stars: Int,
        /** Numéro du titre de victoire (ils changent à chaque fois). */
        val title: Int,
        /** Niveaux restants avant le prochain coffre (route seulement). */
        val toChest: Int,
        /** Veillée dont le coffre vient de s'ouvrir, ou -1. */
        val chest: Int,
        /** Nouveauté qui arrive au niveau suivant. */
        val unlocks: Feature?,
        /** Série de jours après ce conte du jour, ou 0 sur la route. */
        val streak: Int,
        /** Titre du conte et sa chute, rappelés dans la fenêtre (l'écran les dit dans la langue du joueur). */
        val story: Title,
        val chute: Caption,
    ) : Overlay

    /** Le griot s'est arrêté : ce qui cloche, et la règle oubliée. */
    data class Lost(
        val contradiction: Contradiction,
    ) : Overlay
}

/** Ce que la main du tutoriel montre. */
sealed interface Pointer {
    /** Le bouton « Raconter ». */
    data object Tell : Pointer

    /** Glisser l'image de la case [from] sur la case [to]. */
    data class Drag(
        val from: Int,
        val to: Int,
    ) : Pointer
}

/** Une image clouée touchée : l'écran la fait trembler et le dit. */
data class PinnedTap(
    val slot: Int,
    /** Change à chaque toucher, pour rejouer l'effet. */
    val stamp: Int,
)

data class GameUiState(
    val mode: GameMode,
    val game: GameState,
    val canUndo: Boolean = false,
    /** Case choisie d'un premier toucher (le second toucher échange). */
    val selected: Int? = null,
    val hint: Hint? = null,
    /** Les deux images fautives du dernier récit raté, montrées jusqu'au prochain échange. */
    val clash: Contradiction? = null,
    val pinned: PinnedTap? = null,
    val lesson: Lesson? = null,
    val pointAt: Pointer? = null,
    val overlay: Overlay = Overlay.None,
    /** Prochaine nouveauté de la route, annoncée sous le plateau. */
    val upcoming: Feature? = null,
)

sealed interface GameEvent {
    /** Toucher une case : choisir l'image, ou l'échanger avec celle déjà choisie. */
    data class SlotTapped(
        val slot: Int,
    ) : GameEvent

    /** Une image commence à être glissée depuis la case [slot]. */
    data class DragStarted(
        val slot: Int,
    ) : GameEvent

    /** Une image glissée depuis [from] est lâchée sur [to] (`null` : hors de la grille). */
    data class Dropped(
        val from: Int,
        val to: Int?,
    ) : GameEvent

    data object TellClicked : GameEvent

    data object UndoClicked : GameEvent

    data object HintClicked : GameEvent

    data object RestartClicked : GameEvent

    data object PauseClicked : GameEvent

    data object ResumeClicked : GameEvent

    data object HintDismissed : GameEvent

    /** Après un récit raté : on referme la fenêtre pour corriger (les images fautives restent signalées). */
    data object FixClicked : GameEvent

    /** Gérés par l'écran (navigation) : niveau suivant et retour à l'accueil. */
    data object NextClicked : GameEvent

    data object HomeClicked : GameEvent
}

/** Sons et vibrations du plateau (fournis par l'appli, muets en test). */
interface BoardFeedback {
    fun deal()

    fun pick()

    fun swap()

    fun pinned()

    /** Le griot raconte l'image [step] (une note plus haute à chaque image). */
    fun tell(step: Int)

    /** Fin du récit : la chute tombe ([right]) ou le griot s'arrête net. */
    fun told(right: Boolean)

    fun undo()

    fun hint()

    fun win()

    fun lose()

    object Silent : BoardFeedback {
        override fun deal() = Unit

        override fun pick() = Unit

        override fun swap() = Unit

        override fun pinned() = Unit

        override fun tell(step: Int) = Unit

        override fun told(right: Boolean) = Unit

        override fun undo() = Unit

        override fun hint() = Unit

        override fun win() = Unit

        override fun lose() = Unit
    }
}
