package dev.kevin.kevconte.domain.text.es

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

/** L'espagnol. */
object Spanish : Lexicon {
    override val actors: Map<ActorKind, Name> =
        mapOf(
            ActorKind.AWA to Name("Awa", true),
            ActorKind.KOFI to Name("Kofi", false),
            ActorKind.MAMIE to Name("la abuela Adjoa", true),
            ActorKind.MOUSSA to Name("el tío Moussa", false),
            ActorKind.CHEVRE to Name("la cabra", true),
            ActorKind.POULE to Name("la gallina", true),
            ActorKind.CHIEN to Name("el perro", false),
            ActorKind.SINGE to Name("el mono", false),
            ActorKind.CHAT to Name("el gato", false),
        )

    override val things: Map<ThingKind, ThingWords> =
        mapOf(
            ThingKind.SOLEIL to
                ThingWords(
                    "el sol",
                    "él",
                    listOf(
                        "saliendo",
                        "en lo alto del cielo",
                        "poniéndose",
                        "puesto",
                    ),
                    "El sol sale, sube y luego se pone.",
                ),
            ThingKind.CANARI to
                ThingWords(
                    "el cántaro",
                    "él",
                    listOf(
                        "entero",
                        "rajado",
                        "roto",
                    ),
                    "Un cántaro roto no se pega solo.",
                ),
            ThingKind.OEUF to
                ThingWords(
                    "el huevo",
                    "él",
                    listOf(
                        "entero",
                        "rajado",
                        "abierto",
                    ),
                    "Un huevo abierto no se vuelve a cerrar.",
                ),
            ThingKind.MANGUE to
                ThingWords(
                    "el mango",
                    "él",
                    listOf(
                        "entero",
                        "mordido",
                        "devorado",
                    ),
                    "Un mango mordido no vuelve a crecer.",
                ),
            ThingKind.MANGUIER to
                ThingWords(
                    "el árbol de mango",
                    "él",
                    listOf(
                        "cargado con tres mangos",
                        "cargado con dos mangos",
                        "cargado con un mango",
                        "sin mangos",
                    ),
                    "Un mango recogido no vuelve al árbol.",
                ),
            ThingKind.PANIER to
                ThingWords(
                    "la cesta",
                    "ella",
                    listOf(
                        "vacía",
                        "medio llena",
                        "llena",
                    ),
                    "La cesta se llena a medida que se recoge.",
                ),
            ThingKind.PLANTE to
                ThingWords(
                    "la planta",
                    "ella",
                    listOf(
                        "recién sembrada",
                        "brotando",
                        "en flor",
                    ),
                    "Una planta crece; no se encoge.",
                ),
            ThingKind.FEU to
                ThingWords(
                    "el fuego",
                    "él",
                    listOf(
                        "sin encender",
                        "en llamas",
                        "en brasas",
                    ),
                    "Las brasas vienen después de las llamas.",
                ),
            ThingKind.PLAT to
                ThingWords(
                    "la fuente",
                    "ella",
                    listOf(
                        "llena",
                        "empezada",
                        "vacía",
                    ),
                    "Lo que se come no vuelve a la fuente.",
                ),
            ThingKind.CERF_VOLANT to
                ThingWords(
                    "la cometa",
                    "ella",
                    listOf(
                        "en piezas",
                        "montada",
                        "en el cielo",
                    ),
                    "Una cometa se monta antes de hacerla volar.",
                ),
            ThingKind.CADEAU to
                ThingWords(
                    "el regalo",
                    "él",
                    listOf(
                        "envuelto",
                        "abierto",
                    ),
                    "Un regalo abierto no se vuelve a envolver solo.",
                ),
            ThingKind.BALLON to
                ThingWords(
                    "la pelota",
                    "ella",
                    listOf(
                        "inflada",
                        "pinchada",
                    ),
                    "Una pelota pinchada no se vuelve a inflar sola.",
                ),
            ThingKind.GLACE to
                ThingWords(
                    "el helado",
                    "él",
                    listOf(
                        "entero",
                        "derritiéndose",
                        "derretido",
                    ),
                    "Al sol, el helado se derrite; no se vuelve a congelar.",
                ),
            ThingKind.TISSU to
                ThingWords(
                    "la tela",
                    "ella",
                    listOf(
                        "sin cortar",
                        "cortada",
                        "cosida",
                    ),
                    "El sastre corta la tela antes de coserla.",
                ),
            ThingKind.BOUGIE to
                ThingWords(
                    "la vela",
                    "ella",
                    listOf(
                        "nueva",
                        "medio derretida",
                        "consumida",
                    ),
                    "Una vela se acorta al arder.",
                ),
        )

