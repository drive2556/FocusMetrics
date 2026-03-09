package com.focusmetrics.presentation.theme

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Indigo60,
    onPrimary = Indigo10,
    primaryContainer = Indigo20,
    onPrimaryContainer = Indigo95,
    secondary = Coral60,
    onSecondary = Indigo10,
    secondaryContainer = Color(0xFF3D1A1A),
    onSecondaryContainer = Coral80,
    tertiary = SuccessGreen,
    background = Surface10,
    onBackground = Surface90,
    surface = Surface20,
    onSurface = Surface90,
    surfaceVariant = Surface30,
    onSurfaceVariant = Surface80,
    error = ErrorRed,
    outline = Surface30
)

private val LightColorScheme = lightColorScheme(
    primary = Indigo40,
    onPrimary = Surface90,
    primaryContainer = Indigo95,
    onPrimaryContainer = Indigo20,
    secondary = Coral40,
    onSecondary = Surface90,
    secondaryContainer = Color(0xFFFFE5E5),
    onSecondaryContainer = Color(0xFF5C0000),
    background = Surface90,
    onBackground = Surface10,
    surface = Surface90,
    onSurface = Surface10,
    surfaceVariant = Color(0xFFF0F0FF),
    onSurfaceVariant = Surface20,
    error = ErrorRed
)

@Composable
fun FocusMetricsTheme(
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
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
