package dev.kevin.kevconte.domain.generator

import dev.kevin.kit.random.Mulberry32

/** Mélange reproductible des vignettes : les cases clouées gardent la leur, le reste est vraiment en désordre. */
object Shuffle {
    private const val TRIES = 200

    /**
     * Ordre de départ de [size] vignettes avec [pinned] clouées. [derange] : aucune vignette libre à sa place
     * (niveaux corsés). Jamais l'ordre juste dès le départ.
     */
    fun deal(
        size: Int,
        pinned: Set<Int>,
        seed: Long,
        derange: Boolean = false,
    ): List<Int> {
        val free = (0 until size).filterNot { it in pinned }
        require(free.size >= 2) { "Il faut au moins deux vignettes libres" }
        val rng = Mulberry32(seed)
        var best: List<Int>? = null
        repeat(TRIES) {
            val order = MutableList(size) { it }
            val picks = free.toMutableList()
            for (i in picks.lastIndex downTo 1) {
                val j = rng.nextInt(i + 1)
                val t = picks[i]
                picks[i] = picks[j]
                picks[j] = t
            }
            free.forEachIndexed { k, slot -> order[slot] = picks[k] }
            val misplaced = free.count { order[it] != it }
            if (misplaced == 0) return@repeat
            if (!derange || misplaced == free.size) return order
            if (best == null) best = order
        }
        return best ?: rotation(size, free)
    }

    /** Repli toujours valide : les vignettes libres tournent d'un cran. */
    private fun rotation(
        size: Int,
        free: List<Int>,
    ): List<Int> {
        val order = MutableList(size) { it }
        free.forEachIndexed { k, slot -> order[slot] = free[(k + 1) % free.size] }
        return order
    }
}
