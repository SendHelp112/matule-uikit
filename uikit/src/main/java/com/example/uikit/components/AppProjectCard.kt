package com.example.uikit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.*

/**
 * Карточка проекта в списке: название, пояснение (например, «Прошло 2 дня») и кнопка «Открыть».
 *
 * @param title название проекта; показывается в две строки, дальше обрезается.
 * @param subtitle серая подпись под названием, слева от кнопки.
 * @param onOpen вызывается при нажатии на кнопку.
 * @param modifier модификатор для внешних настроек.
 * @param buttonText текст на кнопке.
 */
@Composable
fun AppProjectCard(
    title: String,
    subtitle: String,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier,
    buttonText: String = "Открыть"
) {
    Column(modifier = modifier.cardSurface()) {
        Text(
            text = title,
            style = headlineMedium,
            color = Color.Black,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(14.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = subtitle,
                style = captionRegular,
                color = description,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = spacing8)
            )
            AppButton(
                text = buttonText,
                onClick = onOpen,
                size = AppButtonSize.Small
            )
        }
    }
}