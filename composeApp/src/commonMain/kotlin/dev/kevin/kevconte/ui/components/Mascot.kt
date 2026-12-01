package dev.kevin.kevconte.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.semantics.clearAndSetSemantics
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.SceneColors

/** Humeurs de Djéli, le lièvre griot. */
enum class Mood { HAPPY, CHEER, SAD }

/**
 * Djéli, le lièvre griot : grandes oreilles qui disent son humeur (dressées de joie, tombantes de
 * tristesse), calotte brodée et boubou de conteur. Dessiné en code, net à toutes les tailles.
 */
@Composable
fun Mascot(
    mood: Mood,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier.clearAndSetSemantics {}) { drawMascot(mood) }
}

@Suppress("LongMethod", "CyclomaticComplexMethod")
fun DrawScope.drawMascot(mood: Mood) {
    val u = size.minDimension / UNITS
    val left = (size.width - UNITS * u) / 2
    val top = (size.height - UNITS * u) / 2

    fun at(
        x: Float,
        y: Float,
    ) = Offset(left + x * u, top + y * u)

    fun oval(
        color: Color,
        x: Float,
        y: Float,
        rx: Float,
        ry: Float,
    ) = drawOval(color, at(x - rx, y - ry), Size(rx * 2 * u, ry * 2 * u))

    // Ombre et boubou.
    oval(ConteColors.Shadow, 50f, 95f, 34f, 4f)
    val robe = Path()
    robe.moveTo(left + 22 * u, top + 96 * u)
    robe.quadraticTo(left + 24 * u, top + 70 * u, left + 50 * u, top + 66 * u)
    robe.quadraticTo(left + 76 * u, top + 70 * u, left + 78 * u, top + 96 * u)
    robe.close()
    drawPath(robe, SceneColors.Wax2)
    drawPath(robe, ConteColors.Ink, style = Stroke(2f * u))
    // Col brodé d'or.
    for (i in 0..4) oval(ConteColors.Gold, 38f + i * 6f, 72f + if (i % 2 == 0) 0f else 1.5f, 2.2f, 2.2f)
    // Oreilles : dressées, levées de joie ou tombantes.
    val tilt =
        when (mood) {
            Mood.HAPPY -> 12f
            Mood.CHEER -> 4f
            Mood.SAD -> 58f
        }
    for (side in listOf(-1f, 1f)) {
        val pivot = at(50f + side * 9f, 30f)
        rotate(side * tilt, pivot) {
            oval(MascotColors.Fur, 50f + side * 9f, 12f, 7.5f, 20f)
            oval(MascotColors.Inner, 50f + side * 9f, 13f, 3.8f, 15f)
            drawOval(ConteColors.Ink, at(50f + side * 9f - 7.5f, -8f), Size(15f * u, 40f * u), style = Stroke(1.8f * u))
        }
    }
    // Tête.
    oval(MascotColors.Fur, 50f, 46f, 22f, 20f)
    drawOval(ConteColors.Ink, at(28f, 26f), Size(44f * u, 40f * u), style = Stroke(2f * u))
    // Calotte de griot.
    val cap = Path()
    cap.moveTo(left + 36 * u, top + 31 * u)
    cap.quadraticTo(left + 50 * u, top + 18 * u, left + 64 * u, top + 31 * u)
    cap.close()
    drawPath(cap, SceneColors.Wax1)
    drawLine(ConteColors.Gold, at(38f, 29f), at(62f, 29f), 1.6f * u, StrokeCap.Round)
    // Museau clair et joues.
    oval(MascotColors.Muzzle, 50f, 55f, 11f, 8f)
    oval(MascotColors.Cheek, 33f, 52f, 4f, 2.6f)
    oval(MascotColors.Cheek, 67f, 52f, 4f, 2.6f)
    // Yeux.
    val gaze =
        when (mood) {
            Mood.HAPPY -> Offset.Zero
            Mood.CHEER -> Offset(0f, -0.8f * u)
            Mood.SAD -> Offset(0f, 1.4f * u)
        }
    for (x in listOf(41f, 59f)) {
        if (mood == Mood.CHEER) {
            val arc = Path()
            arc.moveTo(left + (x - 4) * u, top + 45 * u)
            arc.quadraticTo(left + x * u, top + 39 * u, left + (x + 4) * u, top + 45 * u)
            drawPath(arc, ConteColors.Ink, style = Stroke(2.4f * u, cap = StrokeCap.Round))
        } else {
            oval(ConteColors.White, x, 44f, 4.6f, 5.2f)
            drawCircle(ConteColors.Ink, 2.8f * u, at(x, 44.5f) + gaze)
            drawCircle(ConteColors.White, 1f * u, at(x - 1f, 43.2f) + gaze)
        }
    }
    if (mood == Mood.SAD) {
        drawLine(ConteColors.Ink, at(36f, 37.5f), at(44f, 39.5f), 1.8f * u, StrokeCap.Round)
        drawLine(ConteColors.Ink, at(64f, 37.5f), at(56f, 39.5f), 1.8f * u, StrokeCap.Round)
    }
    // Nez, moustaches et bouche.
    oval(MascotColors.Nose, 50f, 51.5f, 2.6f, 1.9f)
    for (side in listOf(-1f, 1f)) {
        drawLine(ConteColors.Ink, at(50f + side * 6f, 54f), at(50f + side * 18f, 52f), 0.9f * u, StrokeCap.Round)
        drawLine(ConteColors.Ink, at(50f + side * 6f, 56f), at(50f + side * 17f, 58f), 0.9f * u, StrokeCap.Round)
    }
    val mouth = Path()
    when (mood) {
        Mood.HAPPY -> {
            mouth.moveTo(left + 45 * u, top + 56 * u)
            mouth.quadraticTo(left + 50 * u, top + 61 * u, left + 55 * u, top + 56 * u)
            drawPath(mouth, ConteColors.Ink, style = Stroke(1.8f * u, cap = StrokeCap.Round))
        }
        Mood.CHEER -> {
            mouth.moveTo(left + 44 * u, top + 55.5f * u)
            mouth.quadraticTo(left + 50 * u, top + 66 * u, left + 56 * u, top + 55.5f * u)
            mouth.close()
            drawPath(mouth, ConteColors.Ink)
            oval(MascotColors.Inner, 50f, 59.5f, 3f, 1.8f)
            // Deux incisives de lièvre.
            drawRect(ConteColors.White, at(48.2f, 55.6f), Size(1.7f * u, 2.4f * u))
            drawRect(ConteColors.White, at(50.1f, 55.6f), Size(1.7f * u, 2.4f * u))
        }
        Mood.SAD -> {
            mouth.moveTo(left + 45.5f * u, top + 60 * u)
            mouth.quadraticTo(left + 50 * u, top + 56 * u, left + 54.5f * u, top + 60 * u)
            drawPath(mouth, ConteColors.Ink, style = Stroke(1.8f * u, cap = StrokeCap.Round))
        }
    }
}

private object MascotColors {
    val Fur = Color(0xFFC9925C)
    val Inner = Color(0xFFF2A9A0)
    val Muzzle = Color(0xFFF6E3C8)
    val Cheek = Color(0x55E2563A)
    val Nose = Color(0xFF5A2E1E)
}

private const val UNITS = 100f
