package dev.kevin.kevconte.presentation.feedback

import dev.kevin.kevconte.domain.model.GameSettings
import dev.kevin.kevconte.domain.model.Level
import dev.kevin.kevconte.game.BoardFeedback
import dev.kevin.kit.ui.Haptics
import dev.kevin.kit.ui.SoundPlayer

/** Noms des sons de la banque (synthétisés par `outils/sons.py`). */
object Sounds {
    /** Une note de kora par image racontée, de plus en plus haute. */
    const val TELL_STEPS = Level.MAX_PANELS
    const val MUSIC = "musique"
    const val DEAL = "donne"
    const val PICK = "prendre"
    const val SWAP = "echange"
    const val PINNED = "cloue"
    const val CHUTE = "chute"
    const val STOP = "arret"
    const val UNDO = "annuler"
    const val HINT = "indice"
    const val UI = "interface"
    const val VICTORY = "victoire"
    const val DEFEAT = "echec"
    const val CHEST = "coffre"

    fun tell(step: Int) = "note_$step"

    fun star(i: Int) = "etoile_$i"

    val ALL: List<String> =
        (0 until TELL_STEPS).map(::tell) +
            listOf(MUSIC, DEAL, PICK, SWAP, PINNED, CHUTE, STOP, UNDO, HINT, UI, VICTORY, DEFEAT, CHEST) +
            (0..2).map(::star)
}

/** Sons et vibrations du jeu, selon les réglages du joueur. */
class GameFeedback(
    private val sounds: SoundPlayer,
    private val haptics: Haptics,
    private val settings: () -> GameSettings,
) : BoardFeedback {
    private val sfx: Float get() = settings().sfx.toFloat()
    private val hapticsOn: Boolean get() = settings().haptics

    override fun deal() = sounds.play(Sounds.DEAL, sfx)

    override fun pick() {
        sounds.play(Sounds.PICK, sfx)
        if (hapticsOn) haptics.tick()
    }

    override fun swap() {
        sounds.play(Sounds.SWAP, sfx)
        if (hapticsOn) haptics.click()
    }

    override fun pinned() {
        sounds.play(Sounds.PINNED, sfx)
        if (hapticsOn) haptics.thud(PINNED_THUD)
    }

    /** Chaque image racontée joue une note plus haute que la précédente. */
    override fun tell(step: Int) {
        sounds.play(Sounds.tell(step.coerceIn(0, Sounds.TELL_STEPS - 1)), sfx)
        if (hapticsOn) haptics.tick()
    }

    override fun told(right: Boolean) {
        sounds.play(if (right) Sounds.CHUTE else Sounds.STOP, sfx)
        if (hapticsOn) haptics.thud(if (right) CHUTE_THUD else STOP_THUD)
    }

    override fun undo() {
        sounds.play(Sounds.UNDO, sfx)
        if (hapticsOn) haptics.tick()
    }

    override fun hint() {
        sounds.play(Sounds.HINT, sfx)
        if (hapticsOn) haptics.tick()
    }

    override fun win() {
        sounds.play(Sounds.VICTORY, sfx)
        if (hapticsOn) haptics.success()
    }

    override fun lose() {
        sounds.play(Sounds.DEFEAT, sfx)
        if (hapticsOn) haptics.failure()
    }

    fun ui() {
        sounds.play(Sounds.UI, sfx)
        if (hapticsOn) haptics.tick()
    }

    fun star(i: Int) {
        sounds.play(Sounds.star(i.coerceIn(0, 2)), sfx)
        if (hapticsOn) haptics.click()
    }

    fun chest() {
        sounds.play(Sounds.CHEST, sfx)
        if (hapticsOn) haptics.success()
    }

    /** Musique d'ambiance (coupée si le volume est nul). */
    fun music() {
        val v = settings().music.toFloat()
        if (v <= 0f) sounds.stopLoop() else sounds.loop(Sounds.MUSIC, v)
    }

    fun suspend(background: Boolean) = sounds.suspendAll(background)

    private companion object {
        const val PINNED_THUD = 0.6f
        const val CHUTE_THUD = 0.4f
        const val STOP_THUD = 0.8f
    }
}
