package dev.kevin.kevconte.ui.scene

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import dev.kevin.kevconte.domain.model.Actor
import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Face
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.ui.theme.ConteColors
import dev.kevin.kevconte.ui.theme.SceneColors

/** Allure d'un humain : taille, peau, habit. */
private class Look(
    val height: Float,
    val skin: Color,
    val cloth: Color,
    val lower: Color,
    /** Robe ou boubou jusqu'aux mollets. */
    val long: Boolean,
)

private fun look(kind: ActorKind): Look =
    when (kind) {
        ActorKind.AWA -> Look(0.42f, SceneColors.SkinWarm, SceneColors.Wax1, SceneColors.Wax1, long = false)
        ActorKind.KOFI -> Look(0.44f, SceneColors.SkinDeep, SceneColors.Wax2, SceneColors.Wood, long = false)
        ActorKind.MAMIE -> Look(0.5f, SceneColors.SkinDeep, SceneColors.Wax4, SceneColors.Wax4, long = true)
        else -> Look(0.56f, SceneColors.SkinLight, SceneColors.Wax5, SceneColors.Wax5, long = true)
    }

internal fun Sketch.actor(a: Actor) {
    if (a.kind.person) person(a) else animal(a)
}

/** Où sont les pieds, les hanches, les épaules et la tête d'un humain selon sa pose. */
private class Body(
    val cx: Float,
    val hip: Float,
    val shoulder: Float,
    val head: Float,
    val headR: Float,
    val s: Float,
)

@Suppress("LongMethod")
private fun Sketch.person(a: Actor) {
    val l = look(a.kind)
    val s = h * l.height
    val f = a.facing.toFloat()
    val lift = if (a.pose == Pose.SAUTE) h * 0.08f else 0f
    val low = a.pose == Pose.ASSIS || a.pose == Pose.DORT
    val feet = ground - lift
    val hip = if (low) feet - s * 0.1f else feet - s * 0.38f
    val lean = if (a.pose == Pose.COURT) f * s * 0.08f else 0f
    val shoulder = hip - s * 0.34f
    val headR = s * 0.13f
    val b = Body(x(a.x), hip, shoulder, shoulder - headR * 0.95f, headR, s)
    val limb = s * 0.075f
    // Jambes.
    val stride =
        when (a.pose) {
            Pose.MARCHE -> s * 0.1f
            Pose.COURT -> s * 0.17f
            Pose.SAUTE -> s * 0.06f
            else -> s * 0.04f
        }
    if (low) {
        seg(l.skin, b.cx, hip, b.cx + f * s * 0.3f, feet - s * 0.02f, limb)
        oval(ConteColors.Ink, b.cx + f * s * 0.33f, feet - s * 0.02f, s * 0.05f, s * 0.03f)
    } else {
        for (d in listOf(-stride, stride)) {
            seg(l.skin, b.cx, hip, b.cx + d, feet, limb)
            oval(ConteColors.Ink, b.cx + d + f * s * 0.02f, feet, s * 0.05f, s * 0.025f)
        }
    }
    // Habit : robe ou boubou en trapèze, sinon chemise et culotte.
    val top = b.cx + lean
    if (l.long) {
        val hem = if (low) hip + s * 0.02f else feet - s * 0.1f
        shape(l.cloth, top - s * 0.11f, shoulder, top + s * 0.11f, shoulder, b.cx + s * 0.2f, hem, b.cx - s * 0.2f, hem, outline = true)
        seg(SceneColors.Wax3, top - s * 0.05f, shoulder + s * 0.06f, top + s * 0.05f, shoulder + s * 0.06f, line)
    } else {
        val hem = hip + s * 0.08f
        if (a.kind == ActorKind.AWA) {
            shape(l.cloth, top - s * 0.1f, shoulder, top + s * 0.1f, shoulder, b.cx + s * 0.17f, hem, b.cx - s * 0.17f, hem, outline = true)
        } else {
            shape(
                l.lower,
                b.cx - s * 0.12f,
                hip - s * 0.02f,
                b.cx + s * 0.12f,
                hip - s * 0.02f,
                b.cx + s * 0.13f,
                hem,
                b.cx - s * 0.13f,
                hem,
            )
            shape(
                l.cloth,
                top - s * 0.12f,
                shoulder,
                top + s * 0.12f,
                shoulder,
                b.cx + s * 0.12f,
                hip,
                b.cx - s * 0.12f,
                hip,
                outline = true,
            )
        }
        for (i in 0..1) oval(SceneColors.Wax3, top + (i - 0.5f) * s * 0.1f, shoulder + s * 0.12f, s * 0.025f, s * 0.025f)
    }
    arms(a, b, l.skin, top, f)
    head(a, Body(top, hip, shoulder, b.head, headR, s), l.skin, f)
}

