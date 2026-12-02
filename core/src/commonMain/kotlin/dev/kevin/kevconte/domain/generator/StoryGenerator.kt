package dev.kevin.kevconte.domain.generator

import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Caption
import dev.kevin.kevconte.domain.model.Face
import dev.kevin.kevconte.domain.model.Pose
import dev.kevin.kevconte.domain.model.Story
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.model.Title
import dev.kevin.kevconte.domain.story.StoryBuilder
import dev.kevin.kevconte.domain.story.generated
import dev.kevin.kevconte.domain.text.Lexicon
import dev.kevin.kit.random.Mulberry32

/**
 * Générateur de contes reproductible (même graine, même conte) pour la route sans fin et le conte du jour.
 * Il choisit un décor, deux personnages et quelques objets, puis fait avancer une seule chose par vignette :
 * l'ordre est donc unique par construction (et vérifié par les tests). Titres et phrases sont des données
 * ([Title.Generated], [Caption]) : chaque langue les met en mots.
 */
object StoryGenerator {
    private val TRACKS =
        listOf(
            ThingKind.CANARI,
            ThingKind.OEUF,
            ThingKind.MANGUE,
            ThingKind.MANGUIER,
            ThingKind.PLANTE,
            ThingKind.FEU,
            ThingKind.PLAT,
            ThingKind.CERF_VOLANT,
            ThingKind.CADEAU,
            ThingKind.BALLON,
            ThingKind.GLACE,
            ThingKind.TISSU,
            ThingKind.BOUGIE,
        )
    private val PEOPLE = ActorKind.entries.filter { it.person }
    private val ANIMALS = ActorKind.entries.filterNot { it.person }

    fun generate(
        panels: Int,
        seed: Long,
    ): Story {
        require(panels in 3..7) { "Un conte généré a 3 à 7 vignettes" }
        val rng = Mulberry32(seed)
        val backdrop = Backdrop.entries[rng.nextInt(Backdrop.entries.size)]
        val withSun = rng.next() < SUN_CHANCE
        val kinds = pickKinds(panels - 1 - if (withSun) SUN_STEPS else 0, rng)
        val steps = interleave(kinds, withSun, panels - 1, rng)
        val hero = PEOPLE[rng.nextInt(PEOPLE.size)]
        val friend = (PEOPLE - hero + ANIMALS)[rng.nextInt(PEOPLE.size - 1 + ANIMALS.size)]
        val title = Title.Generated(rng.nextInt(Lexicon.TITLES), backdrop)
        return generated(title, backdrop) {
            sky(
                if (withSun) {
                    0
                } else if (rng.next() < HALF) {
                    1
                } else {
                    3
                },
            )
            actor(hero, HERO_X, Pose.DEBOUT, Face.CONTENT, 1)
            actor(friend, FRIEND_X, Pose.DEBOUT, Face.CONTENT, -1)
            kinds.forEachIndexed { i, kind -> thing(kind, slotX(i, kinds.size), lift = if (kind == ThingKind.GLACE) GLACE_LIFT else 0f) }
            beat(Caption.Opening(backdrop, hero, friend))
            val reached = HashMap<ThingKind, Int>()
            var sky = 0
            steps.forEachIndexed { i, kind ->
                val last = i == steps.lastIndex
                val actor = if (rng.next() < HALF) hero else friend
                val state = if (kind == ThingKind.SOLEIL) ++sky else ((reached[kind] ?: 0) + 1).also { reached[kind] = it }
                // Seul un humain coupe, coud ou allume : une bête qui agit laisse la phrase au héros.
                beat(caption(kind, state, if (actor.person) actor else hero, backdrop, last, rng)) {
                    if (kind == ThingKind.SOLEIL) sky(sky) else set(kind, reached.getValue(kind))
                    move(this, hero, friend, actor, kind, kinds, rng)
                }
            }
        }
    }

    /** Place du [i]-ième objet sur [count], entre le héros (à gauche) et l'ami (à droite). */
    private fun slotX(
        i: Int,
        count: Int,
    ): Float = if (count <= 1) MID_X else FIRST_X + i * (LAST_X - FIRST_X) / (count - 1)

    /** Choisit des objets jusqu'à avoir au moins [steps] changements possibles (trois objets au plus). */
    private fun pickKinds(
        steps: Int,
        rng: Mulberry32,
    ): List<ThingKind> {
        val pool = TRACKS.toMutableList()
        val chosen = ArrayList<ThingKind>()
        while (chosen.sumOf { it.states - 1 } < steps || chosen.isEmpty()) {
            val rich = if (chosen.size >= MAX_THINGS - 1) pool.maxBy { it.states } else pool[rng.nextInt(pool.size)]
            chosen += rich
            pool -= rich
        }
        return chosen
    }

    /** Ordre des changements : chaque objet avance d'un cran à son tour, mêlé aux autres au hasard. */
    private fun interleave(
        kinds: List<ThingKind>,
        withSun: Boolean,
        steps: Int,
        rng: Mulberry32,
    ): List<ThingKind> {
        val left = kinds.associateWith { it.states - 1 }.toMutableMap()
        if (withSun) left[ThingKind.SOLEIL] = SUN_STEPS
        val out = ArrayList<ThingKind>()
        while (out.size < steps) {
            val open = left.filterValues { it > 0 }.keys.toList()
            val pick = open[rng.nextInt(open.size)]
            out += pick
            left[pick] = left.getValue(pick) - 1
        }
        return out
    }

    private fun caption(
        kind: ThingKind,
        state: Int,
        actor: ActorKind,
        backdrop: Backdrop,
        last: Boolean,
        rng: Mulberry32,
    ): Caption = Caption.Step(kind, state, actor, backdrop, if (last) rng.nextInt(Lexicon.ENDINGS) else null)

    /** L'acteur du changement s'approche de l'objet ; l'autre change d'attitude. */
    @Suppress("LongParameterList")
    private fun move(
        b: StoryBuilder,
        hero: ActorKind,
        friend: ActorKind,
        actor: ActorKind,
        kind: ThingKind,
        kinds: List<ThingKind>,
        rng: Mulberry32,
    ) {
        val other = if (actor == hero) friend else hero
        val index = kinds.indexOf(kind)
        val x = if (index < 0) HERO_X else (slotX(index, kinds.size) - NEAR).coerceIn(HERO_X, HERO_MAX)
        b.actor(actor, if (actor == hero) x else FRIEND_X, POSES[rng.nextInt(POSES.size)], FACES[rng.nextInt(FACES.size)])
        b.actor(other, pose = POSES[rng.nextInt(POSES.size)], face = FACES[rng.nextInt(FACES.size)])
    }

    private val POSES = listOf(Pose.DEBOUT, Pose.MARCHE, Pose.ASSIS, Pose.SAUTE)
    private val FACES = listOf(Face.CONTENT, Face.RIEUR, Face.SURPRIS)
    private const val SUN_CHANCE = 0.6
    private const val SUN_STEPS = 3
    private const val HALF = 0.5
    private const val MAX_THINGS = 3
    private const val FIRST_X = 0.4f
    private const val LAST_X = 0.78f
    private const val MID_X = 0.55f
    private const val HERO_X = 0.15f
    private const val HERO_MAX = 0.3f
    private const val FRIEND_X = 0.93f
    private const val NEAR = 0.16f
    private const val GLACE_LIFT = 0.05f
}
