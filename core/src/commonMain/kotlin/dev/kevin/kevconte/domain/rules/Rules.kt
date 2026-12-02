package dev.kevin.kevconte.domain.rules

import dev.kevin.kevconte.domain.model.Caption
import dev.kevin.kevconte.domain.model.Contradiction
import dev.kevin.kevconte.domain.model.GameState
import dev.kevin.kevconte.domain.model.Level
import dev.kevin.kevconte.domain.model.MoveResult
import dev.kevin.kevconte.domain.model.Panel
import dev.kevin.kevconte.domain.model.Status
import dev.kevin.kevconte.domain.model.Story
import dev.kevin.kevconte.domain.model.TellResult
import dev.kevin.kevconte.domain.model.ThingKind

/**
 * Règles du conte.
 *  - On échange deux vignettes (sauf les clouées).
 *  - Le temps ne recule pas : un objet « à sens unique » (soleil, canari, mangue…) ne revient jamais à un état
 *    antérieur. Deux vignettes où un même objet est dans des états différents sont donc ordonnées.
 *  - « Raconter » : si l'ordre est juste, le conte se joue ; sinon le griot s'arrête à la première vignette
 *    qui contredit une vignette précédente, et dit pourquoi.
 */
object Rules {
    /** Piste du ciel ; les autres pistes sont les index des objets de la vignette. */
    const val SKY = -1

    fun initial(level: Level): GameState {
        require(
            level.start.sorted() ==
                level.story.panels.indices
                    .toList(),
        ) { "Ordre de départ invalide" }
        require(level.pinned.all { it in level.start.indices && level.start[it] == it }) { "Clou mal placé" }
        return GameState(level, level.start)
    }

    fun swap(
        state: GameState,
        from: Int,
        to: Int,
    ): MoveResult {
        val slots = state.order.indices
        if (state.status != Status.PLAYING || from == to || from !in slots || to !in slots) return MoveResult.Ignored
        if (from in state.level.pinned) return MoveResult.Pinned(from)
        if (to in state.level.pinned) return MoveResult.Pinned(to)
        val order = state.order.toMutableList()
        order[from] = state.order[to]
        order[to] = state.order[from]
        return MoveResult.Moved(state.copy(order = order), from, to)
    }

    fun tell(state: GameState): TellResult {
        if (state.status != Status.PLAYING) return TellResult.Ignored
        val first = firstContradiction(state.level.story, state.order) ?: return TellResult.Right(state.copy(status = Status.TELLING))
        return TellResult.Wrong(first)
    }

    /** Fin du conte raconté : la partie est gagnée. */
    fun finish(state: GameState): GameState = if (state.status == Status.TELLING) state.copy(status = Status.WON) else state

    /** État de chaque piste « à sens unique » d'une vignette : le ciel, puis les objets. */
    fun facts(panel: Panel): Map<Int, Pair<ThingKind, Int>> {
        val map = LinkedHashMap<Int, Pair<ThingKind, Int>>()
        map[SKY] = ThingKind.SOLEIL to panel.sky
        panel.things.forEachIndexed { i, t -> if (t.kind.monotone) map[i] = t.kind to t.state }
        return map
    }

    /**
     * Si la vignette [a] doit venir après [b] : première piste commune où [a] est plus avancée.
     * Renvoie la piste, ou `null` si rien ne les ordonne dans ce sens.
     */
    fun after(
        a: Panel,
        b: Panel,
    ): Int? {
        val fb = facts(b)
        return facts(a).entries.firstOrNull { (track, f) -> fb[track]?.let { it.first == f.first && it.second < f.second } == true }?.key
    }

    /** Toutes les paires de cases dans le mauvais ordre que les vignettes prouvent, de la plus proche du début à la plus loin. */
    fun contradictions(
        story: Story,
        order: List<Int>,
    ): List<Contradiction> {
        val list = ArrayList<Contradiction>()
        for (late in order.indices) {
            for (early in late - 1 downTo 0) {
                val a = story.panels[order[early]]
                val b = story.panels[order[late]]
                val track = after(a, b) ?: continue
                val (kind, high) = facts(a).getValue(track)
                list += Contradiction(early, late, track, kind, high, facts(b).getValue(track).second)
            }
        }
        return list
    }

    /** La première chose qui cloche en lisant les cases dans l'ordre : là où le griot s'arrête. */
    fun firstContradiction(
        story: Story,
        order: List<Int>,
    ): Contradiction? = contradictions(story, order).firstOrNull()

    /**
     * Un conte est jouable s'il a 3 à 8 vignettes, des objets de même nature d'une vignette à l'autre,
     * des états valides et, pour un conte écrit, chaque phrase à sa vignette.
     */
    fun validate(story: Story): String? {
        val first = story.panels.firstOrNull() ?: return "Conte vide"
        val kinds = first.things.map { it.kind }
        return when {
            story.size !in MIN_PANELS..Level.MAX_PANELS -> "Nombre de vignettes hors limites"
            story.panels.any { p -> p.things.map { it.kind } != kinds } -> "Objets différents d'une vignette à l'autre"
            story.panels.any { it.sky !in 0 until ThingKind.SOLEIL.states } -> "Ciel invalide"
            story.panels.any { p -> p.things.any { it.state !in 0 until it.kind.states } } -> "État d'objet invalide"
            story.panels.any { p -> p.actors.any { it.x !in 0f..1f } || p.things.any { it.x !in 0f..1f } } -> "Position hors de la vignette"
            story.panels.withIndex().any { (i, p) -> (p.caption as? Caption.Written)?.let { it.beat != i } == true } ->
                "Vignette sans sa phrase"
            else -> null
        }
    }

    const val MIN_PANELS = 3
}
