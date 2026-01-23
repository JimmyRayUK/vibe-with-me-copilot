package uk.co.androidmcr.vibewithmecopilot.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val WakrColorScheme = darkColorScheme(
    primary = BioDigitalMoss,
    onPrimary = ExistentialVoid,
    secondary = BioDigitalMoss,
    onSecondary = ExistentialVoid,
    tertiary = BlindFaith,
    background = ExistentialVoid,
    onBackground = BlindFaith,
    surface = ExistentialVoid,
    onSurface = BlindFaith
)

@Composable
fun VibeWithMeCopilotTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // DISABLED for WAKR brand identity
    content: @Composable () -> Unit
) {
    val colorScheme = WakrColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}