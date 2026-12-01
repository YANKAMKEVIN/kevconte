package dev.kevin.kevconte.scene

import dev.kevin.kevconte.domain.model.GameState
import dev.kevin.kevconte.level
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class BoardGeometryTest {
    @Test
    fun `une colonne jusqu'a trois images puis deux`() {
        assertEquals(1, BoardGeometry(360f, 600f, 3).cols)
        assertEquals(2, BoardGeometry(360f, 600f, 4).cols)
        assertEquals(4, BoardGeometry(360f, 600f, 7).rows)
    }

    @Test
    fun `les cases gardent le format et ne se chevauchent pas`() {
        for (count in 3..7) {
            val g = BoardGeometry(360f, 560f, count)
            assertEquals(BoardGeometry.ASPECT, g.cardWidth / g.cardHeight, 0.001f)
            val boxes = (0 until count).map(g::slot)
            for (b in boxes) assertTrue(b.left >= 0 && b.top >= 0 && b.right <= 360.01f && b.bottom <= 560.01f, "$count $b")
            for (i in boxes.indices) {
                for (j in i + 1 until boxes.size) {
                    val a = boxes[i]
                    val b = boxes[j]
                    assertTrue(a.right <= b.left || b.right <= a.left || a.bottom <= b.top || b.bottom <= a.top, "$count $i $j")
                }
            }
            // Cibles de jeu largement au-dessus de 44 dp.
            assertTrue(g.cardHeight > 44f, "$count")
        }
    }

    @Test
    fun `une derniere image seule est centree`() {
        val g = BoardGeometry(360f, 600f, 5)
        assertEquals(180f, g.slot(4).center.x, 0.01f)
        assertTrue(g.slot(0).center.x < 180f && g.slot(1).center.x > 180f)
        assertEquals(g.slot(0).top, g.slot(1).top)
    }

    @Test
    fun `on retrouve la case sous le doigt`() {
        val g = BoardGeometry(360f, 600f, 6)
        for (i in 0 until 6) {
            assertEquals(i, g.slotAt(g.slot(i).center))
            assertEquals(i, g.dropTarget(g.slot(i).center))
        }
        assertNull(g.slotAt(Pt(-50f, -50f)))
        assertNull(g.dropTarget(Pt(-500f, -500f)))
        val gapPoint = Pt(g.slot(0).right + g.gap / 4, g.slot(0).center.y)
        assertEquals(0, g.slotAt(gapPoint))
    }

    @Test
    fun `une image en route passe entre ses deux cases`() {
        val g = BoardGeometry(360f, 600f, 4)
        assertEquals(g.slot(0).center, g.between(0, 3, 0f))
        assertEquals(g.slot(3).center, g.between(0, 3, 1f))
        val mid = g.between(0, 3, 0.5f)
        assertEquals((g.slot(0).center.x + g.slot(3).center.x) / 2, mid.x, 0.01f)
        assertTrue(Frame(0f, 0f, 10f, 10f).contains(Pt(5f, 10f)))
        assertFalse(Frame(0f, 0f, 10f, 10f).contains(Pt(11f, 5f)))
    }

    @Test
    fun `une surface minuscule garde des cases d'au moins un pixel`() {
        assertEquals(1f, BoardGeometry(2f, 2f, 7).cardWidth)
    }
}

class BoardSceneTest {
    private val timing = Timing()
    private val state = GameState(level(start = listOf(0, 3, 2, 1)), listOf(0, 3, 2, 1))

    @Test
    fun `la donne fait apparaitre les images une a une`() {
        val scene = BoardScene(4, timing)
        val cues = scene.deal(state, 1_000)
        assertEquals(listOf(Cue(1_000, CueKind.DEAL)), cues)
        // L'image de la case 3 (vignette 1) arrive en dernier.
        assertEquals(0f, scene.pose(1, 1_000).scale)
        assertEquals(BoardScene.popScale(0f), scene.pose(0, 1_000).scale)
        assertEquals(1_000 + 3 * timing.dealGapMs + timing.dealMs, scene.settleAt)
        assertTrue(scene.animating(1_100))
        assertFalse(scene.animating(scene.settleAt))
        assertEquals(1f, scene.pose(1, scene.settleAt).scale)
        assertEquals(3, scene.pose(1, scene.settleAt).to)
    }

