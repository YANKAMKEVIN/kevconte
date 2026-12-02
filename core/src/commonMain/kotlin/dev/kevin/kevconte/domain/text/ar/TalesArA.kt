package dev.kevin.kevconte.domain.text.ar

import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.TaleId.ANNIVERSAIRE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.BALLON_PIMENT
import dev.kevin.kevconte.domain.model.TaleId.BEIGNETS_ANNIVERSAIRE
import dev.kevin.kevconte.domain.model.TaleId.BOUBOU_ENVERS
import dev.kevin.kevconte.domain.model.TaleId.BOUGIE_TAILLEUR
import dev.kevin.kevconte.domain.model.TaleId.CAMP_BORD_EAU
import dev.kevin.kevconte.domain.model.TaleId.CANARI_AWA
import dev.kevin.kevconte.domain.model.TaleId.CANARI_CLIENT
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_COUR
import dev.kevin.kevconte.domain.model.TaleId.CERF_VOLANT_MARCHE
import dev.kevin.kevconte.domain.model.TaleId.CHEVRE_CANARI
import dev.kevin.kevconte.domain.model.TaleId.CHIEN_CUEILLEUR
import dev.kevin.kevconte.domain.model.TaleId.CUEILLETTE_VOLANTE
import dev.kevin.kevconte.domain.model.TaleId.FEU_VEILLEE
import dev.kevin.kevconte.domain.model.TaleId.FLEUR_KOFI
import dev.kevin.kevconte.domain.model.TaleId.GLACE_BEIGNETS
import dev.kevin.kevconte.domain.model.TaleId.GLACE_KOFI
import dev.kevin.kevconte.domain.model.TaleId.JOURNEE_AWA
import dev.kevin.kevconte.domain.model.TaleId.MAIS_KOFI
import dev.kevin.kevconte.domain.model.TaleId.MANGUE_SINGE
import dev.kevin.kevconte.domain.model.TaleId.NID_MAMIE
import dev.kevin.kevconte.domain.model.TaleId.PANIER_MANGUES
import dev.kevin.kevconte.domain.model.TaleId.PIQUE_NIQUE
import dev.kevin.kevconte.domain.model.TaleId.POISSONS_TONTON
import dev.kevin.kevconte.domain.model.TaleId.POT_FLEURS
import dev.kevin.kevconte.domain.model.TaleId.POULE_POUSSES
import dev.kevin.kevconte.domain.model.TaleId.POUSSIN_PRESSE
import dev.kevin.kevconte.domain.model.TaleId.RIZ_TONTON
import dev.kevin.kevconte.domain.model.TaleId.SIESTE_MOUSSA
import dev.kevin.kevconte.domain.model.TaleId.SINGE_IMITATEUR
import dev.kevin.kevconte.domain.text.TaleText
import dev.kevin.kevconte.domain.text.tale