/** Bras : levés pour sauter, en balancier pour marcher ou courir, sinon le long du corps. */
private fun Sketch.arms(
    a: Actor,
    b: Body,
    skin: Color,
    top: Float,
    f: Float,
) {
    val s = b.s
    val y0 = b.shoulder + s * 0.03f
    val hands =
        when (a.pose) {
            Pose.SAUTE -> listOf(-s * 0.18f to -s * 0.22f, s * 0.18f to -s * 0.22f)
            Pose.COURT, Pose.MARCHE -> listOf(-f * s * 0.16f to s * 0.2f, f * s * 0.18f to s * 0.14f)
            Pose.ASSIS, Pose.DORT -> listOf(f * s * 0.14f to s * 0.26f, f * s * 0.2f to s * 0.24f)
            Pose.DEBOUT -> listOf(-s * 0.15f to s * 0.27f, s * 0.15f to s * 0.27f)
        }
    for ((dx, dy) in hands) {
        seg(skin, top + (if (dx < 0) -1 else 1) * s * 0.1f, y0, top + dx, y0 + dy, s * 0.06f)
        oval(skin, top + dx, y0 + dy, s * 0.035f, s * 0.035f)
    }
}

@Suppress("LongMethod")
private fun Sketch.head(
    a: Actor,
    b: Body,
    skin: Color,
    f: Float,
) {
    val r = b.headR
    val cx = b.cx + f * r * 0.1f
    val cy = b.head
    // Coiffures (derrière la tête) : macarons d'Awa.
    if (a.kind == ActorKind.AWA) {
        oval(SceneColors.Hair, cx - r * 0.8f, cy - r * 0.8f, r * 0.42f, r * 0.42f)
        oval(SceneColors.Hair, cx + r * 0.8f, cy - r * 0.8f, r * 0.42f, r * 0.42f)
    }
    oval(skin, cx, cy, r, r)
    ovalLine(ConteColors.Ink, cx, cy, r, r)
    when (a.kind) {
        ActorKind.KOFI -> {
            val p = Path()
            p.moveTo(cx - r, cy - r * 0.1f)
            p.cubicTo(cx - r, cy - r * 1.3f, cx + r, cy - r * 1.3f, cx + r, cy - r * 0.1f)
            p.close()
            scope.drawPath(p, SceneColors.Hair)
        }
        ActorKind.MAMIE -> {
            // Foulard noué (gélé).
            shape(
                SceneColors.Wax3,
                cx - r * 1.15f,
                cy - r * 0.25f,
                cx + r * 1.15f,
                cy - r * 0.25f,
                cx + r * 0.8f,
                cy - r * 1.4f,
                cx - r * 0.9f,
                cy - r * 1.3f,
            )
            oval(SceneColors.Wax3, cx - f * r * 0.9f, cy - r * 1.2f, r * 0.4f, r * 0.3f)
        }
        ActorKind.MOUSSA -> {
            // Calotte brodée et barbe courte.
            scope.drawRect(SceneColors.Paper, Offset(cx - r * 0.85f, cy - r * 1.35f), Size(r * 1.7f, r * 0.75f))
            seg(SceneColors.Wax3, cx - r * 0.85f, cy - r * 0.85f, cx + r * 0.85f, cy - r * 0.85f, line)
            val beard = Path()
            beard.moveTo(cx - r * 0.75f, cy + r * 0.3f)
            beard.quadraticTo(cx, cy + r * 1.5f, cx + r * 0.75f, cy + r * 0.3f)
            beard.close()
            scope.drawPath(beard, SceneColors.Hair)
        }
        else -> Unit
    }
    face(a.face, a.pose == Pose.DORT, cx + f * r * 0.15f, cy, r, a.kind == ActorKind.MOUSSA)
}

