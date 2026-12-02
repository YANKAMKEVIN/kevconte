package dev.kevin.kevconte.scene

import dev.kevin.kevconte.domain.model.GameState

/** Durées des animations, en millisecondes. Tout à zéro en mode rapide (parcours automatisés). */
data class Timing(
    val dealMs: Long = 260,
    val dealGapMs: Long = 60,
    val swapMs: Long = 220,
    val bumpMs: Long = 300,
    val tellStepMs: Long = 380,
    val chuteMs: Long = 650,
    val flashMs: Long = 900,
    /** Frise résolue laissée à l'écran, récit fini, avant la fenêtre de victoire. */
    val solvedHoldMs: Long = 900,
) {
    companion object {
        val INSTANT = Timing(0, 0, 0, 0, 0, 0, 0, 0)
    }
}

enum class CueKind { DEAL, SWAP, TELL, CHUTE, STOP }

/** Un son à jouer à l'instant [at] ; [step] monte d'une note à chaque image racontée. */
data class Cue(
    val at: Long,
    val kind: CueKind,
    val step: Int = 0,
)

/** Où en est une vignette : entre deux cases pendant un échange, grossie à l'apparition, secouée si clouée. */
data class CardPose(
    val from: Int,
    val to: Int,
    val progress: Float,
    val scale: Float,
    /** Avancement du tremblement « clouée » (0..1), ou -1. */
    val shake: Float,
)

/** Ce que le griot raconte à l'instant donné. */
data class Telling(
    /** Case éclairée, ou -1 avant le début. */
    val slot: Int,
    /** Avancement dans cette case (0..1). */
    val progress: Float,
    /** La chute est tombée (dernière image d'un conte juste). */
    val chute: Boolean,
    /** Le griot s'est arrêté : les deux images fautives clignotent. */
    val stopped: Boolean,
)

/**
 * La scène animée du plateau, en Kotlin pur : la donne des images (rebond à l'apparition), les échanges,
 * le tremblement d'une image clouée et le récit du griot, case après case. L'écran la lit à chaque image
 * et ne redessine que tant que [animating] est vrai.
 */
class BoardScene(
    private val count: Int,
    private val timing: Timing = Timing(),
) {
    private val slotOf = IntArray(count) { it }
    private val fromOf = IntArray(count) { it }
    private val moveAt = LongArray(count) { PAST }
    private val dealAt = LongArray(count) { PAST }
    private val shakeAt = LongArray(count) { NEVER }
    private var tellAt = NEVER
    private var tellUntil = -1
    private var tellRight = false

    /** Instant où toutes les animations lancées seront finies. */
    var settleAt: Long = PAST
        private set

    /** Remet la scène dans l'état [state], sans animation (reprise, annulation, recommencer). */
    fun reset(state: GameState) {
        state.order.forEachIndexed { slot, panel ->
            slotOf[panel] = slot
            fromOf[panel] = slot
        }
        moveAt.fill(PAST)
        dealAt.fill(PAST)
        shakeAt.fill(NEVER)
        tellAt = NEVER
        tellUntil = -1
        settleAt = PAST
    }

    /** Les images arrivent une à une avec un rebond ; renvoie le son de la donne. */
    fun deal(
        state: GameState,
        now: Long,
    ): List<Cue> {
        reset(state)
        state.order.forEachIndexed { slot, panel ->
            dealAt[panel] = now + slot * timing.dealGapMs
            settle(dealAt[panel] + timing.dealMs)
        }
        return listOf(Cue(now, CueKind.DEAL))
    }

    /** Les images des cases [a] et [b] (désormais dans [state]) changent de place. */
    fun swap(
        state: GameState,
        a: Int,
        b: Int,
        now: Long,
    ): List<Cue> {
        for (slot in listOf(a, b)) {
            val panel = state.order[slot]
            fromOf[panel] = slotOf[panel]
            slotOf[panel] = slot
            moveAt[panel] = now
        }
        settle(now + timing.swapMs)
        return listOf(Cue(now, CueKind.SWAP))
    }

    /** L'image [panel] est clouée : elle tremble. */
    fun shake(
        panel: Int,
        now: Long,
    ) {
        shakeAt[panel] = now
        settle(now + timing.bumpMs)
    }

    /**
     * Le griot raconte les cases 0..[until] ; [right] : le conte est juste et la chute tombe à la fin,
     * sinon il s'arrête sur [until]. Renvoie les sons, dans l'ordre.
     */
    fun tell(
        until: Int,
        right: Boolean,
        now: Long,
    ): List<Cue> {
        tellAt = now
        tellUntil = until.coerceIn(0, count - 1)
        tellRight = right
        val cues = (0..tellUntil).map { Cue(now + it * timing.tellStepMs, CueKind.TELL, it) }.toMutableList()
        val end = now + (tellUntil + 1) * timing.tellStepMs
        cues += Cue(end, if (right) CueKind.CHUTE else CueKind.STOP)
        settle(end + if (right) timing.chuteMs else timing.flashMs)
        return cues
    }

    /** Le récit s'interrompt (annuler, corriger) : plus rien n'est éclairé. */
    fun stopTelling() {
        tellAt = NEVER
        tellUntil = -1
    }

    private fun settle(at: Long) {
        if (at > settleAt) settleAt = at
    }

    fun animating(now: Long): Boolean = now < settleAt

    fun pose(
        panel: Int,
        now: Long,
    ): CardPose {
        val move = ratio(now, moveAt[panel], timing.swapMs)
        val deal = ratio(now, dealAt[panel], timing.dealMs)
        val scale = if (now < dealAt[panel]) 0f else popScale(deal)
        val shake = if (shakeAt[panel] != NEVER && now < shakeAt[panel] + timing.bumpMs) ratio(now, shakeAt[panel], timing.bumpMs) else -1f
        return CardPose(fromOf[panel], slotOf[panel], easeInOut(move), scale, shake)
    }

    fun telling(now: Long): Telling? {
        if (tellAt == NEVER || now < tellAt) return null
        val elapsed = now - tellAt
        val step = if (timing.tellStepMs <= 0) tellUntil + 1 else (elapsed / timing.tellStepMs).toInt()
        val done = step > tellUntil
        val slot = step.coerceAtMost(tellUntil)
        val progress = if (done || timing.tellStepMs <= 0) 1f else (elapsed % timing.tellStepMs).toFloat() / timing.tellStepMs
        return Telling(slot, progress, chute = done && tellRight, stopped = done && !tellRight)
    }

    private fun ratio(
        now: Long,
        start: Long,
        duration: Long,
    ): Float = if (duration <= 0 || start == PAST) 1f else ((now - start).toFloat() / duration).coerceIn(0f, 1f)

    companion object {
        private const val NEVER = Long.MAX_VALUE
        private const val PAST = Long.MIN_VALUE / 4
        private const val OVERSHOOT = 1.12f
        private const val POP_PEAK = 0.7f

        /** Rebond d'apparition : de 0,6 à 1,12 puis 1. */
        fun popScale(t: Float): Float =
            if (t < POP_PEAK) {
                POP_FROM + (OVERSHOOT - POP_FROM) * (t / POP_PEAK)
            } else {
                OVERSHOOT + (1f - OVERSHOOT) * ((t - POP_PEAK) / (1f - POP_PEAK))
            }

        fun easeInOut(t: Float): Float = if (t < HALF) 2 * t * t else 1 - (-2 * t + 2) * (-2 * t + 2) / 2

        private const val POP_FROM = 0.6f
        private const val HALF = 0.5f
    }
}
