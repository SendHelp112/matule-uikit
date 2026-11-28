package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.accent
import com.example.uikit.ui.headlineMedium

/**
 * Уведомление (SnackBar): белая карточка с текстом и кнопкой закрытия в правом верхнем углу.
 * Показ, скрытие по таймеру и позиционирование на экране выполняет приложение.
 *
 * @param message текст уведомления; может занимать несколько строк.
 * @param onDismiss вызывается при нажатии на крестик (принудительное закрытие).
 * @param modifier модификатор для внешних настроек (отступы, выравнивание).
 */
@Composable
fun AppSnackBar(
    message: String,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(12.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 10.dp, end = 10.dp)
    ) {
        Text(
            text = message,
            style = headlineMedium,
            color = Color.Black,
            modifier = Modifier
                .fillMaxWidth()
                .shadow(elevation = 8.dp, shape = shape)
                .background(Color.White, shape)
                .padding(start = 16.dp, top = 16.dp, end = 32.dp, bottom = 16.dp)
        )
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 10.dp, y = (-10).dp)
                .size(24.dp)
                .clip(CircleShape)
                .background(accent.copy(alpha = 0.3f))
                .clickable(role = Role.Button, onClick = onDismiss),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(close),
                contentDescription = "Закрыть",
                tint = accent,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppSnackBarPreview() {
    AppSnackBar(message = "Произошла ошибка\nНу вот опять", onDismiss = {})
}