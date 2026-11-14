package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.*

/**
 * Карточка товара: название, категория, цена и кнопка «Добавить» / «Убрать».
 *
 * @param title название товара; показывается в две строки, дальше обрезается.
 * @param category категория товара.
 * @param price цена вместе с валютой, например «300 ₽».
 * @param inCart true, если товар уже в корзине: кнопка становится «Убрать».
 * @param onButtonClick вызывается при нажатии на кнопку.
 * @param modifier модификатор для внешних настроек.
 */
@Composable
fun AppProductCard(
    title: String,
    category: String,
    price: String,
    inCart: Boolean,
    onButtonClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(12.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color.White)
            .border(1.dp, cardStroke, shape)
            .padding(spacing16)
    ) {
        Text(
            text = title,
            style = headlineMedium,
            color = Color.Black,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(14.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = category, style = captionSemibold, color = placeholder)
                Spacer(modifier = Modifier.height(spacing4))
                Text(text = price, style = title3Semibold, color = Color.Black)
            }
            AppButton(
                text = if (inCart) "Убрать" else "Добавить",
                onClick = onButtonClick,
                size = AppButtonSize.Small,
                style = if (inCart) AppButtonStyle.Outlined else AppButtonStyle.Primary
            )
        }
    }
}
