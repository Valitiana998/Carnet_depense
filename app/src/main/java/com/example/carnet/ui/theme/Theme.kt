
package com.example.carnet.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val CarnetColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = SurfaceWhite,

    secondary = PrimaryBlueLight,
    onSecondary = TextDark,

    background = BackgroundLight,
    onBackground = TextDark,

    surface = SurfaceWhite,
    onSurface = TextDark,

    error = ExpenseRed,
    onError = SurfaceWhite
)

@Composable
fun CarnetTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CarnetColorScheme,
        typography = Typography,
        content = content
    )
}
