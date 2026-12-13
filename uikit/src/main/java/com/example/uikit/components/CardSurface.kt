package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.cardStroke
import com.example.uikit.ui.spacing16

/** Форма всех карточек библиотеки: скругление 12 dp. */
internal val CardShape = RoundedCornerShape(12.dp)

/**
 * Оформление карточки: белый фон, скругление, рамка и внутренний отступ.
 * Используется всеми карточками библиотеки, чтобы их вид менялся в одном месте.
 */
internal fun Modifier.cardSurface(): Modifier = this
    .fillMaxWidth()
    .clip(CardShape)
    .background(Color.White)
    .border(1.dp, cardStroke, CardShape)
    .padding(spacing16)