/** Yeux et bouche selon l'humeur ; un dormeur ferme les yeux et laisse filer des « z ». */
internal fun Sketch.face(
    face: Face,
    asleep: Boolean,
    cx: Float,
    cy: Float,
    r: Float,
    beard: Boolean = false,
) {
    val eye = r * 0.13f
    for (d in listOf(-1f, 1f)) {
        if (asleep) {
            seg(ConteColors.Ink, cx + d * r * 0.4f - eye, cy - r * 0.05f, cx + d * r * 0.4f + eye, cy - r * 0.05f, line)
        } else {
            oval(ConteColors.Ink, cx + d * r * 0.38f, cy - r * 0.08f, eye, eye * 1.2f)
        }
    }
    if (asleep) {
        for (i in 0..1) {
            val zx = cx + r * (1.3f + i * 0.5f)
            val zy = cy - r * (1.1f + i * 0.6f)
            val z = r * (0.25f + i * 0.08f)
            shapeZ(zx, zy, z)
        }
        return
    }
    val mouthColor = if (beard) ConteColors.Paper else ConteColors.Ink
    val my = cy + r * 0.42f
    val p = Path()
    when (face) {
        Face.CONTENT -> {
            p.moveTo(cx - r * 0.3f, my - r * 0.05f)
            p.quadraticTo(cx, my + r * 0.25f, cx + r * 0.3f, my - r * 0.05f)
            scope.drawPath(p, mouthColor, style = Stroke(line, cap = StrokeCap.Round))
        }
        Face.RIEUR -> {
            p.moveTo(cx - r * 0.35f, my - r * 0.1f)
            p.quadraticTo(cx, my + r * 0.45f, cx + r * 0.35f, my - r * 0.1f)
            p.close()
            scope.drawPath(p, ConteColors.Ink)
        }
        Face.TRISTE -> {
            p.moveTo(cx - r * 0.28f, my + r * 0.12f)
            p.quadraticTo(cx, my - r * 0.15f, cx + r * 0.28f, my + r * 0.12f)
            scope.drawPath(p, mouthColor, style = Stroke(line, cap = StrokeCap.Round))
            seg(ConteColors.Ink, cx - r * 0.6f, cy - r * 0.3f, cx - r * 0.25f, cy - r * 0.42f, line)
            seg(ConteColors.Ink, cx + r * 0.6f, cy - r * 0.3f, cx + r * 0.25f, cy - r * 0.42f, line)
        }
        Face.SURPRIS -> ovalLine(mouthColor, cx, my + r * 0.05f, r * 0.13f, r * 0.17f)
    }
}

private fun Sketch.shapeZ(
    x0: Float,
    y0: Float,
    z: Float,
) {
    val p = Path()
    p.moveTo(x0 - z / 2, y0 - z / 2)
    p.lineTo(x0 + z / 2, y0 - z / 2)
    p.lineTo(x0 - z / 2, y0 + z / 2)
    p.lineTo(x0 + z / 2, y0 + z / 2)
    scope.drawPath(p, ConteColors.Ink, style = Stroke(line * 0.8f, cap = StrokeCap.Round))
}

/** Allure d'une bête : taille, pelage, tache. */
private class Coat(
    val size: Float,
    val fur: Color,
    val patch: Color,
)

private fun coat(kind: ActorKind): Coat =
    when (kind) {
        ActorKind.CHEVRE -> Coat(0.3f, SceneColors.Fur, SceneColors.FurBrown)
        ActorKind.POULE -> Coat(0.2f, SceneColors.FurGinger, SceneColors.FurBrown)
        ActorKind.CHIEN -> Coat(0.28f, SceneColors.FurBrown, SceneColors.Fur)
        ActorKind.SINGE -> Coat(0.3f, SceneColors.FurBrown, SceneColors.SkinLight)
        else -> Coat(0.24f, SceneColors.FurGrey, SceneColors.Fur)
    }

