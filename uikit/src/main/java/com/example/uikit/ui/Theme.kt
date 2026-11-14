package com.example.uikit.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

@Composable
fun MatuleTheme(content: @Composable () -> Unit) {
    val colors = lightColorScheme(
        primary = accent,
        onPrimary = white,
        background = white,
        onBackground = black,
        surface = white,
        onSurface = black,
        error = error,
        outline = inputStroke
    )
    val typography = Typography(
        titleLarge = title1SemiBold,
        titleMedium = title2Semibold,
        titleSmall = title3Semibold,
        bodyLarge = headlineRegular,
        bodyMedium = textRegular,
        bodySmall = captionRegular,
        labelSmall = caption2Regular
    )
    MaterialTheme(colorScheme = colors, typography = typography, content = content)
}