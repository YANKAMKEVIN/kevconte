package dev.kevin.kevconte.domain

import dev.kevin.kevconte.domain.campaign.Campaign
import dev.kevin.kevconte.domain.generator.StoryGenerator
import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.model.Title
import dev.kevin.kevconte.domain.text.Lexicon
import dev.kevin.kevconte.domain.text.Name
import dev.kevin.kevconte.domain.text.Storyteller
import dev.kevin.kit.i18n.AppLanguage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Chaque langue couvre chaque texte que le jeu fabrique : les soixante contes (une phrase par vignette), les mots
 * des contes générés, des indices et des descriptions. Mêmes identifiants, mêmes paramètres, rien de vide.
 */
class TranslationsCoverageTest {
    private val french = Storyteller.lexicon(AppLanguage.FRENCH)
    private val monotone = ThingKind.entries.filter { it.monotone }.toSet()

    private fun each(check: (AppLanguage, Lexicon) -> Unit) = AppLanguage.entries.forEach { check(it, Storyteller.lexicon(it)) }

    private fun AppLanguage.say(what: String) = "$code : $what"

    private fun String.isText() = isNotBlank() && this == trim()

    @Test
    fun `chaque langue a les soixante contes et une phrase par vignette`() =
        each { lang, lex ->
            assertEquals(TaleId.entries.toSet(), lex.tales.keys, lang.say("contes"))
            for (story in Campaign.TALES) {
                val id = (story.title as Title.Written).tale
                val text = lex.tales.getValue(id)
                assertTrue(text.title.isText(), lang.say("titre de $id"))
                assertEquals(story.size, text.beats.size, lang.say("phrases de $id"))
                for (beat in text.beats) {
                    assertTrue(beat.isText(), lang.say("$id : « $beat »"))
                    assertTrue(beat.last() in SENTENCE_END, lang.say("fin de phrase : $beat"))
                    assertTrue(beat.length <= MAX_CAPTION, lang.say("phrase trop longue (${beat.length}) : $beat"))
                }
            }
            assertEquals(
                TaleId.entries.size,
                lex.tales.values
                    .map { it.title }
                    .toSet()
                    .size,
                lang.say("titres en double"),
            )
        }

    @Test
    fun `seul le francais met une espace avant les deux-points et les points d'exclamation`() =
        each { lang, lex ->
            if (lang == AppLanguage.FRENCH) return@each
            val texts = lex.tales.values.flatMap { it.beats + it.title } + lex.endings + lex.things.values.map { it.rule }
            texts.forEach { assertTrue(Regex(" [:;!?]").find(it) == null, lang.say("espace avant ponctuation : $it")) }
        }

    @Test
    fun `chaque langue nomme chaque personnage objet etat et decor`() =
        each { lang, lex ->
            assertEquals(ActorKind.entries.toSet(), lex.actors.keys, lang.say("personnages"))
            lex.actors.values.forEach { assertTrue(it.name.isText(), lang.say("nom")) }
            assertEquals(monotone, lex.things.keys, lang.say("objets"))
            lex.things.forEach { (kind, words) ->
                assertEquals(kind.states, words.states.size, lang.say("états de $kind"))
                (words.states + words.noun + words.pronoun + words.rule).forEach { assertTrue(it.isText(), lang.say("$kind : « $it »")) }
                assertTrue(words.rule.last() in SENTENCE_END, lang.say("règle de $kind"))
            }
            assertEquals(Backdrop.entries.toSet(), lex.places.keys, lang.say("décors"))
            lex.places.values.forEach { assertTrue(it.isText(), lang.say("décor")) }
            assertEquals(Pose.entries.toSet(), lex.poses.keys, lang.say("attitudes"))
        }

    @Test
    fun `les phrases des contes generes gardent leurs parametres`() =
        each { lang, lex ->
            assertEquals(Lexicon.TITLES, lex.titles.size, lang.say("titres"))
            assertEquals(Lexicon.ENDINGS, lex.endings.size, lang.say("fins"))
            lex.endings.forEach { assertTrue(it.isText() && it.last() in SENTENCE_END, lang.say("fin : $it")) }
            for (backdrop in Backdrop.entries) {
                val place = lex.places.getValue(backdrop)
                lex.titles.forEach { assertTrue(place in it(place) && it(place).isText(), lang.say("titre sans décor")) }
            }
            assertEquals(monotone, lex.steps.keys, lang.say("objets qui changent"))
            for ((kind, acts) in lex.steps) {
                assertEquals(kind.states - 1, acts.size, lang.say("phrases de $kind"))
                acts.forEachIndexed { i, act ->
                    for (who in ActorKind.entries.filter { it.person }) {
                        val mine = act(lex.actors.getValue(who), PLACE)
                        val origin = french.steps.getValue(kind)[i](french.actors.getValue(who), PLACE)
                        val said = "$kind ${i + 1} : $mine"
                        assertTrue(mine.isText() && mine.last() in SENTENCE_END, lang.say(said))
                        val named = mine.contains(lex.actors.getValue(who).name, ignoreCase = true)
                        assertEquals(origin.contains(french.actors.getValue(who).name, ignoreCase = true), named, lang.say(said))
                        assertEquals(PLACE in origin, PLACE in mine, lang.say(said))
                    }
                }
            }
        }

    @Test
    fun `ouverture indices arrets et descriptions citent ce qu'il faut`() =
        each { lang, lex ->
            val hero = lex.actors.getValue(ActorKind.KOFI)
            val friend = lex.actors.getValue(ActorKind.CHEVRE)
            val opening = lex.opening(PLACE, hero, friend)
            assertTrue(PLACE in opening && hero.name in opening && friend.name in opening, lang.say(opening))
            for (words in lex.things.values) {
                val hint = lex.hint(words, words.states.last(), words.states.first(), 2, 5)
                val stop = lex.stop(words, words.states.last(), words.states.first(), 2, 5)
                for (text in listOf(hint, stop)) {
                    assertTrue(listOf("2", "5", words.states.last(), words.states.first()).all { it in text }, lang.say(text))
                    assertTrue(text.last() in SENTENCE_END, lang.say(text))
                }
                assertTrue(words.states.all { it in lex.seen(words, it) }, lang.say(words.noun))
            }
            for (who in ActorKind.entries) {
                val name = lex.actors.getValue(who)
                lex.poses.values.forEach { assertTrue(it(name).contains(name.name, ignoreCase = true), lang.say(it(name))) }
            }
            assertTrue(lex.sentences(listOf("a", "b")).isText(), lang.say("phrases"))
        }

    @Test
    fun `les contes generes se racontent dans chaque langue`() =
        each { lang, _ ->
            val griot = Storyteller.of(lang)
            for (seed in 1L..40L) {
                val story = StoryGenerator.generate(3 + (seed % 5).toInt(), seed)
                assertTrue(griot.title(story.title).isText(), lang.say("titre"))
                story.panels.forEach {
                    assertTrue(griot.caption(it.caption).isText(), lang.say("phrase"))
                    assertTrue(griot.describe(it).isText(), lang.say("description"))
                }
            }
        }

    @Test
    fun `les accords suivent le genre de chaque langue`() {
        val awa = Name("Awa", true)
        val kofi = Name("Kofi", false)
        assertEquals("f", awa.agree("f", "m"))
        assertEquals("m", kofi.agree("f", "m"))
    }

    private companion object {
        const val PLACE = "§lieu§"
        const val SENTENCE_END = ".!?…»”\"。！？।۔؟"
        const val MAX_CAPTION = 110
    }
}
