package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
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
 * Хэдер экрана: кнопка «назад», заголовок и необязательная кнопка действия справа.
 * Боковые отступы задаёт экран, хэдер их не добавляет.
 *
 * @param title заголовок экрана.
 * @param modifier модификатор для внешних настроек.
 * @param onBack вызывается при нажатии на «назад»; если null, кнопки нет.
 * @param actionIcon ресурс иконки действия справа (например, [delete]); если null, действия нет.
 * @param onAction вызывается при нажатии на иконку действия.
 * @param centered true: заголовок по центру строки; false: заголовок слева, под кнопками.
 */
@Composable
fun AppHeader(
    title: String,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    actionIcon: Int? = null,
    onAction: (() -> Unit)? = null,
    centered: Boolean = false
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(32.dp)
        ) {
            if (onBack != null) {
                BackButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterStart))
            }
            if (centered) {
                Text(
                    text = title,
                    style = title2ExtraBold,
                    color = Color.Black,
                    maxLines = 1,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            if (actionIcon != null) {
                Icon(
                    painter = painterResource(actionIcon),
                    contentDescription = null,
                    tint = inputIcon,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(24.dp)
                        .clickable(role = Role.Button) { onAction?.invoke() }
                )
            }
        }
        if (!centered) {
            Spacer(modifier = Modifier.height(spacing20))
            Text(text = title, style = title1ExtraBold, color = Color.Black)
        }
    }
}

/** Кнопка «назад»: квадрат 32×32 со скруглением и стрелкой влево. */
@Composable
private fun BackButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(32.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(inputBackground)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(left),
            contentDescription = "Назад",
            tint = description,
            modifier = Modifier.size(24.dp)
        )
    }
}
