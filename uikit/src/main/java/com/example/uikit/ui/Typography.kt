package com.example.uikit.ui

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Создаёт стиль текста Roboto.
 *
 * @param weight насыщенность шрифта.
 * @param size размер шрифта в sp.
 * @param lineHeight межстрочный интервал в sp.
 * @param letterSpacing межбуквенное расстояние в sp.
 */
private fun robotoStyle(
    weight: FontWeight,
    size: Int,
    lineHeight: Int,
    letterSpacing: Float = 0f
) = TextStyle(
    fontFamily = Roboto,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
    letterSpacing = letterSpacing.sp
)

val title1SemiBold = robotoStyle(FontWeight.W600, 24, 28, 0.08f)
val title1ExtraBold = robotoStyle(FontWeight.W800, 24, 28, 0.08f)

val title2Regular = robotoStyle(FontWeight.W400, 20, 28, 0.08f)
val title2Semibold = robotoStyle(FontWeight.W600, 20, 28, 0.08f)
val title2ExtraBold = robotoStyle(FontWeight.W800, 20, 28, 0.08f)

val title3Regular = robotoStyle(FontWeight.W400, 17, 24)
val title3Medium = robotoStyle(FontWeight.W500, 17, 24)
val title3Semibold = robotoStyle(FontWeight.W600, 17, 24)

val headlineRegular = robotoStyle(FontWeight.W400, 16, 20, -0.05f)
val headlineMedium = robotoStyle(FontWeight.W500, 16, 20, -0.05f)

val textRegular = robotoStyle(FontWeight.W400, 15, 20)
val textMedium = robotoStyle(FontWeight.W500, 15, 20)

val captionRegular = robotoStyle(FontWeight.W400, 14, 20)
val captionSemibold = robotoStyle(FontWeight.W600, 14, 20)

val caption2Regular = robotoStyle(FontWeight.W400, 12, 16)
val caption2Bold = robotoStyle(FontWeight.W700, 12, 20)