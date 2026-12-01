package dev.kevin.kevconte.domain.generator

import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.text.capitalized

/** Les phrases des contes générés : une par changement d'état, avec le nom de celui qui agit. */
internal object GenTexts {
    val TITLES = listOf("Une drôle de journée", "Une histoire", "Le conte du jour", "Une aventure")

    val ENDINGS =
        listOf(
            "Et le griot conclut : « Cric ! » — « Crac ! »",
            "Voilà comment finit le conte, et personne n'a menti.",
            "Et tout le monde en rit encore aujourd'hui.",
            "Le conte est fini : à toi d'en raconter un !",
        )

    fun of(backdrop: Backdrop): String =
        when (backdrop) {
            Backdrop.COUR -> "dans la cour"
            Backdrop.MARCHE -> "au marché"
            Backdrop.CHAMP -> "au champ"
            Backdrop.RIVIERE -> "à la rivière"
            Backdrop.BROUSSE -> "en brousse"
            Backdrop.ECOLE -> "à l'école"
        }

    fun opening(
        backdrop: Backdrop,
        hero: ActorKind,
        friend: ActorKind,
    ): String = "Il était une fois, ${of(backdrop)}, ${hero.label} et ${friend.label}."

    /** Phrase du passage à l'état [state] de [kind], faite par [who]. */
    fun step(
        kind: ThingKind,
        state: Int,
        who: ActorKind,
        backdrop: Backdrop,
    ): String {
        val a = who.label.capitalized()
        return when (kind) {
            ThingKind.SOLEIL ->
                listOf("Le soleil monte haut dans le ciel.", "Le soleil commence à se coucher.", "La nuit tombe ${of(backdrop)}.")
            ThingKind.CANARI -> listOf("$a heurte le canari : il se fêle.", "Crac ! Le canari se casse.")
            ThingKind.OEUF -> listOf("Toc toc : l'œuf se fêle.", "Un poussin sort de l'œuf !")
            ThingKind.MANGUE -> listOf("$a croque la mangue.", "$a finit la mangue jusqu'au noyau.")
            ThingKind.MANGUIER -> listOf("$a cueille une première mangue.", "$a en cueille une deuxième.", "$a cueille la dernière mangue.")
            ThingKind.PANIER -> listOf("$a met des fruits dans le panier.", "Le panier est plein !")
            ThingKind.PLANTE -> listOf("Une pousse sort de terre.", "La plante fleurit.")
            ThingKind.FEU -> listOf("$a allume le feu.", "Le feu n'est plus que braises.")
            ThingKind.PLAT -> listOf("$a goûte le plat.", "$a vide le plat.")
            ThingKind.CERF_VOLANT -> listOf("$a monte le cerf-volant.", "Le cerf-volant s'envole !")
            ThingKind.CADEAU -> listOf("$a ouvre le cadeau.")
            ThingKind.BALLON -> listOf("Pchhh ! Le ballon crève.")
            ThingKind.GLACE -> listOf("La glace commence à fondre.", "La glace a fondu.")
            ThingKind.TISSU -> listOf("$a coupe le tissu.", "$a coud le tissu.")
            ThingKind.BOUGIE -> listOf("La bougie fond doucement.", "La bougie s'éteint.")
            ThingKind.TAMBOUR, ThingKind.TABOURET, ThingKind.CALEBASSE -> listOf("$a s'installe.")
        }[(state - 1).coerceAtLeast(0)]
    }
}