    @Test
    fun `un echange fait glisser les deux images`() {
        val scene = BoardScene(4, timing)
        scene.reset(state)
        val after = state.copy(order = listOf(0, 1, 2, 3))
        assertEquals(listOf(Cue(500, CueKind.SWAP)), scene.swap(after, 1, 3, 500))
        val half = scene.pose(1, 500 + timing.swapMs / 2)
        assertEquals(3, half.from)
        assertEquals(1, half.to)
        assertEquals(0.5f, half.progress, 0.01f)
        assertEquals(1f, scene.pose(1, 500 + timing.swapMs).progress)
        assertEquals(1f, scene.pose(0, 500).progress)
        assertEquals(500 + timing.swapMs, scene.settleAt)
    }

    @Test
    fun `une image clouee tremble un instant`() {
        val scene = BoardScene(4, timing)
        scene.reset(state)
        assertEquals(-1f, scene.pose(0, 0).shake)
        scene.shake(0, 200)
        assertEquals(0.5f, scene.pose(0, 200 + timing.bumpMs / 2).shake, 0.01f)
        assertEquals(-1f, scene.pose(0, 200 + timing.bumpMs).shake)
        assertEquals(200 + timing.bumpMs, scene.settleAt)
    }

    @Test
    fun `le griot raconte case apres case jusqu'a la chute`() {
        val scene = BoardScene(4, timing)
        scene.reset(state)
        val cues = scene.tell(3, true, 0)
        assertEquals((0..3).map { Cue(it * timing.tellStepMs, CueKind.TELL, it) } + Cue(4 * timing.tellStepMs, CueKind.CHUTE), cues)
        assertNull(scene.telling(-1))
        assertEquals(Telling(0, 0f, chute = false, stopped = false), scene.telling(0))
        val second = scene.telling(timing.tellStepMs + timing.tellStepMs / 2)
        assertEquals(1, second?.slot)
        assertEquals(0.5f, second?.progress ?: 0f, 0.01f)
        assertEquals(Telling(3, 1f, chute = true, stopped = false), scene.telling(4 * timing.tellStepMs))
        assertEquals(4 * timing.tellStepMs + timing.chuteMs, scene.settleAt)
    }

    @Test
    fun `le griot s'arrete sur l'image qui cloche`() {
        val scene = BoardScene(4, timing)
        scene.reset(state)
        val cues = scene.tell(2, false, 0)
        assertEquals(CueKind.STOP, cues.last().kind)
        assertEquals(4, cues.size)
        assertEquals(Telling(2, 1f, chute = false, stopped = true), scene.telling(10_000))
        scene.stopTelling()
        assertNull(scene.telling(10_000))
        assertEquals(3 * timing.tellStepMs + timing.flashMs, scene.settleAt)
    }

    @Test
    fun `sans animation tout est fini tout de suite`() {
        val scene = BoardScene(4, Timing.INSTANT)
        scene.deal(state, 0)
        assertFalse(scene.animating(0))
        assertEquals(1f, scene.pose(2, 0).scale)
        scene.tell(3, true, 0)
        assertEquals(Telling(3, 1f, chute = true, stopped = false), scene.telling(0))
        assertEquals(1f, scene.pose(2, 0).progress)
    }

    @Test
    fun `les courbes d'animation partent et arrivent au bon endroit`() {
        assertEquals(0.6f, BoardScene.popScale(0f), 0.001f)
        assertEquals(1.12f, BoardScene.popScale(0.7f), 0.001f)
        assertEquals(1f, BoardScene.popScale(1f), 0.001f)
        assertEquals(0f, BoardScene.easeInOut(0f))
        assertEquals(0.5f, BoardScene.easeInOut(0.5f), 0.001f)
        assertEquals(1f, BoardScene.easeInOut(1f))
    }
}
