package dev.kevin.kevconte.domain.text

import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.ThingKind

/** Première lettre en majuscule (« la chèvre » devient « La chèvre ») ; sans effet sur les écritures sans majuscules. */
fun String.capitalized(): String = replaceFirstChar { it.uppercaseChar() }

/**
 * Un personnage dit dans une langue : [name] tel qu'on le dit en sujet de phrase (en minuscule pour « la chèvre »),
 * [feminine] pour les accords de cette langue (le chat est masculin en français, féminin en hindi).
 */
data class Name(
    val name: String,
    val feminine: Boolean,
) {
    /** La forme qui s'accorde avec ce personnage. */
    fun agree(
        feminine: String,
        masculine: String,
    ): String = if (this.feminine) feminine else masculine
}

/**
 * Un objet « à sens unique » dit dans une langue : [noun] en sujet de phrase, le [pronoun] qui le reprend,
 * ses [states] dans l'ordre du temps (attributs déjà accordés au nom : « la mangue est croquée ») et la [rule]
 * de bon sens qu'on rappelle au joueur.
 */
data class ThingWords(
    val noun: String,
    val pronoun: String,
    val states: List<String>,
    val rule: String,
)

/** Le texte d'un conte écrit dans une langue : son titre et la phrase du griot pour chaque vignette. */
data class TaleText(
    val title: String,
    val beats: List<String>,
)

/** Écrit le texte d'un conte : son titre, puis ses phrases dans l'ordre des vignettes. */
fun tale(
    title: String,
    vararg beats: String,
): TaleText = TaleText(title, beats.toList())

/** Phrase d'un conte généré, faite par [who] dans le décor [place] (« dans la cour »). */
typealias Act = (who: Name, place: String) -> String

/** Phrase sans personnage ni décor. */
fun line(text: String): Act = { _, _ -> text }

/** Phrase qui nomme celui qui agit. */
fun by(text: (Name) -> String): Act = { who, _ -> text(who) }

/** Phrase qui situe le décor. */
fun at(text: (String) -> String): Act = { _, place -> text(place) }

/**
 * Les mots et les tournures d'une langue pour tout ce que le jeu fabrique : contes générés, indices,
 * arrêts du griot, descriptions pour les lecteurs d'écran. Chaque langue écrit ses phrases entières,
 * avec sa grammaire (accords, ordre des mots, ponctuation) ; le test de couverture vérifie qu'aucune ne manque.
 */
interface Lexicon {
    /** Chaque personnage. */
    val actors: Map<ActorKind, Name>

    /** Chaque objet à sens unique (soleil compris), avec autant d'états que [ThingKind.states]. */
    val things: Map<ThingKind, ThingWords>

    /** Chaque décor, en complément de lieu (« dans la cour »). */
    val places: Map<Backdrop, String>

    /** Formules de titre d'un conte généré ([TITLES]), qui reçoivent le décor. */
    val titles: List<(place: String) -> String>

    /** Formules de fin d'un conte généré ([ENDINGS]). */
    val endings: List<String>

    /** Pour chaque objet à sens unique, la phrase de chaque passage à l'état suivant (états 1, 2…). */
    val steps: Map<ThingKind, List<Act>>

    /** Ce que fait un personnage dans une vignette, pour les lecteurs d'écran (« Awa est assise »). */
    val poses: Map<Pose, (Name) -> String>

    /** Les contes écrits à la main, traduits. */
    val tales: Map<TaleId, TaleText>

    /** Première vignette d'un conte généré : « Il était une fois, dans la cour, Awa et la chèvre. » */
    fun opening(
        place: String,
        hero: Name,
        friend: Name,
    ): String

    /**
     * Indice : l'objet, ce qu'on voit à l'image [early] ([high]) et à l'image [late] ([low]), et la conclusion.
     * Les numéros d'image sont ceux qu'affiche l'écran (à partir de 1).
     */
    fun hint(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String

    /** Le griot s'arrête : à l'image [late] l'objet est encore [low], à l'image [early] il est déjà [high]. */
    fun stop(
        thing: ThingWords,
        high: String,
        low: String,
        early: Int,
        late: Int,
    ): String

    /** Un objet tel qu'on le voit, pour les lecteurs d'écran (« Le canari est fêlé »). */
    fun seen(
        thing: ThingWords,
        state: String,
    ): String

    /** Les morceaux d'une description mis bout à bout en phrases. */
    fun sentences(parts: List<String>): String

    /** La dernière phrase d'un conte généré suivie de sa formule de fin. */
    fun ending(
        text: String,
        ending: String,
    ): String = "$text $ending"

    companion object {
        /** Nombre de formules de titre et de fin : le générateur les tire au sort sans connaître la langue. */
        const val TITLES = 4
        const val ENDINGS = 4
    }
}