    override val places: Map<Backdrop, String> =
        mapOf(
            Backdrop.COUR to "en el patio",
            Backdrop.MARCHE to "en el mercado",
            Backdrop.CHAMP to "en el campo",
            Backdrop.RIVIERE to "junto al río",
            Backdrop.BROUSSE to "en la sabana",
            Backdrop.ECOLE to "en la escuela",
        )

    override val titles: List<(String) -> String> =
        listOf(
            { "Un día curioso $it" },
            { "Una historia $it" },
            { "El cuento del día $it" },
            { "Una aventura $it" },
        )

    override val endings: List<String> =
        listOf(
            "Y el griot concluye: «¡Cric!» —«¡Crac!»",
            "Así acaba el cuento, y nadie ha mentido.",
            "Y todo el mundo todavía se ríe de ello.",
            "Se acabó el cuento: ¡ahora te toca contar uno a ti!",
        )

    override val steps: Map<ThingKind, List<Act>> =
        mapOf(
            ThingKind.SOLEIL to
                listOf(
                    line("El sol sube alto en el cielo."),
                    line("El sol empieza a ponerse."),
                    at { "Cae la noche $it." },
                ),
            ThingKind.CANARI to
                listOf(
                    by { "${it.name.capitalized()} choca con el cántaro: se raja." },
                    line("¡Crac! El cántaro se rompe."),
                ),
            ThingKind.OEUF to
                listOf(
                    line("Toc, toc: el huevo se raja."),
                    line("¡Un pollito sale del huevo!"),
                ),
            ThingKind.MANGUE to
                listOf(
                    by { "${it.name.capitalized()} muerde el mango." },
                    by { "${it.name.capitalized()} se come el mango hasta el hueso." },
                ),
            ThingKind.MANGUIER to
                listOf(
                    by { "${it.name.capitalized()} coge un primer mango del árbol." },
                    by { "${it.name.capitalized()} coge un segundo." },
                    by { "${it.name.capitalized()} coge el último mango." },
                ),
            ThingKind.PANIER to
                listOf(
                    by { "${it.name.capitalized()} pone fruta en la cesta." },
                    line("¡La cesta está llena!"),
                ),
            ThingKind.PLANTE to
                listOf(
                    line("Un brote sale de la tierra."),
                    line("La planta florece."),
                ),
            ThingKind.FEU to
                listOf(
                    by { "${it.name.capitalized()} enciende el fuego." },
                    line("El fuego ya no es más que brasas."),
                ),
            ThingKind.PLAT to
                listOf(
                    by { "${it.name.capitalized()} prueba la comida de la fuente." },
                    by { "${it.name.capitalized()} vacía la fuente." },
                ),
            ThingKind.CERF_VOLANT to
                listOf(
                    by { "${it.name.capitalized()} monta la cometa." },
                    line("¡La cometa echa a volar!"),
                ),
            ThingKind.CADEAU to
                listOf(
                    by { "${it.name.capitalized()} abre el regalo." },
                ),
            ThingKind.BALLON to
                listOf(
                    line("¡Pfff! La pelota se pincha."),
                ),
            ThingKind.GLACE to
                listOf(
                    line("El helado empieza a derretirse."),
                    line("El helado se ha derretido."),
                ),
            ThingKind.TISSU to
                listOf(
                    by { "${it.name.capitalized()} corta la tela." },
                    by { "${it.name.capitalized()} cose la tela." },
                ),
            ThingKind.BOUGIE to
                listOf(
                    line("La vela se derrite despacio."),
                    line("La vela se apaga."),
                ),
        )

    override val poses: Map<Pose, (Name) -> String> =
        mapOf(
            Pose.DEBOUT to { "${it.name.capitalized()} está de pie" },
            Pose.MARCHE to { "${it.name.capitalized()} camina" },
            Pose.COURT to { "${it.name.capitalized()} corre" },
            Pose.ASSIS to { "${it.name.capitalized()} está ${it.agree("sentada", "sentado")}" },
            Pose.DORT to { "${it.name.capitalized()} duerme" },
            Pose.SAUTE to { "${it.name.capitalized()} salta" },
        )

    override val tales: Map<TaleId, TaleText> by lazy { TALES_ES_A + TALES_ES_B }

    override fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String =
        "Érase una vez, $place, ${hero.name} y ${friend.name}."

    override fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "${thing.noun.capitalized()}: $high en la imagen $early, $low en la imagen $late. Así que la imagen $late va antes."

    override fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String =
        "¡En la imagen $late, ${thing.noun} aún está $low, pero en la imagen $early ya está $high!"

    override fun seen(
        thing: ThingWords,
        state: String,
    ): String =
        "${thing.noun.capitalized()} está $state"

    override fun sentences(parts: List<String>): String = parts.joinToString(". ", postfix = ".")
}
