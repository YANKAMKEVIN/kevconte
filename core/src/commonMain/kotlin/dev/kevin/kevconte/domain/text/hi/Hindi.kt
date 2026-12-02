package dev.kevin.kevconte.domain.text.hi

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

/** L'hindi. */
object Hindi : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("आवा", true),
            ActorKind.KOFI to Name("कोफ़ी", false),
            ActorKind.MAMIE to Name("अजोआ दादी", true),
            ActorKind.MOUSSA to Name("मूसा चाचा", false),
            ActorKind.CHEVRE to Name("बकरी", true),
            ActorKind.POULE to Name("मुर्गी", true),
            ActorKind.CHIEN to Name("कुत्ता", false),
            ActorKind.SINGE to Name("बंदर", false),
            ActorKind.CHAT to Name("बिल्ली", true),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "सूरज",
                    "वह",
                    listOf(
                        "उग रहा",
                        "आसमान में ऊँचा",
                        "ढल रहा",
                        "डूब चुका",
                    ),
                    "सूरज उगता है, ऊपर चढ़ता है, फिर ढल जाता है।",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "मटका",
                    "वह",
                    listOf(
                        "साबुत",
                        "चटका हुआ",
                        "टूटा हुआ",
                    ),
                    "टूटा मटका अपने आप नहीं जुड़ता।",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "अंडा",
                    "वह",
                    listOf(
                        "साबुत",
                        "चटका हुआ",
                        "फूटा हुआ",
                    ),
                    "फूटा हुआ अंडा फिर से बंद नहीं होता।",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "आम",
                    "वह",
                    listOf(
                        "साबुत",
                        "कुतरा हुआ",
                        "पूरा खाया हुआ",
                    ),
                    "कुतरा हुआ आम फिर से पूरा नहीं होता।",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "आम का पेड़",
                    "वह",
                    listOf(
                        "तीन आमों से लदा",
                        "दो आमों से लदा",
                        "एक आम से लदा",
                        "बिना आम के",
                    ),
                    "तोड़ा हुआ आम पेड़ पर वापस नहीं लगता।",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "टोकरी",
                    "वह",
                    listOf(
                        "खाली",
                        "आधी भरी",
                        "भरी हुई",
                    ),
                    "तुड़ाई के साथ-साथ टोकरी भरती जाती है।",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "पौधा",
                    "वह",
                    listOf(
                        "अभी-अभी बोया हुआ",
                        "अंकुरित",
                        "फूलों से भरा",
                    ),
                    "पौधा बढ़ता है, छोटा नहीं होता।",
                ),
            ThingKind.FEU to
                ThingWords(
                    "आग",
                    "वह",
                    listOf(
                        "अनजली",
                        "धधकती हुई",
                        "अंगारों में बदली हुई",
                    ),
                    "अंगारे लपटों के बाद आते हैं।",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "थाली",
                    "वह",
                    listOf(
                        "भरी हुई",
                        "थोड़ी खाई हुई",
                        "खाली",
                    ),
                    "जो खा लिया, वह थाली में वापस नहीं आता।",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "पतंग",
                    "वह",
                    listOf(
                        "टुकड़ों में",
                        "जुड़ी हुई",
                        "आसमान में",
                    ),
                    "पतंग पहले जोड़ी जाती है, फिर उड़ाई जाती है।",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "तोहफ़ा",
                    "वह",
                    listOf(
                        "बँधा हुआ",
                        "खुला हुआ",
                    ),
                    "खुला तोहफ़ा अपने आप दोबारा नहीं बँधता।",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "गेंद",
                    "वह",
                    listOf(
                        "हवा से भरी",
                        "पिचकी हुई",
                    ),
                    "पिचकी गेंद में अपने आप हवा नहीं भरती।",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "आइसक्रीम",
                    "वह",
                    listOf(
                        "साबुत",
                        "पिघलती हुई",
                        "पिघली हुई",
                    ),
                    "धूप में आइसक्रीम पिघलती है; फिर से नहीं जमती।",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "कपड़ा",
                    "वह",
                    listOf(
                        "बिना कटा",
                        "कटा हुआ",
                        "सिला हुआ",
                    ),
                    "दर्ज़ी पहले कपड़ा काटता है, फिर सिलता है।",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "मोमबत्ती",
                    "वह",
                    listOf(
                        "नई",
                        "आधी पिघली",
                        "पूरी जली हुई",
                    ),
                    "जलते-जलते मोमबत्ती छोटी होती जाती है।",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "आँगन में",
            Backdrop.MARCHE to "बाज़ार में",
            Backdrop.CHAMP to "खेत में",
            Backdrop.RIVIERE to "नदी किनारे",
            Backdrop.BROUSSE to "जंगल में",
            Backdrop.ECOLE to "स्कूल में",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "$it एक मज़ेदार दिन" },
            { "$it एक कहानी" },
            { "$it आज की कहानी" },
            { "$it एक रोमांच" },
        )

    override val endings: List<String> =
        listOf(
            "और किस्सागो कहता है: “क्रिक!” — “क्रैक!”",
            "कहानी ऐसे ख़त्म हुई, और किसी ने झूठ नहीं बोला।",
            "और सब आज तक इस पर हँसते हैं।",
            "कहानी ख़त्म: अब तुम्हारी बारी है एक कहानी सुनाने की!",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("सूरज आसमान में ऊँचा चढ़ता है।"),
                    line("सूरज ढलने लगता है।"),
                    at { "$it रात हो जाती है।" },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()} मटके से टकरा${it.agree("ती", "ता")} है: मटका चटक जाता है।" },
                    line("तड़ाक! मटका टूट जाता है।"),
                ),
            ThingKind.OEUF to
                listOf(
                    line("ठक-ठक: अंडा चटक जाता है।"),
                    line("अंडे से एक चूज़ा निकलता है!"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()} आम कुतर${it.agree("ती", "ता")} है।" },
                    by { "${it.name.capitalized()} आम को गुठली तक खा जा${it.agree("ती", "ता")} है।" },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()} पहला आम तोड़${it.agree("ती", "ता")} है।" },
                    by { "${it.name.capitalized()} दूसरा आम तोड़${it.agree("ती", "ता")} है।" },
                    by { "${it.name.capitalized()} आख़िरी आम तोड़${it.agree("ती", "ता")} है।" },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()} टोकरी में फल रख${it.agree("ती", "ता")} है।" },
                    line("टोकरी भर गई!"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("ज़मीन से एक अंकुर निकलता है।"),
                    line("पौधे पर फूल खिलते हैं।"),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()} आग जला${it.agree("ती", "ता")} है।" },
                    line("आग अब बस अंगारे रह गई है।"),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()} थाली का खाना चख${it.agree("ती", "ता")} है।" },
                    by { "${it.name.capitalized()} थाली साफ़ कर दे${it.agree("ती", "ता")} है।" },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()} पतंग जोड़${it.agree("ती", "ता")} है।" },
                    line("पतंग उड़ चली!"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()} तोहफ़ा खोल${it.agree("ती", "ता")} है।" },
                ),
            ThingKind.BALLON to
                listOf(
                    line("फुस्स! गेंद पिचक जाती है।"),
                ),
            ThingKind.GLACE to
                listOf(
                    line("आइसक्रीम पिघलने लगती है।"),
                    line("आइसक्रीम पिघल गई।"),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()} कपड़ा काट${it.agree("ती", "ता")} है।" },
                    by { "${it.name.capitalized()} कपड़ा सिल${it.agree("ती", "ता")} है।" },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("मोमबत्ती धीरे-धीरे पिघलती है।"),
                    line("मोमबत्ती बुझ जाती है।"),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()} खड़${it.agree("ी", "ा")} है" },
            Pose.MARCHE to { "${it.name.capitalized()} चल रह${it.agree("ी", "ा")} है" },
            Pose.COURT to { "${it.name.capitalized()} दौड़ रह${it.agree("ी", "ा")} है" },
            Pose.ASSIS to { "${it.name.capitalized()} बैठ${it.agree("ी", "ा")} है" },
            Pose.DORT to { "${it.name.capitalized()} सो रह${it.agree("ी", "ा")} है" },
            Pose.SAUTE to { "${it.name.capitalized()} कूद रह${it.agree("ी", "ा")} है" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_HI_A + TALES_HI_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "एक बार की बात है, $place ${hero.name} और ${friend.name} रहते थे।"

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun}: चित्र $early में $high, चित्र $late में $low। इसलिए चित्र $late पहले आता है।"

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "चित्र $late में ${thing.noun} अभी भी $low है, लेकिन चित्र $early में ${thing.pronoun} पहले ही $high है!"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun} $state है"

    override fun sentences(parts: List<String>): String = parts.joinToString("। ", postfix = "।")
}
