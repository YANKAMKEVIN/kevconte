package dev.kevin.kevconte.domain.text.fr

import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.text.Act
import dev.kevin.kevconte.domain.text.Lexicon
import dev.kevin.kevconte.domain.text.Name
import dev.kevin.kevconte.domain.text.TaleText
import dev.kevin.kevconte.domain.text.ThingWords
import dev.kevin.kevconte.domain.text.at
import dev.kevin.kevconte.domain.text.by
import dev.kevin.kevconte.domain.text.capitalized
import dev.kevin.kevconte.domain.text.line

/** Le français, langue d'origine des contes. */
object French : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("Awa", true),
            ActorKind.KOFI to Name("Kofi", false),
            ActorKind.MAMIE to Name("Mamie Adjoa", true),
            ActorKind.MOUSSA to Name("Tonton Moussa", false),
            ActorKind.CHEVRE to Name("la chèvre", true),
            ActorKind.POULE to Name("la poule", true),
            ActorKind.CHIEN to Name("le chien", false),
            ActorKind.SINGE to Name("le singe", false),
            ActorKind.CHAT to Name("le chat", false),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "le soleil",
                    "il",
                    listOf(
                        "levant",
                        "haut dans le ciel",
                        "couchant",
                        "couché",
                    ),
                    "Le soleil se lève, monte, puis se couche.",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "le canari",
                    "il",
                    listOf(
                        "entier",
                        "fêlé",
                        "cassé",
                    ),
                    "Un canari cassé ne se recolle pas tout seul.",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "l'œuf",
                    "il",
                    listOf(
                        "entier",
                        "fêlé",
                        "éclos",
                    ),
                    "Un œuf éclos ne se referme pas.",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "la mangue",
                    "elle",
                    listOf(
                        "entière",
                        "croquée",
                        "dévorée",
                    ),
                    "Une mangue croquée ne repousse pas.",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "le manguier",
                    "il",
                    listOf(
                        "chargé de trois mangues",
                        "chargé de deux mangues",
                        "chargé d'une mangue",
                        "sans mangue",
                    ),
                    "Une mangue cueillie ne retourne pas sur l'arbre.",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "le panier",
                    "il",
                    listOf(
                        "vide",
                        "à moitié plein",
                        "plein",
                    ),
                    "Le panier se remplit au fil de la cueillette.",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "la plante",
                    "elle",
                    listOf(
                        "tout juste semée",
                        "en pousse",
                        "en fleur",
                    ),
                    "Une plante grandit, elle ne rapetisse pas.",
                ),
            ThingKind.FEU to
                ThingWords(
                    "le feu",
                    "il",
                    listOf(
                        "pas encore allumé",
                        "en flammes",
                        "en braises",
                    ),
                    "Les braises viennent après les flammes.",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "le plat",
                    "il",
                    listOf(
                        "plein",
                        "entamé",
                        "vide",
                    ),
                    "Ce qui est mangé ne revient pas dans le plat.",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "le cerf-volant",
                    "il",
                    listOf(
                        "en pièces",
                        "monté",
                        "dans le ciel",
                    ),
                    "On monte un cerf-volant avant de le faire voler.",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "le cadeau",
                    "il",
                    listOf(
                        "emballé",
                        "ouvert",
                    ),
                    "Un cadeau ouvert ne se remballe pas tout seul.",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "le ballon",
                    "il",
                    listOf(
                        "gonflé",
                        "crevé",
                    ),
                    "Un ballon crevé ne se regonfle pas tout seul.",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "la glace",
                    "elle",
                    listOf(
                        "entière",
                        "fondante",
                        "fondue",
                    ),
                    "Au soleil, la glace fond ; elle ne regèle pas.",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "le tissu",
                    "il",
                    listOf(
                        "en coupon",
                        "coupé",
                        "cousu",
                    ),
                    "Le tailleur coupe le tissu avant de le coudre.",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "la bougie",
                    "elle",
                    listOf(
                        "neuve",
                        "à moitié fondue",
                        "consumée",
                    ),
                    "Une bougie raccourcit en brûlant.",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "dans la cour",
            Backdrop.MARCHE to "au marché",
            Backdrop.CHAMP to "au champ",
            Backdrop.RIVIERE to "à la rivière",
            Backdrop.BROUSSE to "en brousse",
            Backdrop.ECOLE to "à l'école",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "Une drôle de journée $it" },
            { "Une histoire $it" },
            { "Le conte du jour $it" },
            { "Une aventure $it" },
        )

    override val endings: List<String> =
        listOf(
            "Et le griot conclut : « Cric ! » — « Crac ! »",
            "Voilà comment finit le conte, et personne n'a menti.",
            "Et tout le monde en rit encore aujourd'hui.",
            "Le conte est fini : à toi d'en raconter un !",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("Le soleil monte haut dans le ciel."),
                    line("Le soleil commence à se coucher."),
                    at { "La nuit tombe $it." },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()} heurte le canari : il se fêle." },
                    line("Crac ! Le canari se casse."),
                ),
            ThingKind.OEUF to
                listOf(
                    line("Toc toc : l'œuf se fêle."),
                    line("Un poussin sort de l'œuf !"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()} croque la mangue." },
                    by { "${it.name.capitalized()} finit la mangue jusqu'au noyau." },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()} cueille une première mangue." },
                    by { "${it.name.capitalized()} en cueille une deuxième." },
                    by { "${it.name.capitalized()} cueille la dernière mangue." },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()} met des fruits dans le panier." },
                    line("Le panier est plein !"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("Une pousse sort de terre."),
                    line("La plante fleurit."),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()} allume le feu." },
                    line("Le feu n'est plus que braises."),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()} goûte le plat." },
                    by { "${it.name.capitalized()} vide le plat." },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()} monte le cerf-volant." },
                    line("Le cerf-volant s'envole !"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()} ouvre le cadeau." },
                ),
            ThingKind.BALLON to
                listOf(
                    line("Pchhh ! Le ballon crève."),
                ),
            ThingKind.GLACE to
                listOf(
                    line("La glace commence à fondre."),
                    line("La glace a fondu."),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()} coupe le tissu." },
                    by { "${it.name.capitalized()} coud le tissu." },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("La bougie fond doucement."),
                    line("La bougie s'éteint."),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()} est debout" },
            Pose.MARCHE to { "${it.name.capitalized()} marche" },
            Pose.COURT to { "${it.name.capitalized()} court" },
            Pose.ASSIS to { "${it.name.capitalized()} est ${it.agree("assise", "assis")}" },
            Pose.DORT to { "${it.name.capitalized()} dort" },
            Pose.SAUTE to { "${it.name.capitalized()} saute" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_FR_A + TALES_FR_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "Il était une fois, $place, ${hero.name} et ${friend.name}."

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun.capitalized()} : $high en image $early, $low en image $late. L'image $late vient donc avant."

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "À l'image $late, ${thing.noun} est encore $low, mais à l'image $early, ${thing.pronoun} est déjà $high !"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun.capitalized()} $state"

    override fun sentences(parts: List<String>): String = parts.joinToString(". ", postfix = ".")
}
