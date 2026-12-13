package com.example.uikit.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.*

/**
 * Карточка позиции в корзине: название, крестик удаления, цена, количество и счётчик.
 *
 * @param title название товара; показывается в две строки, дальше обрезается.
 * @param price цена вместе с валютой, например «300 ₽».
 * @param count количество товара в корзине.
 * @param onRemove вызывается при нажатии на крестик (удалить позицию).
 * @param onIncrement вызывается при нажатии на «плюс» счётчика.
 * @param onDecrement вызывается при нажатии на «минус» счётчика.
 * @param modifier модификатор для внешних настроек.
 * @param countText подпись количества между ценой и счётчиком, по умолчанию «N штук».
 */
@Composable
fun AppCartItemCard(
    title: String,
    price: String,
    count: Int,
    onRemove: () -> Unit,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier,
    countText: String = "$count штук"
) {
    Column(modifier = modifier.cardSurface()) {
        Row(horizontalArrangement = Arrangement.SpaceBetween) {
            Text(
                text = title,
                style = headlineMedium,
                color = Color.Black,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = spacing8)
            )
            Icon(
                painter = painterResource(close),
                contentDescription = "Удалить из корзины",
                tint = description,
                modifier = Modifier
                    .size(24.dp)
                    .clickable(role = Role.Button, onClick = onRemove)
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = price,
                style = title3Semibold,
                color = Color.Black,
                modifier = Modifier.weight(1f)
            )
            Text(text = countText, style = captionRegular, color = Color.Black)
            Spacer(modifier = Modifier.width(spacing16))
            AppCounter(
                count = count,
                onIncrement = onIncrement,
                onDecrement = onDecrement
            )
        }
    }
}