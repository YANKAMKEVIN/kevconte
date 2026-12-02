package dev.kevin.kevconte.domain

import dev.kevin.kevconte.SUN_AND_POT
import dev.kevin.kevconte.domain.generator.StoryGenerator
import dev.kevin.kevconte.domain.model.Actor
import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Caption
import dev.kevin.kevconte.domain.model.Contradiction
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.TaleId
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.model.Title
import dev.kevin.kevconte.domain.text.Storyteller
import dev.kevin.kevconte.domain.text.capitalized
import dev.kevin.kit.i18n.AppLanguage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Le griot en français : les phrases d'origine, à la lettre. */
class TextTest {
    private val griot = Storyteller.of(AppLanguage.FRENCH)
    private val pot = Contradiction(early = 1, late = 4, track = 0, kind = ThingKind.CANARI, high = 2, low = 0)

    @Test
    fun `l'indice cite les deux images et ce qu'on y voit`() {
        assertEquals("Le canari : cassé en image 2, entier en image 5. L'image 5 vient donc avant.", griot.hint(pot))
    }

    @Test
    fun `le griot dit pourquoi il s'arrete`() {
        assertEquals("À l'image 5, le canari est encore entier, mais à l'image 2, il est déjà cassé !", griot.stop(pot))
        val mango = pot.copy(kind = ThingKind.MANGUE, high = 1)
        assertEquals("À l'image 5, la mangue est encore entière, mais à l'image 2, elle est déjà croquée !", griot.stop(mango))
        assertEquals("Un canari cassé ne se recolle pas tout seul.", griot.rule(pot))
    }

    @Test
    fun `une image se decrit pour les lecteurs d'ecran`() {
        assertEquals("Le soleil levant. Le canari entier. Awa est debout.", griot.describe(SUN_AND_POT.panels[0]))
        val poses =
            Pose.entries.map { pose ->
                griot.describe(SUN_AND_POT.panels[3].copy(actors = listOf(Actor(ActorKind.CHEVRE, 0.5f, pose))))
            }
        val expected = listOf("est debout", "marche", "court", "est assise", "dort", "saute")
        assertEquals(expected.map { "Le soleil haut dans le ciel. Le canari cassé. La chèvre $it." }, poses)
        val kofi = SUN_AND_POT.panels[0].copy(actors = listOf(Actor(ActorKind.KOFI, 0.5f, Pose.ASSIS)))
        assertTrue(griot.describe(kofi).endsWith("Kofi est assis."))
    }

    @Test
    fun `les contes ecrits se lisent dans le recueil`() {
        assertEquals("La journée d'Awa", griot.title(Title.Written(TaleId.JOURNEE_AWA)))
        assertEquals("À midi, Awa joue à la balle avec le chien.", griot.caption(Caption.Written(TaleId.JOURNEE_AWA, 1)))
        assertEquals("Crac ! Le canari se casse… et la chèvre boit la flaque.", griot.caption(SUN_AND_POT.panels.last().caption))
    }

    @Test
    fun `les contes generes se disent avec leurs personnages et leur decor`() {
        assertEquals("Une aventure au marché", griot.title(Title.Generated(3, Backdrop.MARCHE)))
        assertEquals(
            "Il était une fois, à la rivière, Awa et la chèvre.",
            griot.caption(Caption.Opening(Backdrop.RIVIERE, ActorKind.AWA, ActorKind.CHEVRE)),
        )
        assertEquals("Tonton Moussa croque la mangue.", griot.caption(Caption.Step(ThingKind.MANGUE, 1, ActorKind.MOUSSA, Backdrop.COUR)))
        assertEquals("La nuit tombe en brousse.", griot.caption(Caption.Step(ThingKind.SOLEIL, 3, ActorKind.KOFI, Backdrop.BROUSSE)))
        assertEquals(
            "Pchhh ! Le ballon crève. Et tout le monde en rit encore aujourd'hui.",
            griot.caption(Caption.Step(ThingKind.BALLON, 1, ActorKind.KOFI, Backdrop.COUR, ending = 2)),
        )
        val story = StoryGenerator.generate(6, 42)
        assertTrue(griot.title(story.title).isNotBlank())
        assertTrue(story.panels.all { griot.caption(it.caption).isNotBlank() })
    }

    @Test
    fun `une majuscule au debut`() {
        assertEquals("La chèvre", "la chèvre".capitalized())
        assertEquals("", "".capitalized())
    }
}
