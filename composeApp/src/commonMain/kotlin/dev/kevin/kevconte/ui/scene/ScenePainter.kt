package dev.kevin.kevconte.ui.scene

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Panel
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.SceneColors
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Une vignette dessinée en code, d'après ses données : le ciel (le soleil y change de couleur ET de place),
 * le décor du conte, les objets dans leur état, puis les personnages. Tout est proportionnel à [w] x [h]
 * à partir du coin (0, 0) : l'appelant place et découpe la carte.
 */
fun DrawScope.drawPanel(
    panel: Panel,
    backdrop: Backdrop,
    w: Float,
    h: Float,
) {
    val k = Sketch(this, w, h)
    k.sky(panel.sky)
    k.backdrop(backdrop, panel.sky)
    // Les grands objets (l'arbre) passent derrière les petits.
    panel.things.sortedByDescending { it.kind == ThingKind.MANGUIER }.forEach { k.thing(it) }
    panel.actors.sortedBy { it.x }.forEach { k.actor(it) }
    if (panel.sky == NIGHT) {
        drawRect(NIGHT_VEIL, Offset.Zero, Size(w, h))
        k.moonAndStars()
    }
}

/** Outils de dessin d'une vignette : coordonnées en fractions de la largeur ([w]) et de la hauteur ([h]). */
internal class Sketch(
    val scope: DrawScope,
    val w: Float,
    val h: Float,
) {
    /** Ligne des pieds. */
    val ground: Float = h * GROUND

    /** Ligne d'horizon. */
    val horizon: Float = h * HORIZON

    /** Épaisseur des contours. */
    val line: Float = (h * LINE).coerceAtLeast(1f)

    fun x(f: Float) = w * f

    fun y(f: Float) = h * f

    fun oval(
        color: Color,
        cx: Float,
        cy: Float,
        rx: Float,
        ry: Float,
    ) = scope.drawOval(color, Offset(cx - rx, cy - ry), Size(rx * 2, ry * 2))

    fun ovalLine(
        color: Color,
        cx: Float,
        cy: Float,
        rx: Float,
        ry: Float,
        width: Float = line,
    ) = scope.drawOval(color, Offset(cx - rx, cy - ry), Size(rx * 2, ry * 2), style = Stroke(width))

    fun seg(
        color: Color,
        ax: Float,
        ay: Float,
        bx: Float,
        by: Float,
        width: Float = line,
    ) = scope.drawLine(color, Offset(ax, ay), Offset(bx, by), width, StrokeCap.Round)

    fun rect(
        color: Color,
        left: Float,
        top: Float,
        width: Float,
        height: Float,
    ) = scope.drawRect(color, Offset(left, top), Size(width, height))

    fun shape(
        color: Color,
        vararg points: Float,
        outline: Boolean = false,
    ) {
        val p = Path()
        p.moveTo(points[0], points[1])
        var i = 2
        while (i + 1 < points.size) {
            p.lineTo(points[i], points[i + 1])
            i += 2
        }
        p.close()
        scope.drawPath(p, color)
        if (outline) scope.drawPath(p, ConteColors.Ink, style = Stroke(line))
    }

    fun sky(state: Int) {
        rect(ConteColors.Sky[state.coerceIn(0, NIGHT)], 0f, 0f, w, h)
        when (state) {
            0 -> sun(x(0.16f), horizon - y(0.02f), y(0.12f), SceneColors.Sun)
            1 -> sun(x(0.5f), y(0.15f), y(0.09f), SceneColors.Sun)
            2 -> sun(x(0.84f), horizon - y(0.02f), y(0.12f), SceneColors.MangoBlush)
            else -> Unit
        }
    }

    /** Le soleil et ses rayons : en bas à gauche le matin, en haut à midi, en bas à droite le soir. */
    private fun sun(
        cx: Float,
        cy: Float,
        r: Float,
        color: Color,
    ) {
        for (i in 0 until RAYS) {
            val a = i * 2 * PI.toFloat() / RAYS
            seg(
                SceneColors.SunRim,
                cx + cos(a) * r * 1.3f,
                cy + sin(a) * r * 1.3f,
                cx + cos(a) * r * 1.7f,
                cy + sin(a) * r * 1.7f,
                line * 1.4f,
            )
        }
        oval(color, cx, cy, r, r)
        ovalLine(SceneColors.SunRim, cx, cy, r, r, line * 1.2f)
    }

    fun moonAndStars() {
        val cx = x(0.8f)
        val cy = y(0.17f)
        val r = y(0.08f)
        oval(SceneColors.Moon, cx, cy, r, r)
        oval(ConteColors.Sky[NIGHT], cx + r * 0.45f, cy - r * 0.2f, r * 0.85f, r * 0.85f)
        for ((sx, sy) in STARS) oval(SceneColors.Star, x(sx), y(sy), line * 1.1f, line * 1.1f)
    }

    fun backdrop(
        backdrop: Backdrop,
        sky: Int,
    ) {
        val grass = backdrop == Backdrop.CHAMP || backdrop == Backdrop.BROUSSE || backdrop == Backdrop.RIVIERE
        rect(if (grass) SceneColors.Grass else SceneColors.Ground, 0f, horizon, w, h - horizon)
        when (backdrop) {
            Backdrop.COUR -> courtyard()
            Backdrop.MARCHE -> market()
            Backdrop.CHAMP -> field()
            Backdrop.RIVIERE -> river()
            Backdrop.BROUSSE -> bush(sky)
            Backdrop.ECOLE -> school()
        }
    }

    private fun courtyard() {
        val top = horizon - y(0.2f)
        rect(SceneColors.Wall, 0f, top, w, horizon - top)
        rect(SceneColors.WallDeep, 0f, top - y(0.02f), w, y(0.03f))
        // Porte en arc et petite fenêtre.
        rect(SceneColors.Bark, x(0.66f), top + y(0.05f), x(0.1f), horizon - top - y(0.05f))
        oval(SceneColors.Bark, x(0.71f), top + y(0.05f), x(0.05f), y(0.04f))
        rect(SceneColors.WallDeep, x(0.2f), top + y(0.05f), x(0.08f), y(0.07f))
        seg(SceneColors.Bark, x(0.24f), top + y(0.05f), x(0.24f), top + y(0.12f))
        seg(SceneColors.GroundDeep, 0f, horizon, w, horizon, line)
    }

    private fun market() {
        for ((cx, cloth) in listOf(0.18f to SceneColors.Wax1, 0.82f to SceneColors.Wax2)) {
            val left = x(cx - 0.13f)
            val right = x(cx + 0.13f)
            val roof = horizon - y(0.2f)
            seg(SceneColors.Wood, left + x(0.02f), roof, left + x(0.02f), horizon, line * 1.5f)
            seg(SceneColors.Wood, right - x(0.02f), roof, right - x(0.02f), horizon, line * 1.5f)
            rect(SceneColors.Wood, left, horizon - y(0.07f), right - left, y(0.05f))
            for (i in 0 until STRIPES) {
                val sw = (right - left) / STRIPES
                rect(if (i % 2 == 0) cloth else SceneColors.Paper, left + i * sw, roof - y(0.06f), sw, y(0.06f))
            }
            for (i in 0..2) oval(SceneColors.Mango, left + x(0.05f + i * 0.08f), horizon - y(0.08f), x(0.025f), y(0.025f))
        }
    }

    private fun field() {
        oval(SceneColors.GrassDeep, x(0.25f), horizon + y(0.01f), x(0.35f), y(0.07f))
        oval(SceneColors.GrassDeep, x(0.8f), horizon + y(0.01f), x(0.3f), y(0.05f))
        rect(SceneColors.Grass, 0f, horizon, w, h - horizon)
        for (i in 0 until FURROWS) {
            val fy = horizon + y(0.05f) + i * y(0.07f)
            seg(SceneColors.GrassDeep, 0f, fy, w, fy, line * 0.8f)
        }
    }

    private fun river() {
        rect(SceneColors.Water, 0f, horizon, w, y(0.1f))
        for (i in 0..3) seg(SceneColors.WaterDeep, x(0.08f + i * 0.25f), horizon + y(0.05f), x(0.16f + i * 0.25f), horizon + y(0.05f))
        for (rx in listOf(0.04f, 0.07f, 0.93f, 0.96f)) {
            seg(SceneColors.GrassDeep, x(rx), horizon + y(0.1f), x(rx + 0.01f), horizon - y(0.06f), line * 1.2f)
        }
    }

    private fun bush(sky: Int) {
        // Le baobab, au loin.
        val trunk = if (sky == NIGHT) SceneColors.Ash else SceneColors.Bark
        shape(trunk, x(0.84f), horizon, x(0.94f), horizon, x(0.92f), horizon - y(0.2f), x(0.86f), horizon - y(0.2f))
        for ((bx, by) in listOf(0.82f to 0.4f, 0.89f to 0.36f, 0.96f to 0.4f)) oval(SceneColors.Leaf, x(bx), y(by), x(0.06f), y(0.06f))
        seg(SceneColors.Bark, x(0.12f), horizon, x(0.12f), horizon - y(0.12f), line * 1.5f)
        oval(SceneColors.Leaf, x(0.12f), horizon - y(0.13f), x(0.09f), y(0.03f))
        for (i in 0 until TUFTS) {
            val tx = x(0.05f + i * 0.13f)
            seg(SceneColors.GrassDeep, tx, horizon + y(0.08f), tx - x(0.01f), horizon + y(0.03f))
            seg(SceneColors.GrassDeep, tx, horizon + y(0.08f), tx + x(0.01f), horizon + y(0.03f))
        }
    }

    private fun school() {
        val top = horizon - y(0.22f)
        rect(SceneColors.Wall, x(0.48f), top, x(0.5f), horizon - top)
        shape(SceneColors.Roof, x(0.45f), top, x(1.01f), top, x(0.96f), top - y(0.06f), x(0.5f), top - y(0.06f))
        for (i in 0..2) rect(SceneColors.WaterDeep, x(0.53f + i * 0.15f), top + y(0.05f), x(0.08f), y(0.07f))
        seg(SceneColors.Ash, x(0.2f), horizon, x(0.2f), top - y(0.06f), line * 1.2f)
        shape(SceneColors.Wax3, x(0.2f), top - y(0.06f), x(0.3f), top - y(0.03f), x(0.2f), top)
    }

    private companion object {
        const val RAYS = 8
        const val STRIPES = 5
        const val FURROWS = 4
        const val TUFTS = 7
        val STARS = listOf(0.12f to 0.12f, 0.3f to 0.22f, 0.5f to 0.08f, 0.62f to 0.3f, 0.92f to 0.36f, 0.22f to 0.38f)
    }
}

private const val NIGHT = 3
private const val GROUND = 0.9f
private const val HORIZON = 0.6f
private const val LINE = 0.012f
private val NIGHT_VEIL = Color(0x47101848)
