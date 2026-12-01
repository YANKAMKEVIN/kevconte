package dev.kevin.kevconte.domain

import dev.kevin.kevconte.SUN_AND_POT
import dev.kevin.kevconte.domain.model.Actor
import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Contradiction
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.text.Explain
import dev.kevin.kevconte.domain.text.capitalized
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class TextTest {
    private val pot = Contradiction(early = 1, late = 4, track = 0, kind = ThingKind.CANARI, high = 2, low = 0)

    @Test
    fun `l'indice cite les deux images et ce qu'on y voit`() {
        assertEquals("Le canari : cassé en image 2, entier en image 5. L'image 5 vient donc avant.", Explain.hint(pot))
    }

    @Test
    fun `le griot dit pourquoi il s'arrete`() {
        assertEquals("À l'image 5, le canari est encore entier, mais à l'image 2, il est déjà cassé !", Explain.stop(pot))
        val mango = pot.copy(kind = ThingKind.MANGUE, high = 1)
        assertEquals("À l'image 5, la mangue est encore entière, mais à l'image 2, elle est déjà croquée !", Explain.stop(mango))
        assertEquals(ThingKind.CANARI.rule, Explain.rule(pot))
    }

    @Test
    fun `chaque objet a sa regle et des etats lisibles`() {
        for (kind in ThingKind.entries.filter { it.monotone }) {
            assertTrue(kind.rule.endsWith("."), kind.name)
            assertTrue(kind.states.size >= 2, kind.name)
            assertTrue(kind.pronoun == "il" || kind.pronoun == "elle", kind.name)
        }
    }

    @Test
    fun `une image se decrit pour les lecteurs d'ecran`() {
        assertEquals("Soleil levant. Le canari entier. Awa est debout.", Explain.describe(SUN_AND_POT.panels[0]))
        val poses =
            Pose.entries.map { pose ->
                Explain.describe(SUN_AND_POT.panels[3].copy(actors = listOf(Actor(ActorKind.CHEVRE, 0.5f, pose))))
            }
        val expected = listOf("est debout", "marche", "court", "est assise", "dort", "saute")
        assertEquals(expected.map { "Soleil haut dans le ciel. Le canari cassé. La chèvre $it." }, poses)
        val kofi = SUN_AND_POT.panels[0].copy(actors = listOf(Actor(ActorKind.KOFI, 0.5f, Pose.ASSIS)))
        assertTrue(Explain.describe(kofi).endsWith("Kofi est assis."))
    }

    @Test
    fun `une majuscule au debut`() {
        assertEquals("La chèvre", "la chèvre".capitalized())
        assertEquals("", "".capitalized())
    }
}
