package com.example.uikit.ui

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.example.uikit.R

/**
 * Создаёт начертание шрифта Roboto нужной насыщенности из вариативного файла.
 *
 * @param weight насыщенность начертания (400, 500, 600, 700, 800).
 */
private fun robotoFont(weight: FontWeight) = Font(
    resId = R.font.roboto,
    weight = weight,
    variationSettings = FontVariation.Settings(FontVariation.weight(weight.weight))
)

/** Семейство шрифтов Roboto со всеми начертаниями, которые используются в макете. */
val Roboto = FontFamily(
    robotoFont(FontWeight.W400),
    robotoFont(FontWeight.W500),
    robotoFont(FontWeight.W600),
    robotoFont(FontWeight.W700),
    robotoFont(FontWeight.W800)
)