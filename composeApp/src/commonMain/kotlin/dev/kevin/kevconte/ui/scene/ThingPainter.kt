package dev.kevin.kevconte.ui.scene

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import dev.kevin.kevconte.domain.model.Thing
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.SceneColors
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Les objets, chacun dans son état : c'est ce que le joueur compare d'une image à l'autre.
 * Chaque état se voit à la forme (fêlure, morceaux, mangues comptées), jamais à la seule couleur.
 */
@Suppress("CyclomaticComplexMethod")
internal fun Sketch.thing(t: Thing) {
    val cx = x(t.x)
    val base = ground - y(t.lift)
    val u = h * UNIT
    when (t.kind) {
        ThingKind.SOLEIL -> Unit
        ThingKind.CANARI -> canari(cx, base, u, t.state)
        ThingKind.OEUF -> egg(cx, base, u, t.state)
        ThingKind.MANGUE -> mango(cx, base, u, t.state)
        ThingKind.MANGUIER -> mangoTree(cx, u, t.state)
        ThingKind.PANIER -> basket(cx, base, u, t.state)
        ThingKind.PLANTE -> plant(cx, base, u, t.state)
        ThingKind.FEU -> fire(cx, base, u, t.state)
        ThingKind.PLAT -> dish(cx, base, u, t.state)
        ThingKind.CERF_VOLANT -> kite(cx, base, u, t.state)
        ThingKind.CADEAU -> gift(cx, base, u, t.state)
        ThingKind.BALLON -> balloon(cx, base, u, t.state)
        ThingKind.GLACE -> iceCream(cx, base, u, t.state)
        ThingKind.TISSU -> cloth(cx, base, u, t.state)
        ThingKind.BOUGIE -> candle(cx, base, u, t.state)
        ThingKind.TAMBOUR -> drum(cx, base, u)
        ThingKind.TABOURET -> stool(cx, base, u)
        ThingKind.CALEBASSE -> calabash(cx, base, u)
    }
}

/** Le canari (jarre en terre) : entier, fêlé d'un éclair, puis en morceaux. */
private fun Sketch.canari(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    if (state >= 2) {
        shape(SceneColors.Clay, cx - u, base, cx - u * 0.4f, base - u * 0.5f, cx - u * 0.1f, base, outline = true)
        shape(
            SceneColors.ClayDeep,
            cx,
            base,
            cx + u * 0.3f,
            base - u * 0.6f,
            cx + u * 0.8f,
            base - u * 0.1f,
            cx + u * 0.6f,
            base,
            outline = true,
        )
        shape(SceneColors.Clay, cx + u * 0.9f, base, cx + u * 1.1f, base - u * 0.25f, cx + u * 1.3f, base, outline = true)
        return
    }
    oval(SceneColors.Clay, cx, base - u * 0.55f, u * 0.65f, u * 0.55f)
    ovalLine(ConteColors.Ink, cx, base - u * 0.55f, u * 0.65f, u * 0.55f)
    rect(SceneColors.ClayDeep, cx - u * 0.3f, base - u * 1.25f, u * 0.6f, u * 0.25f)
    seg(SceneColors.ClayDeep, cx - u * 0.55f, base - u * 0.6f, cx + u * 0.55f, base - u * 0.6f, line)
    if (state == 1) {
        val p = Path()
        p.moveTo(cx - u * 0.1f, base - u * 1.05f)
        p.lineTo(cx + u * 0.12f, base - u * 0.75f)
        p.lineTo(cx - u * 0.08f, base - u * 0.5f)
        p.lineTo(cx + u * 0.15f, base - u * 0.2f)
        scope.drawPath(p, ConteColors.Ink, style = Stroke(line * 1.6f, cap = StrokeCap.Round))
    }
}