@Suppress("LongMethod", "CyclomaticComplexMethod")
private fun Sketch.animal(a: Actor) {
    val c = coat(a.kind)
    val s = h * c.size
    val f = a.facing.toFloat()
    val lift = if (a.pose == Pose.SAUTE) h * 0.07f else 0f
    val low = a.pose == Pose.ASSIS || a.pose == Pose.DORT
    val feet = ground - lift
    val cx = x(a.x)
    val bodyY = if (low) feet - s * 0.22f else feet - s * 0.45f
    val spread = if (a.pose == Pose.COURT) s * 0.12f else 0f
    if (a.kind == ActorKind.POULE) {
        hen(cx, feet, s, f, c, a, low)
        return
    }
    // Pattes.
    if (!low) {
        for (dx in listOf(-0.32f, -0.18f, 0.18f, 0.32f)) {
            val sw = if (dx < 0) -spread else spread
            seg(c.fur, cx + dx * s, bodyY, cx + dx * s + sw, feet, s * 0.08f)
            seg(ConteColors.Ink, cx + dx * s + sw - s * 0.03f, feet, cx + dx * s + sw + s * 0.03f, feet, line)
        }
    }
    // Queue.
    val tail = cx - f * s * 0.42f
    when (a.kind) {
        ActorKind.SINGE -> {
            val p = Path()
            p.moveTo(tail, bodyY)
            p.cubicTo(tail - f * s * 0.5f, bodyY - s * 0.1f, tail - f * s * 0.4f, bodyY - s * 0.7f, tail - f * s * 0.15f, bodyY - s * 0.5f)
            scope.drawPath(p, c.fur, style = Stroke(s * 0.06f, cap = StrokeCap.Round))
        }
        ActorKind.CHAT -> seg(c.fur, tail, bodyY, tail - f * s * 0.15f, bodyY - s * 0.45f, s * 0.07f)
        ActorKind.CHIEN -> seg(c.fur, tail, bodyY - s * 0.05f, tail - f * s * 0.2f, bodyY - s * 0.35f, s * 0.07f)
        else -> seg(c.fur, tail, bodyY - s * 0.05f, tail - f * s * 0.1f, bodyY - s * 0.2f, s * 0.06f)
    }
    // Corps et tache.
    oval(c.fur, cx, bodyY, s * 0.45f, s * 0.24f)
    ovalLine(ConteColors.Ink, cx, bodyY, s * 0.45f, s * 0.24f)
    oval(c.patch, cx - f * s * 0.1f, bodyY - s * 0.05f, s * 0.14f, s * 0.1f)
    // Tête.
    val hx = cx + f * s * 0.42f
    val hy = bodyY - s * 0.3f
    val r = s * 0.2f
    when (a.kind) {
        ActorKind.CHEVRE -> {
            seg(SceneColors.Wood, hx - r * 0.3f, hy - r * 0.7f, hx - f * r * 0.9f, hy - r * 1.6f, s * 0.05f)
            seg(SceneColors.Wood, hx + r * 0.3f, hy - r * 0.7f, hx - f * r * 0.3f, hy - r * 1.7f, s * 0.05f)
            shape(c.fur, hx - r * 0.3f, hy + r * 0.6f, hx + r * 0.3f, hy + r * 0.6f, hx, hy + r * 1.4f)
        }
        ActorKind.CHAT -> {
            shape(c.fur, hx - r, hy - r * 0.2f, hx - r * 0.6f, hy - r * 1.4f, hx - r * 0.1f, hy - r * 0.7f)
            shape(c.fur, hx + r, hy - r * 0.2f, hx + r * 0.6f, hy - r * 1.4f, hx + r * 0.1f, hy - r * 0.7f)
        }
        else -> Unit
    }
    oval(c.fur, hx, hy, r, r)
    ovalLine(ConteColors.Ink, hx, hy, r, r)
    when (a.kind) {
        ActorKind.CHIEN -> oval(c.patch, hx - f * r * 0.8f, hy + r * 0.2f, r * 0.35f, r * 0.6f)
        ActorKind.SINGE -> oval(c.patch, hx + f * r * 0.1f, hy + r * 0.15f, r * 0.7f, r * 0.6f)
        else -> Unit
    }
    face(a.face, a.pose == Pose.DORT, hx + f * r * 0.25f, hy + r * 0.05f, r * 0.85f)
}

/** La poule : un corps rond, une crête, un bec, deux pattes fines. */
@Suppress("LongParameterList")
private fun Sketch.hen(
    cx: Float,
    feet: Float,
    s: Float,
    f: Float,
    c: Coat,
    a: Actor,
    low: Boolean,
) {
    val body = if (low) feet - s * 0.3f else feet - s * 0.5f
    if (!low) {
        for (dx in listOf(-0.1f, 0.1f)) seg(SceneColors.Beak, cx + dx * s, body + s * 0.2f, cx + dx * s, feet, line * 1.2f)
    }
    shape(c.patch, cx - f * s * 0.3f, body, cx - f * s * 0.6f, body - s * 0.35f, cx - f * s * 0.15f, body - s * 0.1f)
    oval(c.fur, cx, body, s * 0.34f, s * 0.3f)
    ovalLine(ConteColors.Ink, cx, body, s * 0.34f, s * 0.3f)
    val hx = cx + f * s * 0.28f
    val hy = body - s * 0.32f
    val r = s * 0.17f
    oval(SceneColors.Comb, hx, hy - r, r * 0.5f, r * 0.45f)
    oval(c.fur, hx, hy, r, r)
    shape(SceneColors.Beak, hx + f * r * 0.8f, hy - r * 0.15f, hx + f * r * 1.6f, hy + r * 0.1f, hx + f * r * 0.8f, hy + r * 0.35f)
    if (a.pose == Pose.DORT) {
        seg(ConteColors.Ink, hx, hy, hx + f * r * 0.4f, hy, line)
    } else {
        oval(ConteColors.Ink, hx + f * r * 0.3f, hy - r * 0.1f, r * 0.16f, r * 0.18f)
    }
}
