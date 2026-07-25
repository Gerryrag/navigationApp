package com.example.navdrawerapp.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/**
 * File Theme.kt - Redesigned
 * =========================
 * Konfigurasi tema modern.
 */

private val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = TextOnPrimary,
    primaryContainer = PrimaryLight,
    onPrimaryContainer = PrimaryDark,
    secondary = Secondary,
    onSecondary = TextOnPrimary,
    background = BackgroundMain,
    onBackground = TextPrimary,
    surface = BackgroundScreen,
    onSurface = TextPrimary,
    surfaceVariant = ContentCardBackground,
    onSurfaceVariant = TextSecondary,
    outline = DrawerDivider
)

@Composable
fun NavDrawerAppTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Menggunakan warna background untuk status bar agar menyatu
            window.statusBarColor = TopBarBackground.toArgb()
            
            val insetsController = WindowCompat.getInsetsController(window, view)
            // Ikon status bar gelap karena background terang
            insetsController.isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