private fun Sketch.egg(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    // Un petit nid de paille.
    oval(SceneColors.Thatch, cx, base - u * 0.1f, u * 0.6f, u * 0.15f)
    if (state == 2) {
        shape(
            SceneColors.Fur,
            cx - u * 0.55f,
            base - u * 0.1f,
            cx - u * 0.45f,
            base - u * 0.5f,
            cx - u * 0.15f,
            base - u * 0.4f,
            cx - u * 0.1f,
            base - u * 0.1f,
        )
        shape(
            SceneColors.Fur,
            cx + u * 0.15f,
            base - u * 0.1f,
            cx + u * 0.2f,
            base - u * 0.45f,
            cx + u * 0.5f,
            base - u * 0.5f,
            cx + u * 0.55f,
            base - u * 0.1f,
        )
        // Le poussin.
        oval(SceneColors.FlameCore, cx, base - u * 0.45f, u * 0.3f, u * 0.28f)
        oval(SceneColors.FlameCore, cx + u * 0.1f, base - u * 0.85f, u * 0.2f, u * 0.2f)
        oval(ConteColors.Ink, cx + u * 0.16f, base - u * 0.88f, u * 0.04f, u * 0.04f)
        shape(SceneColors.Flame, cx + u * 0.28f, base - u * 0.86f, cx + u * 0.42f, base - u * 0.8f, cx + u * 0.28f, base - u * 0.76f)
        return
    }
    oval(SceneColors.Fur, cx, base - u * 0.5f, u * 0.38f, u * 0.5f)
    ovalLine(ConteColors.Ink, cx, base - u * 0.5f, u * 0.38f, u * 0.5f)
    if (state == 1) {
        val p = Path()
        p.moveTo(cx - u * 0.36f, base - u * 0.6f)
        p.lineTo(cx - u * 0.15f, base - u * 0.75f)
        p.lineTo(cx, base - u * 0.55f)
        p.lineTo(cx + u * 0.18f, base - u * 0.75f)
        p.lineTo(cx + u * 0.36f, base - u * 0.6f)
        scope.drawPath(p, ConteColors.Ink, style = Stroke(line * 1.4f, cap = StrokeCap.Round))
    }
}

/** La mangue : entière, croquée (une bouchée manque), puis il ne reste que le noyau. */
private fun Sketch.mango(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    val cy = base - u * 0.4f
    if (state >= 2) {
        oval(SceneColors.Thatch, cx, base - u * 0.2f, u * 0.25f, u * 0.18f)
        ovalLine(ConteColors.Ink, cx, base - u * 0.2f, u * 0.25f, u * 0.18f)
        for (i in -1..1) seg(SceneColors.Wood, cx + i * u * 0.1f, base - u * 0.32f, cx + i * u * 0.14f, base - u * 0.42f, line * 0.8f)
        return
    }
    val bite = Path()
    if (state == 1) bite.addOval(Rect(Offset(cx + u * 0.5f, cy - u * 0.3f), u * 0.28f))
    scope.clipPath(bite, ClipOp.Difference) {
        oval(SceneColors.Mango, cx, cy, u * 0.6f, u * 0.4f)
        oval(SceneColors.MangoBlush, cx - u * 0.25f, cy - u * 0.1f, u * 0.25f, u * 0.2f)
        ovalLine(ConteColors.Ink, cx, cy, u * 0.6f, u * 0.4f)
    }
    if (state == 1) oval(SceneColors.FlameCore, cx + u * 0.38f, cy - u * 0.2f, u * 0.08f, u * 0.08f)
    seg(SceneColors.Leaf, cx - u * 0.55f, cy - u * 0.1f, cx - u * 0.75f, cy - u * 0.35f, line * 1.5f)
}

/** Le manguier : son nombre de mangues ne fait que baisser. */
private fun Sketch.mangoTree(
    cx: Float,
    u: Float,
    state: Int,
) {
    rect(SceneColors.Bark, cx - u * 0.25f, ground - u * 2.6f, u * 0.5f, u * 2.6f)
    for ((dx, dy) in listOf(-0.8f to 3.2f, 0f to 3.7f, 0.8f to 3.2f, 0f to 2.8f)) {
        oval(
            SceneColors.Leaf,
            cx + dx * u,
            ground - dy * u,
            u * 1.1f,
            u * 0.8f,
        )
    }
    val left = (MANGO_SLOTS - state).coerceIn(0, MANGO_SLOTS)
    for (i in 0 until left) {
        val (dx, dy) = MANGO_SPOTS[i]
        oval(SceneColors.Mango, cx + dx * u, ground - dy * u, u * 0.22f, u * 0.28f)
        ovalLine(ConteColors.Ink, cx + dx * u, ground - dy * u, u * 0.22f, u * 0.28f, line * 0.8f)
    }
}

