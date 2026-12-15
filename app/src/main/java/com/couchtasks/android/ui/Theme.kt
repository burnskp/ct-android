package com.couchtasks.android.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

val LinenBackground = Color(0xFFFAF7F0)
val LinenSurface = Color(0xFFFFFDF8)
val CobaltBlue = Color(0xFF155EEF)
val HealthyGreen = Color(0xFF188038)
val Ink = Color(0xFF172033)

private val CouchTasksColorScheme: ColorScheme = lightColorScheme(
    primary = CobaltBlue,
    onPrimary = Color.White,
    secondary = Color(0xFF445E91),
    background = LinenBackground,
    onBackground = Ink,
    surface = LinenSurface,
    onSurface = Ink,
    surfaceVariant = Color(0xFFF0E7D8),
    onSurfaceVariant = Color(0xFF5B6475),
    outline = Color(0xFFD8CCBA),
)

/**
 * Pure black on white for monochrome e-ink panels such as the Boox Palma. Grays dither and ghost, so
 * every role is black or white: emphasis (selection, banners, buttons) is inverted white-on-black.
 */
private val EinkColorScheme: ColorScheme = lightColorScheme(
    primary = Color.Black,
    onPrimary = Color.White,
    primaryContainer = Color.Black,
    onPrimaryContainer = Color.White,
    inversePrimary = Color.White,
    secondary = Color.Black,
    onSecondary = Color.White,
    secondaryContainer = Color.Black,
    onSecondaryContainer = Color.White,
    tertiary = Color.Black,
    onTertiary = Color.White,
    tertiaryContainer = Color.Black,
    onTertiaryContainer = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black,
    surfaceVariant = Color.White,
    onSurfaceVariant = Color.Black,
    surfaceTint = Color.White,
    inverseSurface = Color.Black,
    inverseOnSurface = Color.White,
    error = Color.Black,
    onError = Color.White,
    errorContainer = Color.Black,
    onErrorContainer = Color.White,
    outline = Color.Black,
    outlineVariant = Color.Black,
    scrim = Color.Black,
    surfaceBright = Color.White,
    surfaceDim = Color.White,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color.White,
    surfaceContainer = Color.White,
    surfaceContainerHigh = Color.White,
    surfaceContainerHighest = Color.White,
)

/** True when the e-ink theme is active, for the few places that must swap color for shape or weight. */
val LocalEinkMode = staticCompositionLocalOf { false }

/** With an all-white e-ink palette, cards need an outline to separate them from the background. */
@Composable
fun einkCardBorder(): BorderStroke? = if (LocalEinkMode.current) BorderStroke(1.dp, Color.Black) else null

/** Dialogs are white on the white e-ink background, so frame them; [shape] must match the dialog's own. */
@Composable
fun Modifier.einkPopupBorder(shape: Shape = AlertDialogDefaults.shape): Modifier =
    einkCardBorder()?.let { border(it, shape) } ?: this

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CouchTasksTheme(einkMode: Boolean = false, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (einkMode) EinkColorScheme else CouchTasksColorScheme) {
        CompositionLocalProvider(
            LocalEinkMode provides einkMode,
            // Ripple animations smear into ghosting on e-ink, so drop them there.
            LocalRippleConfiguration provides if (einkMode) null else LocalRippleConfiguration.current,
            content = content,
        )
    }
}
