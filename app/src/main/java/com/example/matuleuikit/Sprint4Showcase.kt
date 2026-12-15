package com.example.uikit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.uikit.components.*
import com.example.uikit.ui.*

/** Витрина компонентов спринта 4: счётчик, карточки корзины, проекта, акции, кнопка корзины, описание. */
@Composable
fun Sprint4Showcase() {
    var count by remember { mutableIntStateOf(2) }
    var showSheet by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(spacing16),
        verticalArrangement = Arrangement.spacedBy(spacing16)
    ) {
        Text("Счётчик (минимум и обычный)", style = title3Semibold)
        AppCounter(count = 1, onIncrement = {}, onDecrement = {})
        AppCounter(
            count = count,
            onIncrement = { count++ },
            onDecrement = { count-- }
        )

        Text("Карточка корзины", style = title3Semibold)
        AppCartItemCard(
            title = "Рубашка воскресенье для машинного вязания",
            price = "300 ₽",
            count = count,
            onRemove = {},
            onIncrement = { count++ },
            onDecrement = { count-- }
        )

        Text("Карточка проекта", style = title3Semibold)
        AppProjectCard(title = "Мой первый проект", subtitle = "Прошло 2 дня", onOpen = {})

        Text("Карточка акции", style = title3Semibold)
        AppPromoCard(
            title = "Шорты Вторник",
            price = "4000 ₽",
            colorStart = Color(0xFF97D9E1),
            colorEnd = Color(0xFF8EDDE8),
            modifier = Modifier.fillMaxWidth()
        )

        Text("Кнопка корзины", style = title3Semibold)
        AppCartButton(price = "500 ₽", onClick = {})

        Text("Шторка с описанием", style = title3Semibold)
        AppButton(text = "Открыть шторку", onClick = { showSheet = true })
    }

    if (showSheet) {
        AppBottomSheet(
            onDismiss = { showSheet = false },
            title = "Рубашка воскресенье для машинного вязания"
        ) {
            AppProductDetails(
                description = "Мой выбор для этих шапок: кардные составы, которые раскрываются деликатным пухом.",
                consumption = "80-90 г",
                actionText = "Добавить за 690 ₽",
                onAction = { showSheet = false }
            )
        }
    }
}