package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.cornerRadius

/**
 * Общий вид поля (ввод, селект, поиск): высота 48, скруглённые углы, фон и обводка 1dp.
 *
 * @param backgroundColor цвет фона поля.
 * @param borderColor цвет обводки поля.
 */
internal fun Modifier.fieldSurface(backgroundColor: Color, borderColor: Color): Modifier {
    val shape = RoundedCornerShape(cornerRadius)
    return this
        .fillMaxWidth()
        .height(48.dp)
        .clip(shape)
        .background(backgroundColor)
        .border(1.dp, borderColor, shape)
}
