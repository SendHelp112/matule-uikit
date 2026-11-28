package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.accent

/**
 * Индикатор PIN-кода: ряд кружков, первые [filled] из них закрашены акцентным цветом.
 *
 * @param filled сколько цифр уже введено (сколько кружков закрашено).
 * @param modifier модификатор для внешних настроек (отступы, выравнивание).
 * @param count общее количество кружков (длина PIN-кода).
 */
@Composable
fun AppPinDots(
    filled: Int,
    modifier: Modifier = Modifier,
    count: Int = 4
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        repeat(count) { index ->
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .clip(CircleShape)
                    .background(if (index < filled) accent else Color.Transparent)
                    .border(1.dp, accent, CircleShape)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppPinDotsPreview() {
    AppPinDots(filled = 2)
}