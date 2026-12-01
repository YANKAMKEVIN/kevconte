package dev.kevin.kevconte.domain.solver

import dev.kevin.kevconte.domain.model.Story
import dev.kevin.kevconte.domain.rules.Rules

/**
 * Vérificateur : compte les ordres des vignettes que rien ne contredit. Un conte est bon quand il n'y en a
 * qu'un, le sien : alors toute autre disposition contient une contradiction que l'indice peut expliquer.
 */
object Solver {
    /** Ordres compatibles avec les faits montrés (on s'arrête après [limit]). */
    fun consistentOrders(
        story: Story,
        limit: Int = Int.MAX_VALUE,
    ): List<List<Int>> {
        val n = story.size
        // before[a][b] : la vignette a doit venir avant b.
        val before = Array(n) { a -> BooleanArray(n) { b -> a != b && Rules.after(story.panels[b], story.panels[a]) != null } }
        val found = ArrayList<List<Int>>()
        val path = ArrayList<Int>()
        val used = BooleanArray(n)

        fun extend() {
            if (found.size >= limit) return
            if (path.size == n) {
                found += path.toList()
                return
            }
            for (p in 0 until n) {
                // p peut se placer si aucune vignette restante ne doit venir avant elle.
                if (used[p] || (0 until n).any { q -> !used[q] && q != p && before[q][p] }) continue
                used[p] = true
                path += p
                extend()
                path.removeAt(path.lastIndex)
                used[p] = false
            }
        }
        extend()
        return found
    }

    /** Vrai si le conte n'admet qu'un ordre, le sien. */
    fun isUnique(story: Story): Boolean = consistentOrders(story, 2) == listOf(story.panels.indices.toList())

    /** Nombre de paires de vignettes que les faits ordonnent directement : moins il y en a, plus il faut raisonner. */
    fun directPairs(story: Story): Int {
        var count = 0
        for (a in story.panels.indices) {
            for (b in a + 1 until story.size) if (Rules.after(story.panels[b], story.panels[a]) != null) count++
        }
        return count
    }

    /** Part des paires ordonnées directement (1 : tout se voit d'un coup d'œil). */
    fun directness(story: Story): Double {
        val pairs = story.size * (story.size - 1) / 2
        return directPairs(story).toDouble() / pairs
    }
}