/** Les contes des veillées 1 à 3, en arabe. */
internal val TALES_AR_A: Map<TaleId, TaleText> =
    mapOf(
        JOURNEE_AWA to
            tale(
                "يوم آوا",
                "تشرق الشمس: تفتح آوا عينيها على وسعهما.",
                "عند الظهر، تلعب آوا بالكرة مع الكلب.",
                "في المساء، ينام الكلب… على قدمَي آوا!",
            ),
        GLACE_KOFI to
            tale(
                "آيس كريم كوفي",
                "يشتري كوفي آيس كريم بنكهة الكركديه.",
                "الجو حارّ جدًا حتى إنه يسيل على أصابعه.",
                "لم يبقَ إلا بركة وردية صغيرة… وقطة في غاية السعادة.",
            ),
        SIESTE_MOUSSA to
            tale(
                "قيلولة العم موسى",
                "عند الفجر، يجلس العم موسى ليأخذ قيلولة قصيرة.",
                "عند الظهر، يغمض عينًا، ثم الأخرى.",
                "في المساء، ما زال يشخر.",
                "يحلّ الليل: يستيقظ ويقول «صباح الخير!»",
            ),
        CHEVRE_CANARI to
            tale(
                "العنزة والجرّة",
                "في الصباح، تضع الجدة جرّتها المليئة بالماء البارد.",
                "عند الظهر، تقترب العنزة بعين طمّاعة.",
                "بُم! نطحة بالقرن: تتشقّق الجرّة.",
                "طَق! تنكسر الجرّة… وتشرب العنزة البركة.",
            ),
        POUSSIN_PRESSE to
            tale(
                "الكتكوت المستعجل",
                "مع طلوع النهار، تحضن الدجاجة بيضتها.",
                "عند الظهر، تذهب لتشرب قليلًا.",
                "طق طق! تتشقّق البيضة من تلقاء نفسها.",
                "يخرج الكتكوت… ويتبع الكلب ظانًّا أنه أمّه!",
            ),
        PANIER_MANGUES to
            tale(
                "سلة المانجو",
                "في الصباح، يتسلّق كوفي شجرة المانجو.",
                "تسقط حبة مانجو في السلة تمامًا.",
                "ثم اثنتان، ثم ثلاث: امتلأت السلة!",
                "في المساء، ما زال كوفي فوق الشجرة: إنه لا يعرف كيف ينزل!",
            ),
        CERF_VOLANT_COUR to
            tale(
                "الطائرة الورقية",
                "في الصباح، يفرد كوفي قطع طائرته الورقية.",
                "تساعده آوا على تركيبها.",
                "عند الظهر، تحملها الريح إلى السماء!",
                "في المساء، ما زالت تطير: لا أحد يريد العودة إلى البيت.",
            ),
        BEIGNETS_ANNIVERSAIRE to
            tale(
                "زلابية عيد الميلاد",
                "إنه عيد ميلاد آوا: هدية تنتظرها.",
                "تفتح آوا هديتها: خرز بكل الألوان!",
                "يتذوّق الجميع الزلابية.",
                "يُنهي الكلب الطبق… ويلعق أصابع كوفي.",
            ),
        FLEUR_KOFI to
            tale(
                "زهرة كوفي",
                "يزرع كوفي بذرة، ثم يركض ليلعب بالكرة.",
                "يخرج برعم من التراب!",
                "بففف! تقع الكرة على شوكة.",
                "لا بأس: أما الزهرة فرائعة الجمال.",
            ),
        FEU_VEILLEE to
            tale(
                "نار السهرة",
                "في المساء، يكوّم العم موسى الحطب.",
                "يحلّ الليل: الجميع ينتظرون الحكاية.",
                "تشتعل النار: حان وقت الحكايات!",
                "لم يبقَ إلا الجمر: الجميع نائمون، إلا العم الذي ما زال يحكي.",
            ),
        BOUBOU_ENVERS to
            tale(
                "الجلباب المقلوب",
                "في الصباح، يحمل العم موسى قطعة قماش جميلة إلى الجدة الخيّاطة.",
                "عند الظهر، تبحث الجدة عن مقصّها… وهو فوق رأسها.",
                "قص، قص: القماش مقصوص.",
                "حين يحلّ المساء، تخيط بلا توقّف.",
                "يلبس العم موسى جلبابه… مقلوبًا!",
            ),
        MANGUE_SINGE to
            tale(
                "مانجو القرد",
                "يشتري كوفي أجمل حبة مانجو في السوق.",
                "يقضم منها قضمة كبيرة. يمّ!",
                "تميل الشمس: يضع كوفي المانجو ليربط حذاءه.",
                "ينتهز القرد الفرصة: يلتهمها كلها!",
                "في الليل، يتألّم القرد من بطنه… والآن دور كوفي ليضحك.",
            ),
        BALLON_PIMENT to
            tale(
                "الكرة والفلفل الحار",
                "تربح آوا كرة وآيس كريم في السحب.",
                "يبدأ الآيس كريم بالسيلان.",
                "بففف! تتدحرج الكرة على كومة فلفل حار… وتنفجر.",
                "وبينما تبكي آوا، يذوب الآيس كريم تمامًا.",
                "في المساء، يهديها كوفي… حبة فلفل حار. فتنفجر ضاحكة.",
            ),
        RIZ_TONTON to
            tale(
                "أرز العم",
                "عند الظهر، تقدّم الجدة طبقًا كبيرًا من الأرز باللحم.",
                "يأكل كوفي وآوا بشهية كبيرة.",
                "في المساء، تحتفظ الجدة بالباقي للعم موسى.",
                "لكن القطة سبقته إليه!",
                "في الليل، يحلم العم موسى بالأرز… بجانب قطة شبعانة.",
            ),
        NID_MAMIE to
            tale(
                "عشّ الجدة",
                "تُحضر آوا من السوق بيضة وهدية للجدة.",
                "تفتح الجدة الهدية: عشّ صغير من القش!",
                "تضع فيه البيضة. طق… طق…",
                "يخرج كتكوت من العش!",
                "في المساء، يتبع الكتكوت الجدة في كل مكان: يظنّها أمّه.",
            ),
        BOUGIE_TAILLEUR to
            tale(
                "شمعة الخيّاط",
                "في الليل، يشعل العم موسى شمعة جديدة ليخيط.",
                "يقصّ ثوب العيد.",
                "ذابت الشمعة إلى النصف.",
                "يخيط الزر الأخير.",
                "تنطفئ الشمعة: لقد خاط الكُمّ… في سرواله!",
            ),
        CERF_VOLANT_MARCHE to
            tale(
                "طائرة السوق الورقية",
                "عند الفجر، يشتري كوفي أعوادًا وورقًا.",
                "يركّب هو وآوا الطائرة الورقية.",
                "عند الظهر، تهبّ الريح أخيرًا.",
                "تنطلق الطائرة الورقية فوق البسطات!",
                "في المساء، ما زالت هناك في الأعلى: علق الخيط بهوائي.",
            ),
        GLACE_BEIGNETS to
            tale(
                "الآيس كريم والزلابية",
                "تشتري الجدة آيس كريم لآوا وزلابية لكوفي.",
                "يقضم كوفي أول قطعة زلابية.",
                "تتكلم آوا وتتكلم… ويذوب الآيس كريم.",
                "أنهى كوفي كل الزلابية.",
                "ذاب الآيس كريم: الكلب هو من يلعق البركة.",
            ),
        CANARI_CLIENT to
            tale(
                "جرّة الزبون",
                "عند الفجر، ترتّب الجدة جرارها في السوق.",
                "عند الظهر، يتردّد زبون طويلًا.",
                "ينقر على الجرّة: فتتشقّق!",
                "في المساء، يعود ليعتذر.",
                "وهو ينحني انحناءة عميقة، يُسقطها. طَق!",
            ),
        CHIEN_CUEILLEUR to
            tale(
                "الكلب القاطف",
                "تريد آوا أن تملأ سلتها بالمانجو للسوق.",
                "تسقط حبة مانجو… على رأس الكلب.",
                "يحملها الكلب إلى السلة!",
                "تهزّ آوا الشجرة: تتدحرج حبة أخرى.",
                "فهم الكلب اللعبة: امتلأت السلة!",
            ),
        POULE_POUSSES to
            tale(
                "الدجاجة والبراعم",
                "تزرع الجدة بذورها؛ والدجاجة تحضن بيضتها بجانبها تمامًا.",
                "تخرج البراعم من التراب.",
                "تتشقّق بيضة الدجاجة.",
                "يخرج كتكوت… ويتّجه مباشرة نحو البراعم!",
                "فات الأوان: الأزهار صارت عالية جدًا.",
            ),
        POISSONS_TONTON to
            tale(
                "سمك العم",
                "يُحضر العم موسى طبقًا مليئًا بالسمك.",
                "يشعل كوفي النار ليشويه.",
                "تغرب الشمس؛ وتصل الرائحة الطيبة حتى القرية.",
                "يأكل الجميع بنهم.",
                "لم يبقَ إلا الجمر والحسك: القطة غاضبة.",
            ),
        CUEILLETTE_VOLANTE to
            tale(
                "القطاف الطائر",
                "يصنع كوفي طائرة ورقية تحت شجرة المانجو.",
                "ها هي جاهزة!",
                "تطير…",
                "…وتُسقط في طريقها حبة مانجو!",
                "ثم أخرى: لقد اخترع كوفي للتوّ القطاف الطائر.",
            ),
        PIQUE_NIQUE to
            tale(
                "النزهة",
                "تتنزّه آوا وكوفي على ضفّة النهر.",
                "آيس كريم آوا يسيل منذ الآن.",
                "تسقط الكرة بين القصب: مثقوبة!",
                "تغرب الشمس فوق الماء.",
                "ذاب الآيس كريم: الأسماك تحتفل.",
            ),
        ANNIVERSAIRE_KOFI to
            tale(
                "عيد ميلاد كوفي",
                "مساء عيد ميلاده، ينتظر كوفي أصدقاءه.",
                "يفتح هديته: طبل!",
                "تذوب شمعة الكعكة أثناء الأغاني.",
                "يتذوّق الجميع الكعكة.",
                "طبق فارغ وشمعة مطفأة: العنزة أكلت آخر قطعة.",
            ),
        CANARI_AWA to
            tale(
                "جرّة آوا",
                "عند الفجر، تذهب آوا لتجلب الماء من النهر.",
                "عند الظهر، تملأ جرّتها وهي تغنّي.",
                "تتعثّر بجذر: تتشقّق الجرّة.",
                "في المساء، تعود إلى البيت ببطء… ببطء شديد.",
                "حين تصل، تضع الجرّة… طَق! تضحك الجدة حتى تدمع عيناها.",
            ),
        MAIS_KOFI to
            tale(
                "ذرة كوفي",
                "يزرع كوفي الذرة.",
                "تخرج البراعم.",
                "تُزهر النباتات.",
                "تساعده الدجاجة في الحصاد… فتنقر نصفه.",
                "السلة ممتلئة رغم ذلك: يعود كوفي فخورًا كالملك.",
            ),
        SINGE_IMITATEUR to
            tale(
                "القرد المقلّد",
                "يراقب القرد آوا وهي تمسك حبة مانجو.",
                "تقضم آوا حبة المانجو.",
                "يقطف القرد حبة مانجو ليفعل مثلها.",
                "أنهت آوا حبتها.",
                "يقطف القرد حبة أخرى… ويهديها إليها!",
            ),
        CAMP_BORD_EAU to
            tale(
                "مخيّم على ضفّة الماء",
                "في المساء، يخيّم الأطفال على ضفّة النهر.",
                "يشعل العم موسى النار.",
                "يحلّ الليل: حان وقت الحكايات.",
                "يتقاسم الجميع الفول السوداني المحمّص.",
                "جمر وطبق فارغ: الكلب يشخر وبطنه مستدير.",
            ),
        POT_FLEURS to
            tale(
                "أصيص الزهور",
                "تُحضّر الجدة ثوبًا للعيد على ضفّة الماء.",
                "تقصّ القماش.",
                "يصدم كوفي الجرّة بمجدافه: تشقّقت!",
                "خِيط الثوب.",
                "تنكسر الجرّة: تصنع منها الجدة… أصيصًا للزهور.",
            ),
    )