/** Le panier : vide, à moitié plein, plein (des fruits en dépassent). */
private fun Sketch.basket(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    val fruits = listOf(0, 2, 5)[state.coerceIn(0, 2)]
    for (i in 0 until fruits) {
        val row = if (i < 3) 0 else 1
        val col = if (row == 0) i else i - 3
        oval(SceneColors.Mango, cx + (col - (if (row == 0) 1f else 0.5f)) * u * 0.38f, base - u * (0.75f + row * 0.28f), u * 0.2f, u * 0.2f)
    }
    shape(
        SceneColors.Thatch,
        cx - u * 0.7f,
        base - u * 0.75f,
        cx + u * 0.7f,
        base - u * 0.75f,
        cx + u * 0.5f,
        base,
        cx - u * 0.5f,
        base,
        outline = true,
    )
    for (i in 1..2) {
        seg(
            SceneColors.Wood,
            cx - u * (0.7f - i * 0.07f),
            base - u * (0.75f - i * 0.25f),
            cx + u * (0.7f - i * 0.07f),
            base - u * (0.75f - i * 0.25f),
            line,
        )
    }
}

/** La plante : une graine dans la terre, une pousse, une fleur. */
private fun Sketch.plant(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    shape(
        SceneColors.Pot,
        cx - u * 0.45f,
        base - u * 0.6f,
        cx + u * 0.45f,
        base - u * 0.6f,
        cx + u * 0.32f,
        base,
        cx - u * 0.32f,
        base,
        outline = true,
    )
    oval(SceneColors.Bark, cx, base - u * 0.6f, u * 0.4f, u * 0.08f)
    when (state) {
        0 -> oval(SceneColors.Wood, cx, base - u * 0.66f, u * 0.08f, u * 0.05f)
        1 -> {
            seg(SceneColors.Plant, cx, base - u * 0.6f, cx, base - u * 1.0f, line * 1.4f)
            oval(SceneColors.Plant, cx - u * 0.14f, base - u * 1.0f, u * 0.15f, u * 0.07f)
            oval(SceneColors.Plant, cx + u * 0.14f, base - u * 0.92f, u * 0.15f, u * 0.07f)
        }
        else -> {
            seg(SceneColors.Plant, cx, base - u * 0.6f, cx, base - u * 1.5f, line * 1.4f)
            oval(SceneColors.Plant, cx - u * 0.2f, base - u * 1.0f, u * 0.2f, u * 0.08f)
            oval(SceneColors.Plant, cx + u * 0.2f, base - u * 1.15f, u * 0.2f, u * 0.08f)
            for (i in 0 until PETALS) {
                val a = i * 2 * PI.toFloat() / PETALS
                oval(SceneColors.Flower, cx + cos(a) * u * 0.18f, base - u * 1.6f + sin(a) * u * 0.18f, u * 0.13f, u * 0.13f)
            }
            oval(SceneColors.FlameCore, cx, base - u * 1.6f, u * 0.1f, u * 0.1f)
        }
    }
}

/** Le feu : du bois prêt, des flammes, puis des braises qui fument. */
private fun Sketch.fire(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    for (i in -2..2) oval(SceneColors.Ash, cx + i * u * 0.3f, base - u * 0.05f, u * 0.14f, u * 0.1f)
    seg(SceneColors.Wood, cx - u * 0.6f, base - u * 0.1f, cx + u * 0.5f, base - u * 0.3f, u * 0.14f)
    seg(SceneColors.Wood, cx + u * 0.6f, base - u * 0.1f, cx - u * 0.5f, base - u * 0.3f, u * 0.14f)
    when (state) {
        1 -> {
            shape(
                SceneColors.Flame,
                cx - u * 0.45f,
                base - u * 0.2f,
                cx - u * 0.2f,
                base - u * 1.0f,
                cx,
                base - u * 0.6f,
                cx + u * 0.15f,
                base - u * 1.3f,
                cx + u * 0.45f,
                base - u * 0.2f,
            )
            shape(SceneColors.FlameCore, cx - u * 0.2f, base - u * 0.2f, cx, base - u * 0.75f, cx + u * 0.2f, base - u * 0.2f)
        }
        2 -> {
            for (i in -1..1) oval(SceneColors.Ember, cx + i * u * 0.22f, base - u * 0.25f, u * 0.16f, u * 0.1f)
            for (i in 0..2) {
                oval(
                    SceneColors.Ash.copy(alpha = 0.45f),
                    cx + i * u * 0.12f,
                    base - u * (0.7f + i * 0.35f),
                    u * (0.15f + i * 0.05f),
                    u * 0.12f,
                )
            }
        }
        else -> Unit
    }
}

