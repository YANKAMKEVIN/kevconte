package dev.kevin.kevconte.ui.game

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.drawText
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Panel
import dev.kevin.kevconte.scene.Frame
import dev.kevin.kevconte.ui.scene.drawPanel
import dev.kevin.kevconte.ui.theme.ConteColors

/** Comment une carte se distingue : la forme du cadre et un badge disent la même chose que la couleur. */
enum class CardMark { NONE, SELECTED, HINT, CLASH, TOLD }

/**
 * Une carte de conte de [w] x [h] à partir du coin (0, 0) : ombre, vignette découpée en arrondi,
 * puis le cadre de sa marque (plein indigo choisi, pointillés or de l'indice, plein rouge de ce qui cloche,
 * halo blanc de l'image que le griot raconte).
 */
fun DrawScope.drawCard(
    panel: Panel,
    backdrop: Backdrop,
    w: Float,
    h: Float,
    mark: CardMark,
    pinned: Boolean,
) {
    val r = w * RADIUS
    val corner = CornerRadius(r)
    drawRoundRect(ConteColors.Shadow, Offset(0f, h * SHADOW), Size(w, h), corner)
    val clip = Path().apply { addRoundRect(RoundRect(0f, 0f, w, h, corner)) }
    clipPath(clip) { drawPanel(panel, backdrop, w, h) }
    val edge = (w * EDGE).coerceAtLeast(1f)
    when (mark) {
        CardMark.NONE -> drawRoundRect(ConteColors.Paper, Offset.Zero, Size(w, h), corner, style = Stroke(edge))
        CardMark.SELECTED -> drawRoundRect(ConteColors.Action, Offset.Zero, Size(w, h), corner, style = Stroke(edge * 2.4f))
        CardMark.HINT -> {
            drawRoundRect(ConteColors.Paper, Offset.Zero, Size(w, h), corner, style = Stroke(edge * 2.4f))
            val dash = PathEffect.dashPathEffect(floatArrayOf(w * DASH, w * DASH * 0.6f))
            drawRoundRect(ConteColors.GoldDeep, Offset.Zero, Size(w, h), corner, style = Stroke(edge * 2.4f, pathEffect = dash))
        }
        CardMark.CLASH -> drawRoundRect(ConteColors.Clash, Offset.Zero, Size(w, h), corner, style = Stroke(edge * 2.6f))
        CardMark.TOLD -> {
            drawRoundRect(
                ConteColors.White.copy(alpha = 0.5f),
                Offset(-edge, -edge),
                Size(w + edge * 2, h + edge * 2),
                corner,
                style =
                    Stroke(edge * 3f),
            )
            drawRoundRect(ConteColors.White, Offset.Zero, Size(w, h), corner, style = Stroke(edge * 1.6f))
        }
    }
    if (pinned) drawNail(Offset(w / 2, h * NAIL_Y), w * NAIL)
}

/** Le clou d'une image clouée : une tête ronde et son reflet. */
private fun DrawScope.drawNail(
    c: Offset,
    r: Float,
) {
    drawCircle(ConteColors.Shadow, r * 1.2f, c + Offset(0f, r * 0.3f))
    drawCircle(Color(0xFF8C8C8C), r, c)
    drawCircle(ConteColors.Ink, r, c, style = Stroke(r * 0.25f))
    drawCircle(ConteColors.White.copy(alpha = 0.8f), r * 0.35f, c + Offset(-r * 0.3f, -r * 0.3f))
}

/**
 * Le numéro d'une case, en haut à gauche, et un badge en haut à droite : « ! » pour ce qui cloche,
 * « ? » pour l'indice. Les numéros servent aux phrases d'explication (« image 2 »).
 */
fun DrawScope.drawSlotBadges(
    frame: Frame,
    number: TextLayoutResult,
    mark: CardMark,
    sign: TextLayoutResult?,
) {
    val r = (frame.width * BADGE).coerceAtLeast(number.size.height * 0.65f)
    val c = Offset(frame.left + r * 0.9f, frame.top + r * 0.9f)
    drawCircle(ConteColors.Paper, r, c)
    drawCircle(ConteColors.Ink, r, c, style = Stroke(r * 0.12f))
    drawText(number, topLeft = Offset(c.x - number.size.width / 2f, c.y - number.size.height / 2f))
    if (sign == null) return
    val fill =
        when (mark) {
            CardMark.CLASH -> ConteColors.Clash
            CardMark.HINT -> ConteColors.Gold
            else -> return
        }
    val s = Offset(frame.right - r * 0.9f, frame.top + r * 0.9f)
    drawCircle(fill, r, s)
    drawCircle(ConteColors.Ink, r, s, style = Stroke(r * 0.12f))
    drawText(sign, topLeft = Offset(s.x - sign.size.width / 2f, s.y - sign.size.height / 2f))
}

private const val RADIUS = 0.06f
private const val SHADOW = 0.025f
private const val EDGE = 0.012f
private const val DASH = 0.05f
private const val NAIL = 0.035f
private const val NAIL_Y = 0.07f
private const val BADGE = 0.07f
