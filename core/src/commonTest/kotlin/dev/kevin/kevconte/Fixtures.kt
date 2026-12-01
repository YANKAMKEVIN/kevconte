package dev.kevin.kevconte

import dev.kevin.kevconte.domain.model.ActorKind
import dev.kevin.kevconte.domain.model.Backdrop
import dev.kevin.kevconte.domain.model.Level
import dev.kevin.kevconte.domain.model.Progress
import dev.kevin.kevconte.domain.model.Story
import dev.kevin.kevconte.domain.model.ThingKind
import dev.kevin.kevconte.domain.repository.ProgressRepository
import dev.kevin.kevconte.domain.story.conte
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** Progression en mémoire pour les tests ; [fail] simule un stockage plein. */
class FakeProgressRepository(
    start: Progress = Progress(),
    var fail: Boolean = false,
) : ProgressRepository {
    private val state = MutableStateFlow(start)
    override val progress: StateFlow<Progress> = state

    override fun update(transform: (Progress) -> Progress): Boolean {
        state.value = transform(state.value).let { it.copy(writes = it.writes + 1) }
        return !fail
    }

    override fun reset() {
        state.value = Progress()
    }
}

/** Quatre images : le soleil avance, puis le canari se fêle et se casse. */
val SUN_AND_POT: Story =
    conte("Essai", Backdrop.COUR) {
        actor(ActorKind.AWA, 0.2f)
        thing(ThingKind.CANARI, 0.6f)
        beat("Le matin.")
        beat("Midi.") { sky(1) }
        beat("Fêlé.") { set(ThingKind.CANARI, 1) }
        beat("Cassé.") { set(ThingKind.CANARI, 2) }
    }

/** Trois images dont deux identiques pour ce qui compte : l'ordre n'est pas unique. */
val AMBIGUOUS: Story =
    conte("Flou", Backdrop.CHAMP) {
        thing(ThingKind.OEUF, 0.5f)
        beat("Un œuf.")
        beat("Toujours un œuf.") { actor(ActorKind.POULE, 0.3f) }
        beat("Éclos.") { set(ThingKind.OEUF, 2) }
    }

fun level(
    story: Story = SUN_AND_POT,
    start: List<Int>,
    pinned: Set<Int> = emptySet(),
) = Level(story, start, pinned)