/** Le plat : plein (un dôme de riz), entamé, vide (quelques miettes). */
private fun Sketch.dish(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    when (state) {
        0 -> oval(SceneColors.Paper, cx, base - u * 0.45f, u * 0.6f, u * 0.4f)
        1 -> {
            oval(SceneColors.Paper, cx - u * 0.2f, base - u * 0.38f, u * 0.38f, u * 0.25f)
            oval(SceneColors.MangoBlush, cx - u * 0.25f, base - u * 0.5f, u * 0.1f, u * 0.08f)
        }
        else -> for (i in 0..2) oval(SceneColors.Paper, cx + (i - 1) * u * 0.3f, base - u * 0.35f, u * 0.05f, u * 0.04f)
    }
    if (state == 0) oval(SceneColors.MangoBlush, cx + u * 0.1f, base - u * 0.7f, u * 0.12f, u * 0.09f)
    shape(
        SceneColors.Clay,
        cx - u * 0.85f,
        base - u * 0.35f,
        cx + u * 0.85f,
        base - u * 0.35f,
        cx + u * 0.5f,
        base,
        cx - u * 0.5f,
        base,
        outline = true,
    )
}

/** Le cerf-volant : en pièces, monté (posé), puis haut dans le ciel au bout de sa ficelle. */
private fun Sketch.kite(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    when (state) {
        0 -> {
            seg(SceneColors.Wood, cx - u * 0.8f, base - u * 0.05f, cx + u * 0.1f, base - u * 0.15f, line * 1.5f)
            seg(SceneColors.Wood, cx - u * 0.3f, base - u * 0.02f, cx + u * 0.5f, base - u * 0.1f, line * 1.5f)
            shape(SceneColors.Wax4, cx + u * 0.2f, base, cx + u * 0.9f, base - u * 0.1f, cx + u * 0.7f, base - u * 0.35f, outline = true)
        }
        1 -> diamond(cx, base - u * 0.75f, u * 0.55f, u * 0.75f)
        else -> {
            val kx = cx + u * 0.4f
            val ky = y(0.2f)
            seg(ConteColors.Ink, kx, ky + u * 0.6f, cx - u * 0.6f, base - u * 0.9f, line * 0.7f)
            diamond(kx, ky, u * 0.5f, u * 0.65f)
        }
    }
}

private fun Sketch.diamond(
    cx: Float,
    cy: Float,
    rx: Float,
    ry: Float,
) {
    shape(SceneColors.Wax4, cx, cy - ry, cx + rx, cy, cx, cy + ry, cx - rx, cy, outline = true)
    seg(SceneColors.Wood, cx, cy - ry, cx, cy + ry, line)
    seg(SceneColors.Wood, cx - rx, cy, cx + rx, cy, line)
    for (i in 1..3) oval(SceneColors.Wax3, cx + (i % 2) * rx * 0.2f, cy + ry + i * ry * 0.28f, rx * 0.12f, ry * 0.07f)
}

