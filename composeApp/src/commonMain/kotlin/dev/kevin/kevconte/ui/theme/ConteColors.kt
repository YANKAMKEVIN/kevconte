package dev.kevin.kevconte.ui.theme

import androidx.compose.ui.graphics.Color
import dev.kevin.kevconte.scene.Palette

/**
 * Palette du conte, tirée de [Palette] (vérifiée par les tests de core) : papier crème et encre brune,
 * une seule couleur d'action (l'indigo des veillées), l'or pour l'indice et les étoiles, le rouge brique
 * pour ce qui cloche. Les dessins des vignettes ont leurs propres teintes, plus douces ([SceneColors]).
 */
object ConteColors {
    val Cream = Color(Palette.CREAM)
    val CreamDeep = Color(Palette.CREAM_DEEP)
    val Line = Color(Palette.LINE)
    val Paper = Color(Palette.PAPER)
    val Ink = Color(Palette.INK)
    val InkSoft = Color(Palette.INK_SOFT)
    val InkFaint = Color(0x66654A36)
    val Action = Color(Palette.ACTION)
    val ActionLight = Color(Palette.ACTION_LIGHT)
    val ActionDeep = Color(Palette.ACTION_DEEP)
    val Gold = Color(Palette.GOLD)
    val GoldDeep = Color(Palette.GOLD_DEEP)
    val Clash = Color(Palette.CLASH)
    val White = Color(Palette.WHITE)
    val Shadow = Color(0x33301808)
    val Scrim = Color(Palette.SCRIM)

    /** Ciel de chaque état du soleil : aube, midi, couchant, nuit. */
    val Sky: List<Color> = Palette.SKY.map { Color(it) }
}

/** Teintes des dessins : peaux, pagnes, bêtes, terre, végétation. Décoratives, elles ne portent aucune règle. */
object SceneColors {
    val SkinDeep = Color(0xFF6B3E26)
    val SkinWarm = Color(0xFF8D5524)
    val SkinLight = Color(0xFFB07A4F)
    val Hair = Color(0xFF231510)
    val Wax1 = Color(0xFFE2563A)
    val Wax2 = Color(0xFF2F8F83)
    val Wax3 = Color(0xFFF2B630)
    val Wax4 = Color(0xFFB5476E)
    val Wax5 = Color(0xFF3E7D3A)
    val Ground = Color(0xFFD9A066)
    val GroundDeep = Color(0xFFB97A45)
    val Grass = Color(0xFF7FA650)
    val GrassDeep = Color(0xFF557A33)
    val Leaf = Color(0xFF3F7D3B)
    val Bark = Color(0xFF7A4B2A)
    val Wall = Color(0xFFE8C9A0)
    val WallDeep = Color(0xFFC79E6F)
    val Roof = Color(0xFFB4553A)
    val Thatch = Color(0xFFC99A4E)
    val Water = Color(0xFF5DA9C9)
    val WaterDeep = Color(0xFF3A7FA0)
    val Clay = Color(0xFFB8643C)
    val ClayDeep = Color(0xFF8A4526)
    val Mango = Color(0xFFF4A52A)
    val MangoBlush = Color(0xFFE0663A)
    val Fur = Color(0xFFF2EBDD)
    val FurBrown = Color(0xFFA87A4E)
    val FurGrey = Color(0xFF9A8F86)
    val FurGinger = Color(0xFFE08A3C)
    val Beak = Color(0xFFF2B630)
    val Comb = Color(0xFFD9423B)
    val Flame = Color(0xFFF77F1E)
    val FlameCore = Color(0xFFFFD24A)
    val Ember = Color(0xFFB5361F)
    val Ash = Color(0xFF6E6259)
    val Wood = Color(0xFF8A5A33)
    val Paper = Color(0xFFFFF6E5)
    val Cone = Color(0xFFD9A35C)
    val Ice = Color(0xFFF7B3C7)
    val IceMint = Color(0xFFBDE7D2)
    val Ribbon = Color(0xFFD9423B)
    val Gift = Color(0xFF2F8F83)
    val Balloon = Color(0xFFE2563A)
    val Candle = Color(0xFFFFF1D0)
    val Star = Color(0xFFFFF4C2)
    val Moon = Color(0xFFFFF1C9)
    val Sun = Color(0xFFFFD24A)
    val SunRim = Color(0xFFF59E1B)
    val Plant = Color(0xFF4E9A3F)
    val Flower = Color(0xFFE85D8A)
    val Pot = Color(0xFFB8643C)
    val Cloth = Color(0xFF2F8F83)
    val ClothPattern = Color(0xFFF2B630)
}
