package dev.kevin.kevconte.domain.text.en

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

/** L'anglais. */
object English : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("Awa", true),
            ActorKind.KOFI to Name("Kofi", false),
            ActorKind.MAMIE to Name("Grandma Adjoa", true),
            ActorKind.MOUSSA to Name("Uncle Moussa", false),
            ActorKind.CHEVRE to Name("the goat", true),
            ActorKind.POULE to Name("the hen", true),
            ActorKind.CHIEN to Name("the dog", false),
            ActorKind.SINGE to Name("the monkey", false),
            ActorKind.CHAT to Name("the cat", false),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "the sun",
                    "it",
                    listOf(
                        "rising",
                        "high in the sky",
                        "setting",
                        "down",
                    ),
                    "The sun rises, climbs high, then sets.",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "the clay pot",
                    "it",
                    listOf(
                        "whole",
                        "cracked",
                        "broken",
                    ),
                    "A broken pot doesn't mend itself.",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "the egg",
                    "it",
                    listOf(
                        "whole",
                        "cracked",
                        "hatched",
                    ),
                    "A hatched egg doesn't close up again.",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "the mango",
                    "it",
                    listOf(
                        "whole",
                        "bitten",
                        "eaten up",
                    ),
                    "A bitten mango doesn't grow back.",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "the mango tree",
                    "it",
                    listOf(
                        "laden with three mangoes",
                        "laden with two mangoes",
                        "laden with one mango",
                        "bare of mangoes",
                    ),
                    "A picked mango doesn't go back on the tree.",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "the basket",
                    "it",
                    listOf(
                        "empty",
                        "half full",
                        "full",
                    ),
                    "The basket fills up as the picking goes on.",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "the plant",
                    "it",
                    listOf(
                        "just sown",
                        "sprouting",
                        "in flower",
                    ),
                    "A plant grows; it doesn't shrink.",
                ),
            ThingKind.FEU to
                ThingWords(
                    "the fire",
                    "it",
                    listOf(
                        "not lit yet",
                        "blazing",
                        "down to embers",
                    ),
                    "Embers come after the flames.",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "the dish",
                    "it",
                    listOf(
                        "full",
                        "started",
                        "empty",
                    ),
                    "What's been eaten doesn't come back to the dish.",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "the kite",
                    "it",
                    listOf(
                        "in pieces",
                        "put together",
                        "in the sky",
                    ),
                    "You build a kite before you fly it.",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "the present",
                    "it",
                    listOf(
                        "wrapped",
                        "open",
                    ),
                    "An opened present doesn't wrap itself up again.",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "the ball",
                    "it",
                    listOf(
                        "pumped up",
                        "burst",
                    ),
                    "A burst ball doesn't pump itself back up.",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "the ice cream",
                    "it",
                    listOf(
                        "whole",
                        "melting",
                        "melted",
                    ),
                    "In the sun, ice cream melts; it doesn't freeze again.",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "the cloth",
                    "it",
                    listOf(
                        "uncut",
                        "cut",
                        "sewn",
                    ),
                    "The tailor cuts the cloth before sewing it.",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "the candle",
                    "it",
                    listOf(
                        "new",
                        "half melted",
                        "burnt down",
                    ),
                    "A candle gets shorter as it burns.",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "in the yard",
            Backdrop.MARCHE to "at the market",
            Backdrop.CHAMP to "in the field",
            Backdrop.RIVIERE to "by the river",
            Backdrop.BROUSSE to "in the bush",
            Backdrop.ECOLE to "at school",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "A funny day $it" },
            { "A story $it" },
            { "Today's tale $it" },
            { "An adventure $it" },
        )

    override val endings: List<String> =
        listOf(
            "And the griot says: “Krik!” — “Krak!”",
            "That's how the tale ends, and nobody told a lie.",
            "And everyone still laughs about it today.",
            "The tale is over: now it's your turn to tell one!",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("The sun climbs high in the sky."),
                    line("The sun begins to set."),
                    at { "Night falls $it." },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()} bumps the clay pot: it cracks." },
                    line("Crack! The pot breaks."),
                ),
            ThingKind.OEUF to
                listOf(
                    line("Tap tap: the egg cracks."),
                    line("A chick comes out of the egg!"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()} bites into the mango." },
                    by { "${it.name.capitalized()} eats the mango right down to the stone." },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()} picks a first mango." },
                    by { "${it.name.capitalized()} picks a second one." },
                    by { "${it.name.capitalized()} picks the last mango." },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()} puts some fruit in the basket." },
                    line("The basket is full!"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("A shoot pops out of the ground."),
                    line("The plant flowers."),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()} lights the fire." },
                    line("The fire is nothing but embers."),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()} tastes the dish." },
                    by { "${it.name.capitalized()} empties the dish." },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()} puts the kite together." },
                    line("The kite takes off!"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()} opens the present." },
                ),
            ThingKind.BALLON to
                listOf(
                    line("Pssss! The ball bursts."),
                ),
            ThingKind.GLACE to
                listOf(
                    line("The ice cream starts to melt."),
                    line("The ice cream has melted."),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()} cuts the cloth." },
                    by { "${it.name.capitalized()} sews the cloth." },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("The candle slowly melts."),
                    line("The candle goes out."),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()} is standing" },
            Pose.MARCHE to { "${it.name.capitalized()} is walking" },
            Pose.COURT to { "${it.name.capitalized()} is running" },
            Pose.ASSIS to { "${it.name.capitalized()} is sitting" },
            Pose.DORT to { "${it.name.capitalized()} is sleeping" },
            Pose.SAUTE to { "${it.name.capitalized()} is jumping" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_EN_A + TALES_EN_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "Once upon a time, $place, there lived ${hero.name} and ${friend.name}."

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun.capitalized()}: $high in picture $early, $low in picture $late. So picture $late comes first."

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "In picture $late, ${thing.noun} is still $low, but in picture $early, ${thing.pronoun}'s already $high!"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun.capitalized()} is $state"

    override fun sentences(parts: List<String>): String = parts.joinToString(". ", postfix = ".")
}
