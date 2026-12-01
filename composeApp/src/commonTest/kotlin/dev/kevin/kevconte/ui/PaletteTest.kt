package dev.kevin.kevconte.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import dev.kevin.kevconte.scene.ColorMath
import dev.kevin.kevconte.scene.ColorMath.Vision
import dev.kevin.kevconte.scene.Palette
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.SceneColors
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Les couleurs de l'écran sont celles que core vérifie (contraste, daltonismes) ; ici on vérifie
 * qu'elles n'ont pas dérivé, et que les dessins ne volent pas la couleur d'action.
 */
class PaletteTest {
    private fun argb(c: Color): Long = c.toArgb().toLong() and 0xFFFFFFFFL

    @Test
    fun `les couleurs de l'ecran sont celles de la palette verifiee`() {
        assertEquals(Palette.INK, argb(ConteColors.Ink))
        assertEquals(Palette.PAPER, argb(ConteColors.Paper))
        assertEquals(Palette.CREAM, argb(ConteColors.Cream))
        assertEquals(Palette.ACTION, argb(ConteColors.Action))
        assertEquals(Palette.ACTION_DEEP, argb(ConteColors.ActionDeep))
        assertEquals(Palette.GOLD, argb(ConteColors.Gold))
        assertEquals(Palette.CLASH, argb(ConteColors.Clash))
        assertEquals(Palette.SKY, ConteColors.Sky.map(::argb))
    }

    @Test
    fun `le bouton d'action se lit et se detache du fond`() {
        assertTrue(ColorMath.contrast(argb(ConteColors.White), argb(ConteColors.ActionDeep)) >= TEXT_CONTRAST)
        assertTrue(ColorMath.contrast(argb(ConteColors.Action), argb(ConteColors.Cream)) >= TEXT_CONTRAST)
    }

    @Test
    fun `aucun dessin ne se confond avec la couleur d'action`() {
        val drawings =
            listOf(
                SceneColors.Wax1,
                SceneColors.Wax2,
                SceneColors.Wax3,
                SceneColors.Wax4,
                SceneColors.Wax5,
                SceneColors.Gift,
                SceneColors.Cloth,
                SceneColors.Water,
            )
        for (c in drawings) {
            for (vision in Vision.entries) {
                val d = ColorMath.deltaE(argb(c), argb(ConteColors.Action), vision)
                assertTrue(d >= DISTINCT, "${argb(c).toString(16)} $vision : $d")
            }
        }
    }

    private companion object {
        const val TEXT_CONTRAST = 4.5
        const val DISTINCT = 10.0
    }
}
