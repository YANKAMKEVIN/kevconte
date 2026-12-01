package dev.kevin.kevconte.scene

/**
 * Palette du conte (ARGB), vérifiée par les tests : papier crème, encre brune, une seule couleur d'action
 * (l'indigo de la nuit des veillées), l'or pour l'indice et les étoiles, le rouge brique pour ce qui cloche.
 * Les quatre ciels portent la règle du soleil : ils restent distincts pour les trois daltonismes, et le soleil
 * change aussi de place (jamais la couleur seule).
 */
object Palette {
    const val CREAM = 0xFFF6EAD3
    const val CREAM_DEEP = 0xFFEBD8B6
    const val LINE = 0xFFD2B88A
    const val PAPER = 0xFFFDF6E9
    const val INK = 0xFF3B2314
    const val INK_SOFT = 0xFF654A36
    const val ACTION = 0xFF4B44B5
    const val ACTION_LIGHT = 0xFF7F78E4
    const val ACTION_DEEP = 0xFF2E2884
    const val GOLD = 0xFFF2B630
    const val GOLD_DEEP = 0xFFC2800C
    const val CLASH = 0xFFCF3F2A
    const val WHITE = 0xFFFFFFFF
    const val SCRIM = 0xB8241408
    const val SCRIM_OPAQUE = 0xFF241408

    /** Ciel de chaque état du soleil : aube, midi, couchant, nuit. */
    val SKY = listOf(0xFFF9C49A, 0xFF86C8EE, 0xFFE0694A, 0xFF27305E)

    /** Marques qui portent une règle sur le plateau : indice (or), image choisie (indigo), contradiction (rouge). */
    val MARKS = listOf(GOLD, ACTION, CLASH)

    /** Textes et leurs fonds (au moins 4,5:1). */
    val TEXT_PAIRS =
        listOf(
            INK to PAPER,
            INK to CREAM,
            INK to CREAM_DEEP,
            INK to GOLD,
            INK_SOFT to PAPER,
            INK_SOFT to CREAM,
            INK_SOFT to CREAM_DEEP,
            WHITE to ACTION_DEEP,
            WHITE to SCRIM_OPAQUE,
        )
}
