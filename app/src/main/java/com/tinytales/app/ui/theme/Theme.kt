package com.tinytales.app.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Blue80,          // #B3D9FF
    secondary = BlueGrey80,   // #B8C9DC
    tertiary = SkyBlue80,     // #B3E5FC
    background = Color(0xFF0D47A1),
    surface = Color(0xFF14263A),
    onPrimary = Color(0xFF0D47A1),
    onSecondary = Color(0xFF26384A),
    onTertiary = Color(0xFF003548),
    onBackground = Color.White,
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Blue40,          // #1565C0
    secondary = BlueGrey40,   // #455A75
    tertiary = SkyBlue40,     // #0288D1
    background = BackgroundBlue, // #F0F7FF
    surface = White,
    onPrimary = White,
    onSecondary = White,
    onTertiary = White,
    onBackground = TextBlue,
    onSurface = TextBlue
)

@Composable
fun TinyTalesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
