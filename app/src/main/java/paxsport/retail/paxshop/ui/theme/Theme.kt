package paxsport.retail.paxshop.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = SportBlue,
    onPrimary = OffWhite,
    secondary = SkyBlue,
    onSecondary = OffWhite,
    background = androidx.compose.ui.graphics.Color.White,
    onBackground = NavyDark,
    surface = LightSurface,
    onSurface = NavyDark,
    error = androidx.compose.ui.graphics.Color(0xFFB00020),
    outline = BorderSubtle
)

private val DarkColors = darkColorScheme(
    primary = SkyBlue,
    onPrimary = NavyDark,
    secondary = SportBlue,
    onSecondary = OffWhite,
    background = DarkBackground,
    onBackground = OffWhite,
    surface = NavyDark,
    onSurface = OffWhite
)

@Composable
fun ProductAppIUHKTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
