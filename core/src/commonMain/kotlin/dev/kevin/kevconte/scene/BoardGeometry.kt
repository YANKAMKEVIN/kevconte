package dev.kevin.kevconte.scene

import kotlin.math.ceil
import kotlin.math.hypot
import kotlin.math.min

data class Pt(
    val x: Float,
    val y: Float,
)

/** Un rectangle d'écran (coin haut-gauche, taille). */
data class Frame(
    val left: Float,
    val top: Float,
    val width: Float,
    val height: Float,
) {
    val right: Float get() = left + width
    val bottom: Float get() = top + height
    val center: Pt get() = Pt(left + width / 2, top + height / 2)

    fun contains(p: Pt): Boolean = p.x in left..right && p.y in top..bottom
}

/**
 * Géométrie du plateau pour une surface de [width] x [height] pixels et [count] vignettes : une colonne
 * jusqu'à trois images, deux au-delà, lues de gauche à droite puis de haut en bas. Les vignettes gardent
 * le format 4:3 et la plus grande taille possible ; une dernière image seule sur sa ligne est centrée.
 */
class BoardGeometry(
    val width: Float,
    val height: Float,
    val count: Int,
) {
    val cols: Int = if (count <= ONE_COLUMN) 1 else 2
    val rows: Int = ceil(count / cols.toFloat()).toInt()
    val gap: Float = width * GAP

    val cardWidth: Float =
        min(
            (width - (cols + 1) * gap) / cols,
            (height - (rows + 1) * gap) / rows * ASPECT,
        ).coerceAtLeast(1f)
    val cardHeight: Float = cardWidth / ASPECT

    private val gridWidth = cols * cardWidth + (cols - 1) * gap
    private val gridHeight = rows * cardHeight + (rows - 1) * gap
    private val left = (width - gridWidth) / 2
    private val top = (height - gridHeight) / 2

    /** Rectangle de la case [slot]. */
    fun slot(slot: Int): Frame {
        val row = slot / cols
        val col = slot % cols
        val alone = cols > 1 && row == rows - 1 && count % cols == 1
        val x = if (alone) (width - cardWidth) / 2 else left + col * (cardWidth + gap)
        return Frame(x, top + row * (cardHeight + gap), cardWidth, cardHeight)
    }

    /** Centre d'une case « fractionnaire » : entre [from] et [to] à l'avancement [t] (pendant un échange). */
    fun between(
        from: Int,
        to: Int,
        t: Float,
    ): Pt {
        val a = slot(from).center
        val b = slot(to).center
        return Pt(a.x + (b.x - a.x) * t, a.y + (b.y - a.y) * t)
    }

    /** Case sous le point [p] (la marge entre deux cases compte pour la plus proche), ou `null` hors de la grille. */
    fun slotAt(p: Pt): Int? {
        var best: Int? = null
        var bestDistance = Float.MAX_VALUE
        for (i in 0 until count) {
            val box = slot(i)
            val grown = Frame(box.left - gap / 2, box.top - gap / 2, box.width + gap, box.height + gap)
            if (!grown.contains(p)) continue
            val d = hypot(p.x - box.center.x, p.y - box.center.y)
            if (d < bestDistance) {
                best = i
                bestDistance = d
            }
        }
        return best
    }

    /** Case où tomberait une image lâchée avec son centre en [p] : la plus proche, à moins d'une largeur de carte. */
    fun dropTarget(p: Pt): Int? {
        val nearest = (0 until count).minByOrNull { hypot(p.x - slot(it).center.x, p.y - slot(it).center.y) } ?: return null
        val c = slot(nearest).center
        return nearest.takeIf { hypot(p.x - c.x, p.y - c.y) <= cardWidth * DROP_REACH }
    }

    companion object {
        /** Largeur sur hauteur d'une vignette. */
        const val ASPECT = 4f / 3f
        private const val ONE_COLUMN = 3
        private const val GAP = 0.04f
        private const val DROP_REACH = 0.75f
    }
}
