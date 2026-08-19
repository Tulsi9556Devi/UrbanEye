package com.example.urbaneye.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.urbaneye.uidesign.theme.UrbanEyeTypography
private val UrbanEyeColorScheme = lightColorScheme(

    primary = Primary,
    onPrimary = Surface,
    primaryContainer = Color(0xFFD9EFFA),
    onPrimaryContainer = Color(0xFF00344D),
    secondary = Secondary,
    onSecondary = Surface,
    secondaryContainer = Color(0xFFDCE8F5),
    onSecondaryContainer = Color(0xFF182E45),

    background = Background,
    onBackground = TextPrimary,
    surface = Surface,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFFEAF0F5),
    onSurfaceVariant = TextSecondary,
    outline = Border,

    error = ErrorColor,
    onError = Surface
)

@Composable
fun UrbanEyeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = UrbanEyeColorScheme,
        typography = UrbanEyeTypography,
        content = content
    )
}
