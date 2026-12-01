package dev.kevin.kevconte.scene

import dev.kevin.kevconte.scene.ColorMath.Vision
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PaletteTest {
    @Test
    fun `les textes se lisent sur leurs fonds`() {
        for ((text, back) in Palette.TEXT_PAIRS) {
            val ratio = ColorMath.contrast(text, back)
            assertTrue(ratio >= 4.5, "${text.toString(16)} sur ${back.toString(16)} : $ratio")
        }
    }

    @Test
    fun `les quatre ciels restent distincts pour tous les yeux`() {
        assertDistinct(Palette.SKY)
    }

    @Test
    fun `les marques du plateau restent distinctes pour tous les yeux`() {
        assertDistinct(Palette.MARKS)
        for (mark in Palette.MARKS) assertTrue(ColorMath.contrast(mark, Palette.PAPER) >= 1.6, mark.toString(16))
    }

    @Test
    fun `le bouton d'action se detache du papier`() {
        assertTrue(ColorMath.contrast(Palette.ACTION, Palette.CREAM) >= 4.5)
        assertTrue(ColorMath.contrast(Palette.WHITE, Palette.ACTION) >= 4.5)
    }

    @Test
    fun `les mesures de couleur tombent juste`() {
        assertEquals(21.0, ColorMath.contrast(0xFF000000, 0xFFFFFFFF), 0.01)
        assertEquals(0.0, ColorMath.deltaE(Palette.INK, Palette.INK, Vision.PROTAN), 0.0001)
        assertEquals(100.0, ColorMath.lab(ColorMath.linear(0xFFFFFFFF))[0], 0.1)
        assertEquals(0.0, ColorMath.lab(ColorMath.linear(0xFF000000))[0], 0.1)
    }

    private fun assertDistinct(colors: List<Long>) {
        for (vision in Vision.entries) {
            for (i in colors.indices) {
                for (j in i + 1 until colors.size) {
                    val d = ColorMath.deltaE(colors[i], colors[j], vision)
                    assertTrue(d >= 10, "$vision ${colors[i].toString(16)} ${colors[j].toString(16)} : $d")
                }
            }
        }
    }
}
