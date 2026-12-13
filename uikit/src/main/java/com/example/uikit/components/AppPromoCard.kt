package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.*

/**
 * Карточка акции или новости: цветной градиент, название, цена и картинка справа.
 * Ширину задаёт вызывающий экран через [modifier] (в ленте обычно фиксированная).
 * Библиотека сама ничего не загружает: картинку рисует переданный блок [image].
 *
 * @param title название акции; показывается в две строки.
 * @param price цена вместе с валютой, например «4000 ₽».
 * @param colorStart цвет начала градиента (слева).
 * @param colorEnd цвет конца градиента (справа).
 * @param modifier модификатор для внешних настроек, в том числе ширина.
 * @param image содержимое правой части карточки, например загруженная картинка.
 */
@Composable
fun AppPromoCard(
    title: String,
    price: String,
    colorStart: Color,
    colorEnd: Color,
    modifier: Modifier = Modifier,
    image: @Composable BoxScope.() -> Unit = {}
) {
    Box(
        modifier = modifier
            .height(128.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Brush.horizontalGradient(listOf(colorStart, colorEnd)))
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .fillMaxWidth(0.4f),
            contentAlignment = Alignment.Center,
            content = image
        )
        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxHeight()
                .fillMaxWidth(0.6f)
                .padding(spacing16),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                style = title2ExtraBold,
                color = Color.White,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(text = price, style = title3Semibold, color = Color.White, maxLines = 1)
        }
    }
}