private fun Sketch.gift(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    rect(SceneColors.Gift, cx - u * 0.5f, base - u * 0.8f, u, u * 0.8f)
    rect(SceneColors.Ribbon, cx - u * 0.08f, base - u * 0.8f, u * 0.16f, u * 0.8f)
    if (state == 0) {
        rect(SceneColors.Gift, cx - u * 0.58f, base - u, u * 1.16f, u * 0.22f)
        rect(SceneColors.Ribbon, cx - u * 0.08f, base - u, u * 0.16f, u * 0.22f)
        oval(SceneColors.Ribbon, cx - u * 0.18f, base - u * 1.08f, u * 0.17f, u * 0.1f)
        oval(SceneColors.Ribbon, cx + u * 0.18f, base - u * 1.08f, u * 0.17f, u * 0.1f)
    } else {
        // Couvercle posé à côté, papier déchiré, et une étoile qui sort.
        rect(SceneColors.Gift, cx + u * 0.6f, base - u * 0.22f, u * 0.9f, u * 0.22f)
        shape(
            SceneColors.FlameCore,
            cx,
            base - u * 1.4f,
            cx + u * 0.12f,
            base - u * 1.1f,
            cx,
            base - u * 0.95f,
            cx - u * 0.12f,
            base - u * 1.1f,
        )
    }
    scope.drawRect(ConteColors.Ink, Offset(cx - u * 0.5f, base - u * 0.8f), Size(u, u * 0.8f), style = Stroke(line))
}

private fun Sketch.balloon(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    if (state == 0) {
        seg(ConteColors.Ink, cx, base, cx + u * 0.1f, base - u * 1.2f, line * 0.7f)
        oval(SceneColors.Balloon, cx + u * 0.1f, base - u * 1.6f, u * 0.38f, u * 0.45f)
        oval(SceneColors.Paper.copy(alpha = 0.6f), cx - u * 0.02f, base - u * 1.75f, u * 0.08f, u * 0.12f)
        ovalLine(ConteColors.Ink, cx + u * 0.1f, base - u * 1.6f, u * 0.38f, u * 0.45f)
    } else {
        for (i in -1..1) {
            shape(
                SceneColors.Balloon,
                cx + i * u * 0.3f,
                base,
                cx + i * u * 0.3f + u * 0.15f,
                base - u * 0.2f,
                cx + i * u * 0.3f + u * 0.25f,
                base,
            )
        }
        seg(ConteColors.Ink, cx, base - u * 0.02f, cx + u * 0.5f, base - u * 0.02f, line * 0.7f)
    }
}

/** La glace : une boule ronde, une boule qui coule, puis une flaque. */
private fun Sketch.iceCream(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    if (state >= 2) {
        oval(SceneColors.Ice, cx, ground - u * 0.05f, u * 0.6f, u * 0.12f)
    }
    shape(SceneColors.Cone, cx - u * 0.28f, base - u * 0.8f, cx + u * 0.28f, base - u * 0.8f, cx, base, outline = true)
    when (state) {
        0 -> {
            oval(SceneColors.Ice, cx, base - u * 1.0f, u * 0.32f, u * 0.3f)
            oval(SceneColors.IceMint, cx, base - u * 1.35f, u * 0.25f, u * 0.22f)
        }
        1 -> {
            oval(SceneColors.Ice, cx, base - u * 0.92f, u * 0.34f, u * 0.22f)
            for (i in -1..1) oval(SceneColors.Ice, cx + i * u * 0.18f, base - u * (0.7f - (i + 1) * 0.08f), u * 0.06f, u * 0.12f)
        }
        else -> Unit
    }
}

/** Le tissu : un coupon plié, des pièces coupées, puis une chemise cousue. */
@Suppress("LongMethod")
private fun Sketch.cloth(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    when (state) {
        0 -> {
            for (i in 0..2) {
                rect(
                    if (i % 2 ==
                        0
                    ) {
                        SceneColors.Cloth
                    } else {
                        SceneColors.ClothPattern
                    },
                    cx - u * 0.6f,
                    base - u * (0.2f + i * 0.2f),
                    u * 1.2f,
                    u * 0.2f,
                )
            }
            scope.drawRect(ConteColors.Ink, Offset(cx - u * 0.6f, base - u * 0.6f), Size(u * 1.2f, u * 0.6f), style = Stroke(line))
        }
        1 -> {
            shape(
                SceneColors.Cloth,
                cx - u * 0.9f,
                base,
                cx - u * 0.3f,
                base,
                cx - u * 0.4f,
                base - u * 0.5f,
                cx - u * 0.8f,
                base - u * 0.5f,
                outline = true,
            )
            shape(
                SceneColors.Cloth,
                cx + u * 0.1f,
                base,
                cx + u * 0.9f,
                base,
                cx + u * 0.7f,
                base - u * 0.35f,
                cx + u * 0.2f,
                base - u * 0.35f,
                outline = true,
            )
            seg(SceneColors.Ash, cx - u * 0.2f, base - u * 0.05f, cx, base - u * 0.4f, line * 1.4f)
        }
        else -> {
            val top = base - u * 1.1f
            shape(
                SceneColors.Cloth,
                cx - u * 0.35f,
                top,
                cx + u * 0.35f,
                top,
                cx + u * 0.75f,
                top + u * 0.35f,
                cx + u * 0.4f,
                top + u * 0.5f,
                cx + u * 0.4f,
                base,
                cx - u * 0.4f,
                base,
                cx - u * 0.4f,
                top + u * 0.5f,
                cx - u * 0.75f,
                top + u * 0.35f,
                outline = true,
            )
            for (i in 0..2) oval(SceneColors.ClothPattern, cx, top + u * (0.3f + i * 0.22f), u * 0.05f, u * 0.05f)
        }
    }
}

