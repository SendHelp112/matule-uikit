package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.*

/**
 * Плавающая кнопка корзины: иконка и подпись слева, итоговая сумма справа.
 *
 * @param price сумма корзины вместе с валютой, например «500 ₽».
 * @param onClick вызывается при нажатии (переход в корзину).
 * @param modifier модификатор для внешних настроек (отступы).
 * @param text подпись слева, по умолчанию «В корзину».
 */
@Composable
fun AppCartButton(
    price: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String = "В корзину"
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(cornerRadius))
            .background(accent)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = spacing16),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(cart),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(spacing8))
        Text(
            text = text,
            style = headlineMedium,
            color = Color.White,
            modifier = Modifier.weight(1f)
        )
        Text(text = price, style = headlineMedium, color = Color.White, maxLines = 1)
    }
}