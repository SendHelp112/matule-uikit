package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.ui.accent
import com.example.uikit.ui.headlineMedium
import com.example.uikit.ui.inputBackground

/**
 * Цифровая клавиатура для ввода PIN-кода: цифры 1-9, 0 и кнопка «стереть».
 * Ширина ограничена 320dp и сжимается на узких экранах.
 *
 * @param onDigit вызывается при нажатии на цифру, получает её значение (0-9).
 * @param onBackspace вызывается при нажатии на кнопку «стереть».
 * @param modifier модификатор для внешних настроек (отступы, выравнивание).
 */
@Composable
fun AppNumpad(
    onDigit: (Int) -> Unit,
    onBackspace: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .widthIn(max = 320.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        listOf(listOf(1, 2, 3), listOf(4, 5, 6), listOf(7, 8, 9)).forEach { digits ->
            Row(modifier = Modifier.fillMaxWidth()) {
                digits.forEach { digit ->
                    NumpadCell { NumpadKey(text = digit.toString(), onClick = { onDigit(digit) }) }
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth()) {
            NumpadCell { }
            NumpadCell { NumpadKey(text = "0", onClick = { onDigit(0) }) }
            NumpadCell { NumpadKey(text = "⌫", onClick = onBackspace) }
        }
    }
}

/** Ячейка сетки клавиатуры: занимает треть ширины, содержимое по центру. */
@Composable
private fun RowScope.NumpadCell(content: @Composable () -> Unit) {
    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
        content()
    }
}

/**
 * Круглая кнопка клавиатуры. Пока нажата, закрашивается акцентным цветом.
 *
 * @param text символ на кнопке.
 * @param onClick вызывается при нажатии.
 */
@Composable
private fun NumpadKey(text: String, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    Box(
        modifier = Modifier
            .widthIn(max = 80.dp)
            .fillMaxWidth()
            .aspectRatio(1f)
            .clip(CircleShape)
            .background(if (pressed) accent else inputBackground)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = headlineMedium.copy(fontSize = 24.sp),
            color = if (pressed) Color.White else Color.Black
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AppNumpadPreview() {
    AppNumpad(onDigit = {}, onBackspace = {})
}