/** La bougie : neuve et haute, à moitié fondue, puis une flaque de cire avec une mèche qui fume. */
private fun Sketch.candle(
    cx: Float,
    base: Float,
    u: Float,
    state: Int,
) {
    oval(SceneColors.Clay, cx, base - u * 0.05f, u * 0.4f, u * 0.1f)
    val tall = listOf(1.2f, 0.6f, 0.08f)[state.coerceIn(0, 2)]
    if (state < 2) {
        rect(SceneColors.Candle, cx - u * 0.15f, base - u * (0.1f + tall), u * 0.3f, u * tall)
        scope.drawRect(ConteColors.Ink, Offset(cx - u * 0.15f, base - u * (0.1f + tall)), Size(u * 0.3f, u * tall), style = Stroke(line))
        val top = base - u * (0.1f + tall)
        oval(SceneColors.Flame, cx, top - u * 0.2f, u * 0.09f, u * 0.17f)
        oval(SceneColors.FlameCore, cx, top - u * 0.16f, u * 0.05f, u * 0.09f)
    } else {
        oval(SceneColors.Candle, cx, base - u * 0.12f, u * 0.3f, u * 0.08f)
        seg(ConteColors.Ink, cx, base - u * 0.12f, cx, base - u * 0.3f, line)
        for (i in 0..1) oval(SceneColors.Ash.copy(alpha = 0.4f), cx + i * u * 0.1f, base - u * (0.5f + i * 0.25f), u * 0.1f, u * 0.08f)
    }
}

private fun Sketch.drum(
    cx: Float,
    base: Float,
    u: Float,
) {
    shape(
        SceneColors.Wood,
        cx - u * 0.35f,
        base - u,
        cx + u * 0.35f,
        base - u,
        cx + u * 0.12f,
        base - u * 0.4f,
        cx + u * 0.25f,
        base,
        cx - u * 0.25f,
        base,
        cx - u * 0.12f,
        base - u * 0.4f,
        outline = true,
    )
    oval(SceneColors.Paper, cx, base - u, u * 0.35f, u * 0.08f)
}

private fun Sketch.stool(
    cx: Float,
    base: Float,
    u: Float,
) {
    oval(SceneColors.Wood, cx, base - u * 0.5f, u * 0.45f, u * 0.1f)
    for (d in listOf(-0.3f, 0.3f)) seg(SceneColors.Wood, cx + d * u, base - u * 0.45f, cx + d * u * 1.2f, base, u * 0.1f)
}

private fun Sketch.calabash(
    cx: Float,
    base: Float,
    u: Float,
) {
    oval(SceneColors.Thatch, cx, base - u * 0.3f, u * 0.5f, u * 0.3f)
    ovalLine(ConteColors.Ink, cx, base - u * 0.3f, u * 0.5f, u * 0.3f)
    seg(SceneColors.Wood, cx - u * 0.4f, base - u * 0.35f, cx + u * 0.4f, base - u * 0.35f, line)
}

private const val UNIT = 0.13f
private const val MANGO_SLOTS = 3
private const val PETALS = 5
private val MANGO_SPOTS = listOf(-0.7f to 2.9f, 0.3f to 3.3f, 0.8f to 2.7f)
