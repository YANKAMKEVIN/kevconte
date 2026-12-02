package dev.kevin.kevconte.domain.text.ru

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

/** Le russe. */
object Russian : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("Ава", true),
            ActorKind.KOFI to Name("Кофи", false),
            ActorKind.MAMIE to Name("бабушка Аджоа", true),
            ActorKind.MOUSSA to Name("дядя Муса", false),
            ActorKind.CHEVRE to Name("коза", true),
            ActorKind.POULE to Name("курица", true),
            ActorKind.CHIEN to Name("пёс", false),
            ActorKind.SINGE to Name("обезьянка", true),
            ActorKind.CHAT to Name("кот", false),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "солнце",
                    "оно",
                    listOf(
                        "только встаёт",
                        "высоко в небе",
                        "садится",
                        "село",
                    ),
                    "Солнце встаёт, поднимается, а потом садится.",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "кувшин",
                    "он",
                    listOf(
                        "целый",
                        "треснул",
                        "разбит",
                    ),
                    "Разбитый кувшин сам не склеится.",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "яйцо",
                    "оно",
                    listOf(
                        "целое",
                        "треснуло",
                        "пустое",
                    ),
                    "Цыплёнок обратно в скорлупу не залезет.",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "манго",
                    "оно",
                    listOf(
                        "целое",
                        "надкусано",
                        "съедено",
                    ),
                    "Надкусанное манго не вырастет обратно.",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "манговое дерево",
                    "оно",
                    listOf(
                        "с тремя плодами",
                        "с двумя плодами",
                        "с одним плодом",
                        "без плодов",
                    ),
                    "Сорванный плод не вернётся на дерево.",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "корзина",
                    "она",
                    listOf(
                        "пустая",
                        "полная наполовину",
                        "полная",
                    ),
                    "Корзина наполняется, пока идёт сбор.",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "растение",
                    "оно",
                    listOf(
                        "только что посажено",
                        "с ростком",
                        "в цвету",
                    ),
                    "Растение растёт, а не уменьшается.",
                ),
            ThingKind.FEU to
                ThingWords(
                    "костёр",
                    "он",
                    listOf(
                        "не разожжён",
                        "пылает",
                        "догорел до углей",
                    ),
                    "Угли бывают после пламени.",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "блюдо",
                    "оно",
                    listOf(
                        "полное",
                        "початое",
                        "пустое",
                    ),
                    "Съеденное на блюдо не вернётся.",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "змей",
                    "он",
                    listOf(
                        "разобран",
                        "собран",
                        "в небе",
                    ),
                    "Змея сначала собирают, а потом запускают.",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "подарок",
                    "он",
                    listOf(
                        "запакован",
                        "открыт",
                    ),
                    "Открытый подарок сам не запакуется.",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "мяч",
                    "он",
                    listOf(
                        "надут",
                        "лопнул",
                    ),
                    "Лопнувший мяч сам не надуется.",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "мороженое",
                    "оно",
                    listOf(
                        "целое",
                        "тает",
                        "растаяло",
                    ),
                    "На солнце мороженое тает и снова не замерзает.",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "ткань",
                    "она",
                    listOf(
                        "не раскроена",
                        "раскроена",
                        "сшита",
                    ),
                    "Портной сначала кроит ткань, а потом шьёт.",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "свеча",
                    "она",
                    listOf(
                        "новая",
                        "оплавилась наполовину",
                        "догорела",
                    ),
                    "Горящая свеча становится короче.",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "во дворе",
            Backdrop.MARCHE to "на рынке",
            Backdrop.CHAMP to "в поле",
            Backdrop.RIVIERE to "у реки",
            Backdrop.BROUSSE to "в саванне",
            Backdrop.ECOLE to "в школе",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "Чудной день $it" },
            { "История $it" },
            { "Сегодняшняя сказка $it" },
            { "Приключение $it" },
        )

    override val endings: List<String> =
        listOf(
            "И гриот говорит: «Крик!» — «Крак!»",
            "Вот и сказке конец, и никто не соврал.",
            "И все до сих пор над этим смеются.",
            "Сказка окончена: теперь твой черёд рассказать свою!",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("Солнце поднимается высоко в небо."),
                    line("Солнце начинает садиться."),
                    at { "Наступает ночь $it." },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()} задевает кувшин: он трескается." },
                    line("Бац! Кувшин разбивается."),
                ),
            ThingKind.OEUF to
                listOf(
                    line("Тук-тук: яйцо трескается."),
                    line("Из яйца вылупляется цыплёнок!"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()} надкусывает манго." },
                    by { "${it.name.capitalized()} съедает манго до самой косточки." },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()} срывает первое манго." },
                    by { "${it.name.capitalized()} срывает второе." },
                    by { "${it.name.capitalized()} срывает последнее манго." },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()} кладёт фрукты в корзину." },
                    line("Корзина полна!"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("Из земли пробивается росток."),
                    line("Растение зацветает."),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()} разжигает костёр." },
                    line("От костра остались одни угли."),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()} пробует угощение." },
                    by { "${it.name.capitalized()} опустошает блюдо." },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()} собирает воздушного змея." },
                    line("Змей взлетает!"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()} открывает подарок." },
                ),
            ThingKind.BALLON to
                listOf(
                    line("Пшшш! Мяч лопается."),
                ),
            ThingKind.GLACE to
                listOf(
                    line("Мороженое начинает таять."),
                    line("Мороженое растаяло."),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()} кроит ткань." },
                    by { "${it.name.capitalized()} сшивает ткань." },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("Свеча потихоньку тает."),
                    line("Свеча гаснет."),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()} стоит" },
            Pose.MARCHE to { "${it.name.capitalized()} идёт" },
            Pose.COURT to { "${it.name.capitalized()} бежит" },
            Pose.ASSIS to { "${it.name.capitalized()} сидит" },
            Pose.DORT to { "${it.name.capitalized()} спит" },
            Pose.SAUTE to { "${it.name.capitalized()} прыгает" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_RU_A + TALES_RU_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "Жили-были $place ${hero.name} и ${friend.name}."

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun.capitalized()}: на картинке $early — $high, на картинке $late — $low. Значит, картинка $late идёт раньше."

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "На картинке $late ${thing.noun} ещё $low, а на картинке $early ${thing.pronoun} уже $high!"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun.capitalized()} $state"

    override fun sentences(parts: List<String>): String = parts.joinToString(". ", postfix = ".")
}
