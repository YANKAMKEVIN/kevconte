package dev.kevin.kevconte.domain.text.ar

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

/** L'arabe. */
object Arabic : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("آوا", true),
            ActorKind.KOFI to Name("كوفي", false),
            ActorKind.MAMIE to Name("الجدة أدجوا", true),
            ActorKind.MOUSSA to Name("العم موسى", false),
            ActorKind.CHEVRE to Name("العنزة", true),
            ActorKind.POULE to Name("الدجاجة", true),
            ActorKind.CHIEN to Name("الكلب", false),
            ActorKind.SINGE to Name("القرد", false),
            ActorKind.CHAT to Name("القطة", true),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "الشمس",
                    "هي",
                    listOf(
                        "تشرق",
                        "عالية في السماء",
                        "تغرب",
                        "غائبة",
                    ),
                    "تشرق الشمس، ثم ترتفع، ثم تغرب.",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "الجرّة",
                    "هي",
                    listOf(
                        "سليمة",
                        "مشقوقة",
                        "مكسورة",
                    ),
                    "الجرّة المكسورة لا تلتئم وحدها.",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "البيضة",
                    "هي",
                    listOf(
                        "سليمة",
                        "مشقوقة",
                        "مفقوسة",
                    ),
                    "البيضة المفقوسة لا تنغلق من جديد.",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "حبة المانجو",
                    "هي",
                    listOf(
                        "كاملة",
                        "مقضومة",
                        "مأكولة",
                    ),
                    "حبة المانجو المقضومة لا تنمو من جديد.",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "شجرة المانجو",
                    "هي",
                    listOf(
                        "محمّلة بثلاث حبات",
                        "محمّلة بحبتين",
                        "محمّلة بحبة واحدة",
                        "بلا ثمار",
                    ),
                    "حبة المانجو المقطوفة لا تعود إلى الشجرة.",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "السلة",
                    "هي",
                    listOf(
                        "فارغة",
                        "نصف ممتلئة",
                        "ممتلئة",
                    ),
                    "تمتلئ السلة شيئًا فشيئًا أثناء القطاف.",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "النبتة",
                    "هي",
                    listOf(
                        "مزروعة للتوّ",
                        "مبرعمة",
                        "مزهرة",
                    ),
                    "النبتة تكبر ولا تصغر.",
                ),
            ThingKind.FEU to
                ThingWords(
                    "النار",
                    "هي",
                    listOf(
                        "غير مشتعلة",
                        "متأجّجة",
                        "جمر فقط",
                    ),
                    "يأتي الجمر بعد اللهب.",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "الطبق",
                    "هو",
                    listOf(
                        "ممتلئ",
                        "مبدوء",
                        "فارغ",
                    ),
                    "ما يُؤكل لا يعود إلى الطبق.",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "الطائرة الورقية",
                    "هي",
                    listOf(
                        "مفكّكة",
                        "مركّبة",
                        "في السماء",
                    ),
                    "تُركَّب الطائرة الورقية قبل أن تطير.",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "الهدية",
                    "هي",
                    listOf(
                        "مغلّفة",
                        "مفتوحة",
                    ),
                    "الهدية المفتوحة لا تُغلَّف وحدها من جديد.",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "الكرة",
                    "هي",
                    listOf(
                        "منفوخة",
                        "مثقوبة",
                    ),
                    "الكرة المثقوبة لا تنتفخ وحدها.",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "الآيس كريم",
                    "هو",
                    listOf(
                        "متماسك",
                        "يذوب",
                        "ذائب",
                    ),
                    "الآيس كريم يذوب في الشمس ولا يتجمّد من جديد.",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "القماش",
                    "هو",
                    listOf(
                        "غير مقصوص",
                        "مقصوص",
                        "مخيط",
                    ),
                    "يقصّ الخيّاط القماش قبل أن يخيطه.",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "الشمعة",
                    "هي",
                    listOf(
                        "جديدة",
                        "ذائبة إلى النصف",
                        "محترقة تمامًا",
                    ),
                    "الشمعة تقصر كلما احترقت.",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "في الفناء",
            Backdrop.MARCHE to "في السوق",
            Backdrop.CHAMP to "في الحقل",
            Backdrop.RIVIERE to "عند النهر",
            Backdrop.BROUSSE to "في الأدغال",
            Backdrop.ECOLE to "في المدرسة",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "يوم طريف $it" },
            { "حكاية $it" },
            { "حكاية اليوم $it" },
            { "مغامرة $it" },
        )

    override val endings: List<String> =
        listOf(
            "ويختم الراوي: «كْريك!» — «كْراك!»",
            "هكذا انتهت الحكاية، ولم يكذب أحد.",
            "وما زال الجميع يضحكون منها حتى اليوم.",
            "انتهت الحكاية: والآن جاء دورك لتحكي واحدة!",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("ترتفع الشمس عاليًا في السماء."),
                    line("تبدأ الشمس بالغروب."),
                    at { "يحلّ الليل $it." },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()} ${it.agree("تصطدم", "يصطدم")} بالجرّة فتتشقّق." },
                    line("طَق! تنكسر الجرّة."),
                ),
            ThingKind.OEUF to
                listOf(
                    line("طق طق: تتشقّق البيضة."),
                    line("يخرج كتكوت من البيضة!"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()} ${it.agree("تقضم", "يقضم")} حبة المانجو." },
                    by { "${it.name.capitalized()} ${it.agree("تأكل", "يأكل")} حبة المانجو حتى النواة." },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()} ${it.agree("تقطف", "يقطف")} أول حبة مانجو." },
                    by { "${it.name.capitalized()} ${it.agree("تقطف", "يقطف")} الحبة الثانية." },
                    by { "${it.name.capitalized()} ${it.agree("تقطف", "يقطف")} آخر حبة مانجو." },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()} ${it.agree("تضع", "يضع")} الفاكهة في السلة." },
                    line("امتلأت السلة!"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("يخرج برعم من التراب."),
                    line("تُزهر النبتة."),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()} ${it.agree("تشعل", "يشعل")} النار." },
                    line("لم يبقَ من النار إلا الجمر."),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()} ${it.agree("تتذوّق", "يتذوّق")} الطبق." },
                    by { "${it.name.capitalized()} ${it.agree("تُفرغ", "يُفرغ")} الطبق." },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()} ${it.agree("تركّب", "يركّب")} الطائرة الورقية." },
                    line("تحلّق الطائرة الورقية!"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()} ${it.agree("تفتح", "يفتح")} الهدية." },
                ),
            ThingKind.BALLON to
                listOf(
                    line("بففف! تنفجر الكرة."),
                ),
            ThingKind.GLACE to
                listOf(
                    line("يبدأ الآيس كريم بالذوبان."),
                    line("ذاب الآيس كريم."),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()} ${it.agree("تقصّ", "يقصّ")} القماش." },
                    by { "${it.name.capitalized()} ${it.agree("تخيط", "يخيط")} القماش." },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("تذوب الشمعة ببطء."),
                    line("تنطفئ الشمعة."),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()} ${it.agree("واقفة", "واقف")}" },
            Pose.MARCHE to { "${it.name.capitalized()} ${it.agree("تمشي", "يمشي")}" },
            Pose.COURT to { "${it.name.capitalized()} ${it.agree("تركض", "يركض")}" },
            Pose.ASSIS to { "${it.name.capitalized()} ${it.agree("جالسة", "جالس")}" },
            Pose.DORT to { "${it.name.capitalized()} ${it.agree("نائمة", "نائم")}" },
            Pose.SAUTE to { "${it.name.capitalized()} ${it.agree("تقفز", "يقفز")}" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_AR_A + TALES_AR_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "كان يا ما كان، $place، ${hero.name} و${friend.name}."

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun}: $high في الصورة $early، و$low في الصورة $late. إذن تأتي الصورة $late أولًا."

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "في الصورة $late، ${thing.noun} $low حتى الآن، أما في الصورة $early ف${thing.pronoun} $high بالفعل!"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun} $state"

    override fun sentences(parts: List<String>): String = parts.joinToString(". ", postfix = ".")
}
