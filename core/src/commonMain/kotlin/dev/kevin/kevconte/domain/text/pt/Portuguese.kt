package dev.kevin.kevconte.domain.text.pt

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

/** Le portugais (du Brésil). */
object Portuguese : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("Awa", true),
            ActorKind.KOFI to Name("Kofi", false),
            ActorKind.MAMIE to Name("a vovó Adjoa", true),
            ActorKind.MOUSSA to Name("o tio Moussa", false),
            ActorKind.CHEVRE to Name("a cabra", true),
            ActorKind.POULE to Name("a galinha", true),
            ActorKind.CHIEN to Name("o cachorro", false),
            ActorKind.SINGE to Name("o macaco", false),
            ActorKind.CHAT to Name("o gato", false),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "o sol",
                    "ele",
                    listOf(
                        "nascendo",
                        "lá no alto do céu",
                        "se pondo",
                        "posto",
                    ),
                    "O sol nasce, sobe e depois se põe.",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "o pote",
                    "ele",
                    listOf(
                        "inteiro",
                        "rachado",
                        "quebrado",
                    ),
                    "Pote quebrado não se cola sozinho.",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "o ovo",
                    "ele",
                    listOf(
                        "inteiro",
                        "rachado",
                        "chocado",
                    ),
                    "Ovo chocado não se fecha de novo.",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "a manga",
                    "ela",
                    listOf(
                        "inteira",
                        "mordida",
                        "devorada",
                    ),
                    "Manga mordida não cresce de novo.",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "a mangueira",
                    "ela",
                    listOf(
                        "carregada com três mangas",
                        "carregada com duas mangas",
                        "carregada com uma manga",
                        "sem nenhuma manga",
                    ),
                    "Manga colhida não volta para a árvore.",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "o cesto",
                    "ele",
                    listOf(
                        "vazio",
                        "meio cheio",
                        "cheio",
                    ),
                    "O cesto vai enchendo durante a colheita.",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "a planta",
                    "ela",
                    listOf(
                        "recém-plantada",
                        "brotando",
                        "em flor",
                    ),
                    "Planta cresce; não encolhe.",
                ),
            ThingKind.FEU to
                ThingWords(
                    "o fogo",
                    "ele",
                    listOf(
                        "apagado",
                        "em chamas",
                        "em brasas",
                    ),
                    "As brasas vêm depois das chamas.",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "a travessa",
                    "ela",
                    listOf(
                        "cheia",
                        "começada",
                        "vazia",
                    ),
                    "O que foi comido não volta para a travessa.",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "a pipa",
                    "ela",
                    listOf(
                        "desmontada",
                        "montada",
                        "no céu",
                    ),
                    "Primeiro se monta a pipa, depois se solta.",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "o presente",
                    "ele",
                    listOf(
                        "embrulhado",
                        "aberto",
                    ),
                    "Presente aberto não se embrulha sozinho.",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "a bola",
                    "ela",
                    listOf(
                        "cheia",
                        "furada",
                    ),
                    "Bola furada não se enche sozinha.",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "o sorvete",
                    "ele",
                    listOf(
                        "inteiro",
                        "derretendo",
                        "derretido",
                    ),
                    "No sol, o sorvete derrete; não congela de novo.",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "o tecido",
                    "ele",
                    listOf(
                        "inteiro",
                        "cortado",
                        "costurado",
                    ),
                    "O alfaiate corta o tecido antes de costurar.",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "a vela",
                    "ela",
                    listOf(
                        "nova",
                        "meio derretida",
                        "consumida",
                    ),
                    "Uma vela fica mais curta quando queima.",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "no quintal",
            Backdrop.MARCHE to "na feira",
            Backdrop.CHAMP to "na roça",
            Backdrop.RIVIERE to "no rio",
            Backdrop.BROUSSE to "no mato",
            Backdrop.ECOLE to "na escola",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "Um dia engraçado $it" },
            { "Uma história $it" },
            { "O conto do dia $it" },
            { "Uma aventura $it" },
        )

    override val endings: List<String> =
        listOf(
            "E o griô conclui: «Cric!» — «Crac!»",
            "Foi assim que a história acabou, e ninguém mentiu.",
            "E todo mundo ri disso até hoje.",
            "A história acabou: agora é a sua vez de contar uma!",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("O sol sobe alto no céu."),
                    line("O sol começa a se pôr."),
                    at { "Cai a noite $it." },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()} esbarra no pote: ele racha." },
                    line("Crac! O pote quebra."),
                ),
            ThingKind.OEUF to
                listOf(
                    line("Toc toc: o ovo racha."),
                    line("Um pintinho sai do ovo!"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()} morde a manga." },
                    by { "${it.name.capitalized()} come a manga até o caroço." },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()} colhe uma primeira manga." },
                    by { "${it.name.capitalized()} colhe uma segunda." },
                    by { "${it.name.capitalized()} colhe a última manga." },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()} põe frutas no cesto." },
                    line("O cesto está cheio!"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("Um broto sai da terra."),
                    line("A planta floresce."),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()} acende o fogo." },
                    line("O fogo virou só brasas."),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()} prova a comida da travessa." },
                    by { "${it.name.capitalized()} esvazia a travessa." },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()} monta a pipa." },
                    line("A pipa sobe!"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()} abre o presente." },
                ),
            ThingKind.BALLON to
                listOf(
                    line("Pfff! A bola fura."),
                ),
            ThingKind.GLACE to
                listOf(
                    line("O sorvete começa a derreter."),
                    line("O sorvete derreteu."),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()} corta o tecido." },
                    by { "${it.name.capitalized()} costura o tecido." },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("A vela derrete devagar."),
                    line("A vela apaga."),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()} está em pé" },
            Pose.MARCHE to { "${it.name.capitalized()} anda" },
            Pose.COURT to { "${it.name.capitalized()} corre" },
            Pose.ASSIS to { "${it.name.capitalized()} está ${it.agree("sentada", "sentado")}" },
            Pose.DORT to { "${it.name.capitalized()} dorme" },
            Pose.SAUTE to { "${it.name.capitalized()} pula" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_PT_A + TALES_PT_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "Era uma vez, $place, ${hero.name} e ${friend.name}."

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun.capitalized()}: $high na imagem $early, $low na imagem $late. Então a imagem $late vem antes."

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "Na imagem $late, ${thing.noun} ainda está $low, mas na imagem $early já está $high!"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun.capitalized()} está $state"

    override fun sentences(parts: List<String>): String = parts.joinToString(". ", postfix = ".")
}
