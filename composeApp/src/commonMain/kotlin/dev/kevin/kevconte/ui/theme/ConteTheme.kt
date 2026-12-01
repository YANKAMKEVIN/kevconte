package dev.kevin.kevconte.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

/** Thème du jeu : papier crème, encre brune, indigo pour agir ; Material 3 pour les composants système. */
@Composable
fun ConteTheme(content: @Composable () -> Unit) {
    val scheme =
        lightColorScheme(
            primary = ConteColors.Action,
            onPrimary = ConteColors.White,
            secondary = ConteColors.Gold,
            onSecondary = ConteColors.Ink,
            background = ConteColors.Cream,
            onBackground = ConteColors.Ink,
            surface = ConteColors.Paper,
            onSurface = ConteColors.Ink,
            surfaceVariant = ConteColors.CreamDeep,
            onSurfaceVariant = ConteColors.InkSoft,
            outline = ConteColors.Line,
            error = ConteColors.Clash,
        )
    MaterialTheme(colorScheme = scheme) {
        CompositionLocalProvider(LocalConteTypography provides conteTypography(), content = content)
    }
}

/** Accès court aux styles du jeu : `ConteTheme.type.title`. */
object ConteTheme {
    val type: ConteTypography
        @Composable @ReadOnlyComposable
        get() = LocalConteTypography.current
}
