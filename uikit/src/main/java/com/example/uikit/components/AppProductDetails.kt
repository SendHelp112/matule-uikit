package com.example.uikit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.*

/**
 * Содержимое шторки с описанием товара: описание, примерный расход и кнопка действия.
 * Размещается внутри [AppBottomSheet]; заголовок (название товара) задаётся у шторки.
 *
 * @param description текст описания товара.
 * @param consumption примерный расход, например «80-90 г».
 * @param actionText текст кнопки, например «Добавить за 690 ₽».
 * @param onAction вызывается при нажатии на кнопку.
 * @param modifier модификатор для внешних настроек.
 * @param actionStyle вид кнопки: обычный или контурный (например, для «Убрать»).
 * @param descriptionLabel подпись над описанием.
 * @param consumptionLabel подпись над значением расхода.
 */
@Composable
fun AppProductDetails(
    description: String,
    consumption: String,
    actionText: String,
    onAction: () -> Unit,
    modifier: Modifier = Modifier,
    actionStyle: AppButtonStyle = AppButtonStyle.Primary,
    descriptionLabel: String = "Описание",
    consumptionLabel: String = "Примерный расход:"
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = descriptionLabel,
            style = textMedium,
            color = com.example.uikit.ui.description
        )
        Spacer(modifier = Modifier.height(spacing8))
        Text(text = description, style = textRegular, color = Color.Black)
        Spacer(modifier = Modifier.height(spacing24))
        Text(
            text = consumptionLabel,
            style = captionRegular,
            color = com.example.uikit.ui.description
        )
        Spacer(modifier = Modifier.height(spacing4))
        Text(text = consumption, style = title3Semibold, color = Color.Black)
        Spacer(modifier = Modifier.height(spacing16))
        AppButton(text = actionText, onClick = onAction, style = actionStyle)
    }
}