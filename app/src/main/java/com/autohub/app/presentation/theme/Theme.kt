package com.autohub.app.presentation.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = PrimaryOrange,
    onPrimary = SurfaceLight,
    primaryContainer = PrimaryOrangeLight,
    onPrimaryContainer = TextPrimary,
    secondary = TextSecondary,
    onSecondary = SurfaceLight,
    secondaryContainer = BackgroundLight,
    onSecondaryContainer = TextPrimary,
    tertiary = PrimaryOrangeLighter,
    onTertiary = TextPrimary,
    tertiaryContainer = PrimaryOrangeLighter,
    onTertiaryContainer = TextPrimary,
    background = BackgroundLight,
    onBackground = TextPrimary,
    surface = SurfaceLight,
    onSurface = TextPrimary,
    surfaceVariant = BackgroundLight,
    onSurfaceVariant = TextSecondary,
    error = Error,
    onError = SurfaceLight,
    errorContainer = Error.copy(alpha = 0.1f),
    onErrorContainer = Error,
    outline = BorderLight,
    outlineVariant = BorderLight.copy(alpha = 0.5f),
    scrim = TextPrimary.copy(alpha = 0.5f),
    inverseSurface = TextPrimary,
    inverseOnSurface = SurfaceLight,
    inversePrimary = PrimaryOrangeLight
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryOrange,
    onPrimary = TextPrimary,
    primaryContainer = PrimaryOrange.copy(alpha = 0.3f),
    onPrimaryContainer = SurfaceLight,
    secondary = TextTertiary,
    onSecondary = TextPrimary,
    secondaryContainer = SurfaceDark,
    onSecondaryContainer = SurfaceLight,
    tertiary = PrimaryOrangeLighter,
    onTertiary = TextPrimary,
    tertiaryContainer = PrimaryOrange.copy(alpha = 0.2f),
    onTertiaryContainer = SurfaceLight,
    background = BackgroundDark,
    onBackground = SurfaceLight,
    surface = SurfaceDark,
    onSurface = SurfaceLight,
    surfaceVariant = BackgroundDark,
    onSurfaceVariant = TextTertiary,
    error = Error,
    onError = TextPrimary,
    errorContainer = Error.copy(alpha = 0.2f),
    onErrorContainer = Error,
    outline = BorderDark,
    outlineVariant = BorderDark.copy(alpha = 0.5f),
    scrim = TextPrimary.copy(alpha = 0.7f),
    inverseSurface = SurfaceLight,
    inverseOnSurface = TextPrimary,
    inversePrimary = PrimaryOrange
)

@Composable
fun AutoHubTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
