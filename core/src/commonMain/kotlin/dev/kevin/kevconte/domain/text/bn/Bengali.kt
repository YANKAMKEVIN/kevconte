package dev.kevin.kevconte.domain.text.bn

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

/** Le bengali. */
object Bengali : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("আওয়া", true),
            ActorKind.KOFI to Name("কোফি", false),
            ActorKind.MAMIE to Name("আজোয়া দাদি", true),
            ActorKind.MOUSSA to Name("মুসা চাচা", false),
            ActorKind.CHEVRE to Name("ছাগলটা", true),
            ActorKind.POULE to Name("মুরগিটা", true),
            ActorKind.CHIEN to Name("কুকুরটা", false),
            ActorKind.SINGE to Name("বানরটা", false),
            ActorKind.CHAT to Name("বিড়ালটা", false),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "সূর্য",
                    "সে",
                    listOf(
                        "উঠছে",
                        "আকাশে অনেক উঁচুতে",
                        "ডুবছে",
                        "ডুবে গেছে",
                    ),
                    "সূর্য ওঠে, ওপরে চড়ে, তারপর ডোবে।",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "কলসি",
                    "সেটা",
                    listOf(
                        "আস্ত",
                        "চিড় ধরা",
                        "ভাঙা",
                    ),
                    "ভাঙা কলসি নিজে নিজে জোড়া লাগে না।",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "ডিম",
                    "সেটা",
                    listOf(
                        "আস্ত",
                        "ফাটা",
                        "ফুটে যাওয়া",
                    ),
                    "ফুটে যাওয়া ডিম আর বন্ধ হয় না।",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "আম",
                    "সেটা",
                    listOf(
                        "আস্ত",
                        "কামড়ানো",
                        "খাওয়া শেষ",
                    ),
                    "কামড়ানো আম আর আগের মতো হয় না।",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "আমগাছ",
                    "সেটা",
                    listOf(
                        "তিনটে আমে ভরা",
                        "দুটো আমে ভরা",
                        "একটা আমে ভরা",
                        "আমশূন্য",
                    ),
                    "পাড়া আম আর গাছে ফিরে যায় না।",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "ঝুড়ি",
                    "সেটা",
                    listOf(
                        "খালি",
                        "অর্ধেক ভরা",
                        "ভরা",
                    ),
                    "ফল পাড়ার সঙ্গে সঙ্গে ঝুড়ি ভরতে থাকে।",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "চারাগাছ",
                    "সেটা",
                    listOf(
                        "সদ্য বোনা",
                        "অঙ্কুরিত",
                        "ফুলে ভরা",
                    ),
                    "গাছ বড় হয়, ছোট হয় না।",
                ),
            ThingKind.FEU to
                ThingWords(
                    "আগুন",
                    "সেটা",
                    listOf(
                        "না-জ্বালানো",
                        "দাউদাউ করে জ্বলছে",
                        "শুধু অঙ্গার",
                    ),
                    "শিখার পরেই আসে অঙ্গার।",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "থালা",
                    "সেটা",
                    listOf(
                        "ভরা",
                        "খানিক খাওয়া",
                        "খালি",
                    ),
                    "যা খাওয়া হয়ে গেছে, তা থালায় ফেরে না।",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "ঘুড়ি",
                    "সেটা",
                    listOf(
                        "টুকরো টুকরো",
                        "জোড়া লাগানো",
                        "আকাশে",
                    ),
                    "ঘুড়ি আগে জোড়া লাগাতে হয়, তারপর ওড়াতে হয়।",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "উপহার",
                    "সেটা",
                    listOf(
                        "মোড়ানো",
                        "খোলা",
                    ),
                    "খোলা উপহার নিজে নিজে আবার মোড়ানো হয় না।",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "বল",
                    "সেটা",
                    listOf(
                        "ফোলানো",
                        "ফুটো",
                    ),
                    "ফুটো বল নিজে নিজে আবার ফোলে না।",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "আইসক্রিম",
                    "সেটা",
                    listOf(
                        "আস্ত",
                        "গলছে",
                        "গলে গেছে",
                    ),
                    "রোদে আইসক্রিম গলে যায়; আর জমে না।",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "কাপড়",
                    "সেটা",
                    listOf(
                        "না-কাটা",
                        "কাটা",
                        "সেলাই করা",
                    ),
                    "দর্জি আগে কাপড় কাটেন, তারপর সেলাই করেন।",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "মোমবাতি",
                    "সেটা",
                    listOf(
                        "নতুন",
                        "অর্ধেক গলা",
                        "পুরো পোড়া",
                    ),
                    "জ্বলতে জ্বলতে মোমবাতি ছোট হয়ে যায়।",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "উঠোনে",
            Backdrop.MARCHE to "বাজারে",
            Backdrop.CHAMP to "মাঠে",
            Backdrop.RIVIERE to "নদীর পাড়ে",
            Backdrop.BROUSSE to "জঙ্গলে",
            Backdrop.ECOLE to "স্কুলে",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "$it এক মজার দিন" },
            { "$it একটি গল্প" },
            { "$it আজকের গল্প" },
            { "$it এক অভিযান" },
        )

    override val endings: List<String> =
        listOf(
            "আর কথক শেষে বলেন: “ক্রিক!” — “ক্র্যাক!”",
            "এভাবেই গল্প শেষ হলো, আর কেউ মিথ্যে বলেনি।",
            "আর সবাই আজও এ নিয়ে হাসে।",
            "গল্প শেষ: এবার তোমার পালা একটা গল্প বলার!",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("সূর্য আকাশে অনেক উঁচুতে ওঠে।"),
                    line("সূর্য ডুবতে শুরু করে।"),
                    at { "$it রাত নামে।" },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()} কলসিতে ধাক্কা খায়: কলসিতে চিড় ধরে।" },
                    line("ঠাস! কলসি ভেঙে যায়।"),
                ),
            ThingKind.OEUF to
                listOf(
                    line("টুক টুক: ডিম ফেটে যায়।"),
                    line("ডিম থেকে একটা ছানা বেরিয়ে আসে!"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()} আমে কামড় দেয়।" },
                    by { "${it.name.capitalized()} আঁটি পর্যন্ত আম খেয়ে ফেলে।" },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()} প্রথম আমটা পাড়ে।" },
                    by { "${it.name.capitalized()} দ্বিতীয় আমটা পাড়ে।" },
                    by { "${it.name.capitalized()} শেষ আমটা পাড়ে।" },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()} ঝুড়িতে ফল রাখে।" },
                    line("ঝুড়ি ভরে গেছে!"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("মাটি ফুঁড়ে একটা অঙ্কুর বেরোয়।"),
                    line("গাছে ফুল ফোটে।"),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()} আগুন জ্বালায়।" },
                    line("আগুন এখন শুধুই অঙ্গার।"),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()} থালার খাবার চেখে দেখে।" },
                    by { "${it.name.capitalized()} থালা খালি করে ফেলে।" },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()} ঘুড়ি জোড়া লাগায়।" },
                    line("ঘুড়ি উড়ে গেল!"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()} উপহার খোলে।" },
                ),
            ThingKind.BALLON to
                listOf(
                    line("ফুসস! বল ফুটো হয়ে যায়।"),
                ),
            ThingKind.GLACE to
                listOf(
                    line("আইসক্রিম গলতে শুরু করে।"),
                    line("আইসক্রিম গলে গেছে।"),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()} কাপড় কাটে।" },
                    by { "${it.name.capitalized()} কাপড় সেলাই করে।" },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("মোমবাতি ধীরে ধীরে গলে।"),
                    line("মোমবাতি নিভে যায়।"),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()} দাঁড়িয়ে আছে" },
            Pose.MARCHE to { "${it.name.capitalized()} হাঁটছে" },
            Pose.COURT to { "${it.name.capitalized()} দৌড়াচ্ছে" },
            Pose.ASSIS to { "${it.name.capitalized()} বসে আছে" },
            Pose.DORT to { "${it.name.capitalized()} ঘুমোচ্ছে" },
            Pose.SAUTE to { "${it.name.capitalized()} লাফাচ্ছে" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_BN_A + TALES_BN_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "অনেক দিন আগে, $place ছিল ${hero.name} আর ${friend.name}।"

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun}: ছবি $early-এ $high, ছবি $late-এ $low। তাই ছবি $late আগে আসে।"

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "ছবি $late-এ ${thing.noun} এখনো $low, কিন্তু ছবি $early-এ ${thing.pronoun} এর মধ্যেই $high!"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun} $state"

    override fun sentences(parts: List<String>): String = parts.joinToString("। ", postfix = "।")
}
