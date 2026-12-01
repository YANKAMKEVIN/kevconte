package dev.kevin.kevconte.domain.story

import dev.kevin.kevconte.domain.model.Actor
import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Face
import dev.kevin.kevconte.domain.model.Panel
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.Story
import dev.kevin.kevconte.domain.model.Thing
import dev.kevin.kevconte.domain.model.ThingKind

/** Regarde à gauche. */
const val L = -1

/** Regarde à droite. */
const val R = 1

/**
 * Petit langage pour écrire un conte : on pose le décor (personnages, objets, ciel), puis chaque vignette
 * ne dit que ce qui change. Les vignettes sont donc cumulatives : un objet cassé le reste tant qu'on ne dit rien.
 */
class StoryBuilder internal constructor() {
    private var sky = 0
    private val actors = LinkedHashMap<ActorKind, Actor>()
    private val things = ArrayList<Thing>()
    internal val panels = ArrayList<Panel>()

    /** Ciel de départ, ou changement de ciel dans une vignette. */
    fun sky(state: Int) {
        sky = state
    }

    /** Pose ou déplace un personnage ; les valeurs omises restent celles de la vignette précédente. */
    fun actor(
        kind: ActorKind,
        x: Float? = null,
        pose: Pose? = null,
        face: Face? = null,
        facing: Int? = null,
    ) {
        val old = actors[kind] ?: Actor(kind, x ?: HALF)
        actors[kind] =
            old.copy(
                x = x ?: old.x,
                pose = pose ?: old.pose,
                face = face ?: old.face,
                facing = facing ?: old.facing,
            )
    }

    /** Le personnage quitte la scène. */
    fun leave(kind: ActorKind) {
        actors.remove(kind)
    }

    /** Pose un objet (au départ) ou change son état ou sa place (dans une vignette). */
    fun thing(
        kind: ThingKind,
        x: Float? = null,
        state: Int? = null,
        lift: Float? = null,
    ) {
        val i = things.indexOfFirst { it.kind == kind }
        if (i < 0) {
            things += Thing(kind, state ?: 0, x ?: HALF, lift ?: 0f)
        } else {
            val old = things[i]
            things[i] = old.copy(state = state ?: old.state, x = x ?: old.x, lift = lift ?: old.lift)
        }
    }

    /** Raccourci : nouvel état d'un objet déjà posé. */
    fun set(
        kind: ThingKind,
        state: Int,
    ) = thing(kind, state = state)

    /** Une vignette : les changements, puis la phrase du griot. */
    fun beat(
        caption: String,
        changes: StoryBuilder.() -> Unit = {},
    ) {
        changes()
        panels += Panel(sky, actors.values.toList(), things.toList(), caption)
    }

    private companion object {
        const val HALF = 0.5f
    }
}

/** Écrit un conte : [setup] pose le décor et enchaîne les vignettes. */
fun conte(
    title: String,
    backdrop: Backdrop,
    setup: StoryBuilder.() -> Unit,
): Story = Story(title, backdrop, StoryBuilder().apply(setup).panels.toList())
