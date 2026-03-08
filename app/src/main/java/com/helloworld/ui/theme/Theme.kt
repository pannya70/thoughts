package com.helloworld.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = SubtleBlue,
    onPrimary = Color.White,
    primaryContainer = SubtleBlue,
    onPrimaryContainer = Color.White,
    secondary = SubtleBlue,
    onSecondary = Color.White,
    background = DarkBackground,
    onBackground = Color.White,
    surface = DarkSurface,
    onSurface = Color.White,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = Color.White.copy(alpha = 0.8f),
    outline = MediumGray,
    error = ErrorRed
)

private val LightColorScheme = lightColorScheme(
    primary = SubtleBlue,
    onPrimary = Color.White,
    primaryContainer = SubtleBlue,
    onPrimaryContainer = Color.White,
    secondary = SubtleBlue,
    onSecondary = Color.White,
    background = WarmWhite,
    onBackground = SoftCharcoal,
    surface = PureWhite,
    onSurface = SoftCharcoal,
    surfaceVariant = VeryLightGray,
    onSurfaceVariant = MediumGray,
    outline = VeryLightGray,
    error = ErrorRed
)

@Composable
fun HelloWorldTheme(
    darkTheme: Boolean = false,
    fontFamilyName: String = "serif",
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val fontFamily = getFontFamily(fontFamilyName)
    val typography = getTypography(fontFamily)
    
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
        typography = typography,
        content = content
    )
}
