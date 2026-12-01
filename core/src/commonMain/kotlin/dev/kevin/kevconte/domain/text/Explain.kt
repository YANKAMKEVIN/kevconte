package dev.kevin.kevconte.domain.text

import dev.kevin.kevconte.domain.model.Actor
import dev.kevin.kevconte.domain.model.Contradiction
import dev.kevin.kevconte.domain.model.Panel
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.ThingKind

/** Première lettre en majuscule (« la chèvre » devient « La chèvre »). */
fun String.capitalized(): String = replaceFirstChar { it.uppercaseChar() }

/**
 * Les phrases qui expliquent : elles citent les vignettes par leur case (« image 2 ») et ce qu'on y voit,
 * pour apprendre à raisonner plutôt que donner la réponse.
 */
object Explain {
    /** Indice : « Le canari : cassé en image 2, entier en image 5. L'image 5 vient donc avant. » */
    fun hint(c: Contradiction): String {
        val noun = c.kind.noun.capitalized()
        val high = c.kind.states[c.high]
        val low = c.kind.states[c.low]
        return "$noun : $high en image ${c.early + 1}, $low en image ${c.late + 1}. L'image ${c.late + 1} vient donc avant."
    }

    /** Le griot s'arrête : « À l'image 5, le canari est encore entier, mais à l'image 2, il est déjà cassé ! » */
    fun stop(c: Contradiction): String {
        val high = c.kind.states[c.high]
        val low = c.kind.states[c.low]
        return "À l'image ${c.late + 1}, ${c.kind.noun} est encore $low, mais à l'image ${c.early + 1}, ${c.kind.pronoun} est déjà $high !"
    }

    /** La règle de bon sens qui a été oubliée. */
    fun rule(c: Contradiction): String = c.kind.rule

    /** Ce que montre une vignette, pour les lecteurs d'écran : le ciel, les objets, puis les personnages. */
    fun describe(panel: Panel): String {
        val parts = ArrayList<String>()
        parts += "Soleil ${ThingKind.SOLEIL.states[panel.sky]}"
        panel.things.filter { it.kind.monotone }.forEach { parts += "${it.kind.noun} ${it.kind.states[it.state]}".capitalized() }
        panel.actors.forEach { parts += action(it) }
        return parts.joinToString(". ", postfix = ".")
    }

    private fun action(actor: Actor): String {
        val name = actor.kind.label.capitalized()
        val e = if (actor.kind.feminine) "e" else ""
        return when (actor.pose) {
            Pose.DEBOUT -> "$name est debout"
            Pose.MARCHE -> "$name marche"
            Pose.COURT -> "$name court"
            Pose.ASSIS -> "$name est assis$e"
            Pose.DORT -> "$name dort"
            Pose.SAUTE -> "$name saute"
        }
    }
}
