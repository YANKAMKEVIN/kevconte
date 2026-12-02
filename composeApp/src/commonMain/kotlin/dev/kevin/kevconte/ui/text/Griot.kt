package dev.kevin.kevconte.ui.text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import dev.kevin.kevconte.domain.text.Storyteller
import dev.kevin.kit.ui.i18n.LocalAppLanguage

/** Le griot qui parle la langue choisie par le joueur : titres et phrases des contes, indices, descriptions. */
@Composable
fun rememberGriot(): Storyteller {
    val language = LocalAppLanguage.current
    return remember(language) { Storyteller.of(language) }
}
