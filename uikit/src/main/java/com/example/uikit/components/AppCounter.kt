package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.*

/**
 * Счётчик количества: кнопки «минус» и «плюс» в одной серой плашке.
 * Само число не рисует, его показывает экран рядом (например, «2 штук»).
 *
 * @param count текущее количество.
 * @param onIncrement вызывается при нажатии на «плюс».
 * @param onDecrement вызывается при нажатии на «минус»; на минимуме кнопка неактивна.
 * @param modifier модификатор для внешних настроек.
 * @param minCount минимально допустимое количество; при нём «минус» блокируется.
 */
@Composable
fun AppCounter(
    count: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier,
    minCount: Int = 1
) {
    Row(
        modifier = modifier
            .width(64.dp)
            .height(32.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(inputBackground),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CounterButton(
            iconRes = minuc,
            enabled = count > minCount,
            contentDescription = "Уменьшить",
            onClick = onDecrement,
            modifier = Modifier.weight(1f)
        )
        Box(
            modifier = Modifier
                .width(1.dp)
                .height(16.dp)
                .background(inputStroke)
        )
        CounterButton(
            iconRes = addAll,
            enabled = true,
            contentDescription = "Увеличить",
            onClick = onIncrement,
            modifier = Modifier.weight(1f)
        )
    }
}

/**
 * Одна половина счётчика: иконка по центру, нажимается всей площадью.
 *
 * @param iconRes ресурс иконки.
 * @param enabled false делает кнопку неактивной и бледной.
 * @param contentDescription описание для служб доступности.
 * @param onClick вызывается при нажатии.
 * @param modifier модификатор (сюда передаётся вес в строке).
 */
@Composable
private fun CounterButton(
    iconRes: Int,
    enabled: Boolean,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = contentDescription,
            tint = if (enabled) description else inputIcon,
            modifier = Modifier.size(20.dp)
        )
    }
}