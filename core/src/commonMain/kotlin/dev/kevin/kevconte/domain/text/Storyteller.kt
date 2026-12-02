package dev.kevin.kevconte.domain.text

import dev.kevin.kevconte.domain.model.Actor
import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Caption
import dev.kevin.kevconte.domain.model.Contradiction
import dev.kevin.kevconte.domain.model.Panel
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.model.Title
import dev.kevin.kevconte.domain.text.ar.Arabic
import dev.kevin.kevconte.domain.text.bn.Bengali
import dev.kevin.kevconte.domain.text.en.English
import dev.kevin.kevconte.domain.text.es.Spanish
import dev.kevin.kevconte.domain.text.fr.French
import dev.kevin.kevconte.domain.text.hi.Hindi
import dev.kevin.kevconte.domain.text.id.Indonesian
import dev.kevin.kevconte.domain.text.pt.Portuguese
import dev.kevin.kevconte.domain.text.ru.Russian
import dev.kevin.kevconte.domain.text.ur.Urdu
import dev.kevin.kevconte.domain.text.zh.Mandarin
import dev.kevin.kit.i18n.AppLanguage

/**
 * Le griot dans une langue : il met en mots les titres et les phrases des contes, les indices, ses arrêts
 * et ce que montre chaque vignette. Les phrases citent les vignettes par leur case (« image 2 ») et ce qu'on
 * y voit, pour apprendre à raisonner plutôt que donner la réponse.
 */
class Storyteller(
    private val lexicon: Lexicon,
) {
    fun title(title: Title): String =
        when (title) {
            is Title.Written -> lexicon.tales.getValue(title.tale).title
            is Title.Generated -> lexicon.titles[title.pick](place(title.backdrop))
        }

    fun caption(caption: Caption): String =
        when (caption) {
            is Caption.Written -> lexicon.tales.getValue(caption.tale).beats[caption.beat]
            is Caption.Opening -> lexicon.opening(place(caption.backdrop), name(caption.hero), name(caption.friend))
            is Caption.Step -> {
                val text = lexicon.steps.getValue(caption.kind)[caption.state - 1](name(caption.who), place(caption.backdrop))
                caption.ending?.let { lexicon.ending(text, lexicon.endings[it]) } ?: text
            }
        }

    /** Indice : « Le canari : cassé en image 2, entier en image 5. L'image 5 vient donc avant. » */
    fun hint(c: Contradiction): String {
        val thing = thing(c.kind)
        return lexicon.hint(thing, thing.states[c.high], thing.states[c.low], c.early + 1, c.late + 1)
    }

    /** Le griot s'arrête : « À l'image 5, le canari est encore entier, mais à l'image 2, il est déjà cassé ! » */
    fun stop(c: Contradiction): String {
        val thing = thing(c.kind)
        return lexicon.stop(thing, thing.states[c.high], thing.states[c.low], c.early + 1, c.late + 1)
    }

    /** La règle de bon sens qui a été oubliée. */
    fun rule(c: Contradiction): String = thing(c.kind).rule

    /** Ce que montre une vignette, pour les lecteurs d'écran : le ciel, les objets, puis les personnages. */
    fun describe(panel: Panel): String {
        val sun = thing(ThingKind.SOLEIL)
        val parts = ArrayList<String>()
        parts += lexicon.seen(sun, sun.states[panel.sky])
        panel.things.filter { it.kind.monotone }.forEach { parts += thing(it.kind).let { w -> lexicon.seen(w, w.states[it.state]) } }
        panel.actors.forEach { parts += action(it) }
        return lexicon.sentences(parts)
    }

    private fun action(actor: Actor): String = lexicon.poses.getValue(actor.pose)(name(actor.kind))

    private fun name(kind: ActorKind): Name = lexicon.actors.getValue(kind)

    private fun thing(kind: ThingKind): ThingWords = lexicon.things.getValue(kind)

    private fun place(backdrop: Backdrop): String = lexicon.places.getValue(backdrop)

    companion object {
        /** Le lexique de chaque langue (chacun n'est chargé que s'il sert). */
        fun lexicon(language: AppLanguage): Lexicon =
            when (language) {
                AppLanguage.FRENCH -> French
                AppLanguage.ENGLISH -> English
                AppLanguage.MANDARIN -> Mandarin
                AppLanguage.HINDI -> Hindi
                AppLanguage.SPANISH -> Spanish
                AppLanguage.ARABIC -> Arabic
                AppLanguage.BENGALI -> Bengali
                AppLanguage.PORTUGUESE -> Portuguese
                AppLanguage.RUSSIAN -> Russian
                AppLanguage.URDU -> Urdu
                AppLanguage.INDONESIAN -> Indonesian
            }

        fun of(language: AppLanguage): Storyteller = Storyteller(lexicon(language))
    }
}
