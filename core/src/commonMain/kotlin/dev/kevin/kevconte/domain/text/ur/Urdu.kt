package dev.kevin.kevconte.domain.text.ur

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

/** L'ourdou. */
object Urdu : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("آوا", true),
            ActorKind.KOFI to Name("کوفی", false),
            ActorKind.MAMIE to Name("اجوآ دادی", true),
            ActorKind.MOUSSA to Name("موسیٰ چچا", false),
            ActorKind.CHEVRE to Name("بکری", true),
            ActorKind.POULE to Name("مرغی", true),
            ActorKind.CHIEN to Name("کتا", false),
            ActorKind.SINGE to Name("بندر", false),
            ActorKind.CHAT to Name("بلی", true),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "سورج",
                    "وہ",
                    listOf(
                        "نکل رہا",
                        "آسمان میں اونچا",
                        "ڈھل رہا",
                        "ڈوب چکا",
                    ),
                    "سورج نکلتا ہے، اوپر چڑھتا ہے، پھر ڈھل جاتا ہے۔",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "مٹکا",
                    "وہ",
                    listOf(
                        "ثابت",
                        "چٹخا ہوا",
                        "ٹوٹا ہوا",
                    ),
                    "ٹوٹا مٹکا خود بخود نہیں جڑتا۔",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "انڈا",
                    "وہ",
                    listOf(
                        "ثابت",
                        "چٹخا ہوا",
                        "پھوٹا ہوا",
                    ),
                    "پھوٹا ہوا انڈا دوبارہ بند نہیں ہوتا۔",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "آم",
                    "وہ",
                    listOf(
                        "ثابت",
                        "کترا ہوا",
                        "پورا کھایا ہوا",
                    ),
                    "کترا ہوا آم دوبارہ پورا نہیں ہوتا۔",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "آم کا درخت",
                    "وہ",
                    listOf(
                        "تین آموں سے لدا",
                        "دو آموں سے لدا",
                        "ایک آم سے لدا",
                        "بغیر آم کے",
                    ),
                    "توڑا ہوا آم درخت پر واپس نہیں لگتا۔",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "ٹوکری",
                    "وہ",
                    listOf(
                        "خالی",
                        "آدھی بھری",
                        "بھری ہوئی",
                    ),
                    "چنائی کے ساتھ ساتھ ٹوکری بھرتی جاتی ہے۔",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "پودا",
                    "وہ",
                    listOf(
                        "ابھی ابھی بویا ہوا",
                        "پھوٹا ہوا",
                        "پھولوں سے بھرا",
                    ),
                    "پودا بڑھتا ہے، چھوٹا نہیں ہوتا۔",
                ),
            ThingKind.FEU to
                ThingWords(
                    "آگ",
                    "وہ",
                    listOf(
                        "بن جلی",
                        "دہکتی ہوئی",
                        "انگاروں میں بدلی ہوئی",
                    ),
                    "انگارے شعلوں کے بعد آتے ہیں۔",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "تھالی",
                    "وہ",
                    listOf(
                        "بھری ہوئی",
                        "تھوڑی کھائی ہوئی",
                        "خالی",
                    ),
                    "جو کھا لیا، وہ تھالی میں واپس نہیں آتا۔",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "پتنگ",
                    "وہ",
                    listOf(
                        "ٹکڑوں میں",
                        "جڑی ہوئی",
                        "آسمان میں",
                    ),
                    "پتنگ پہلے جوڑی جاتی ہے، پھر اڑائی جاتی ہے۔",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "تحفہ",
                    "وہ",
                    listOf(
                        "بندھا ہوا",
                        "کھلا ہوا",
                    ),
                    "کھلا تحفہ خود بخود دوبارہ نہیں بندھتا۔",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "گیند",
                    "وہ",
                    listOf(
                        "ہوا سے بھری",
                        "پچکی ہوئی",
                    ),
                    "پچکی گیند میں خود بخود ہوا نہیں بھرتی۔",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "آئس کریم",
                    "وہ",
                    listOf(
                        "ثابت",
                        "پگھلتی ہوئی",
                        "پگھلی ہوئی",
                    ),
                    "دھوپ میں آئس کریم پگھلتی ہے؛ دوبارہ نہیں جمتی۔",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "کپڑا",
                    "وہ",
                    listOf(
                        "بغیر کٹا",
                        "کٹا ہوا",
                        "سلا ہوا",
                    ),
                    "درزی پہلے کپڑا کاٹتا ہے، پھر سیتا ہے۔",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "موم بتی",
                    "وہ",
                    listOf(
                        "نئی",
                        "آدھی پگھلی",
                        "پوری جلی ہوئی",
                    ),
                    "جلتے جلتے موم بتی چھوٹی ہوتی جاتی ہے۔",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "آنگن میں",
            Backdrop.MARCHE to "بازار میں",
            Backdrop.CHAMP to "کھیت میں",
            Backdrop.RIVIERE to "دریا کنارے",
            Backdrop.BROUSSE to "جنگل میں",
            Backdrop.ECOLE to "اسکول میں",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "$it ایک مزے دار دن" },
            { "$it ایک کہانی" },
            { "$it آج کی کہانی" },
            { "$it ایک مہم" },
        )

    override val endings: List<String> =
        listOf(
            "اور داستان گو کہتا ہے: “کرِک!” — “کرَیک!”",
            "کہانی یوں ختم ہوئی، اور کسی نے جھوٹ نہیں بولا۔",
            "اور سب آج تک اس پر ہنستے ہیں۔",
            "کہانی ختم: اب تمہاری باری ہے ایک کہانی سنانے کی!",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("سورج آسمان میں اونچا چڑھتا ہے۔"),
                    line("سورج ڈھلنے لگتا ہے۔"),
                    at { "$it رات ہو جاتی ہے۔" },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()} مٹکے سے ٹکرا${it.agree("تی", "تا")} ہے: مٹکا چٹخ جاتا ہے۔" },
                    line("تڑاخ! مٹکا ٹوٹ جاتا ہے۔"),
                ),
            ThingKind.OEUF to
                listOf(
                    line("ٹک ٹک: انڈا چٹخ جاتا ہے۔"),
                    line("انڈے سے ایک چوزہ نکلتا ہے!"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()} آم کتر${it.agree("تی", "تا")} ہے۔" },
                    by { "${it.name.capitalized()} آم کو گٹھلی تک کھا جا${it.agree("تی", "تا")} ہے۔" },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()} پہلا آم توڑ${it.agree("تی", "تا")} ہے۔" },
                    by { "${it.name.capitalized()} دوسرا آم توڑ${it.agree("تی", "تا")} ہے۔" },
                    by { "${it.name.capitalized()} آخری آم توڑ${it.agree("تی", "تا")} ہے۔" },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()} ٹوکری میں پھل رکھ${it.agree("تی", "تا")} ہے۔" },
                    line("ٹوکری بھر گئی!"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("زمین سے ایک کونپل نکلتی ہے۔"),
                    line("پودے پر پھول کھلتے ہیں۔"),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()} آگ جلا${it.agree("تی", "تا")} ہے۔" },
                    line("آگ اب بس انگارے رہ گئی ہے۔"),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()} تھالی کا کھانا چکھ${it.agree("تی", "تا")} ہے۔" },
                    by { "${it.name.capitalized()} تھالی صاف کر دی${it.agree("تی", "تا")} ہے۔" },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()} پتنگ جوڑ${it.agree("تی", "تا")} ہے۔" },
                    line("پتنگ اڑ چلی!"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()} تحفہ کھول${it.agree("تی", "تا")} ہے۔" },
                ),
            ThingKind.BALLON to
                listOf(
                    line("پھسسس! گیند پچک جاتی ہے۔"),
                ),
            ThingKind.GLACE to
                listOf(
                    line("آئس کریم پگھلنے لگتی ہے۔"),
                    line("آئس کریم پگھل گئی۔"),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()} کپڑا کاٹ${it.agree("تی", "تا")} ہے۔" },
                    by { "${it.name.capitalized()} کپڑا سی${it.agree("تی", "تا")} ہے۔" },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("موم بتی آہستہ آہستہ پگھلتی ہے۔"),
                    line("موم بتی بجھ جاتی ہے۔"),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()} کھڑ${it.agree("ی", "ا")} ہے" },
            Pose.MARCHE to { "${it.name.capitalized()} چل رہ${it.agree("ی", "ا")} ہے" },
            Pose.COURT to { "${it.name.capitalized()} دوڑ رہ${it.agree("ی", "ا")} ہے" },
            Pose.ASSIS to { "${it.name.capitalized()} بیٹھ${it.agree("ی", "ا")} ہے" },
            Pose.DORT to { "${it.name.capitalized()} سو رہ${it.agree("ی", "ا")} ہے" },
            Pose.SAUTE to { "${it.name.capitalized()} کود رہ${it.agree("ی", "ا")} ہے" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_UR_A + TALES_UR_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "ایک دفعہ کا ذکر ہے، $place ${hero.name} اور ${friend.name} رہتے تھے۔"

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun}: تصویر $early میں $high، تصویر $late میں $low۔ اس لیے تصویر $late پہلے آتی ہے۔"

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "تصویر $late میں ${thing.noun} ابھی بھی $low ہے، لیکن تصویر $early میں ${thing.pronoun} پہلے ہی $high ہے!"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun} $state ہے"

    override fun sentences(parts: List<String>): String = parts.joinToString("۔ ", postfix = "۔")
}
