package com.example.matuleuikit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.uikit.components.AppBottomSheet
import com.example.uikit.components.AppButton
import com.example.uikit.components.AppButtonSize
import com.example.uikit.components.AppButtonStyle
import com.example.uikit.components.AppChip
import com.example.uikit.components.AppHeader
import com.example.uikit.components.AppProductCard
import com.example.uikit.components.AppSearchField
import com.example.uikit.components.AppSelect
import com.example.uikit.components.AppTextField
import com.example.uikit.components.SelectOption
import com.example.uikit.components.delete
import com.example.uikit.ui.spacing16
import com.example.uikit.ui.spacing20
import com.example.uikit.ui.textRegular
import com.example.uikit.ui.title2Semibold
import com.example.uikit.components.AppIcon
import com.example.uikit.components.MatuleIcon
import com.example.uikit.ui.description

/** Экран-витрина: показывает все компоненты UIKit во всех состояниях. */
@Composable
fun UiKitDemo(modifier: Modifier = Modifier) {
    val genders = listOf(SelectOption("Мужской", "👨"), SelectOption("Женский", "👩"))

    var chipSelected by remember { mutableStateOf(true) }
    var empty by remember { mutableStateOf("") }
    var filled by remember { mutableStateOf("Иван") }
    var labeled by remember { mutableStateOf("") }
    var withError by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("123456789") }
    var date by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf<SelectOption?>(null) }
    var gender2 by remember { mutableStateOf<SelectOption?>(genders[0]) }
    var query by remember { mutableStateOf("") }
    var showSheet by remember { mutableStateOf(false) }
    var inCart by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = spacing20, vertical = spacing16),
        verticalArrangement = Arrangement.spacedBy(spacing16)
    ) {
        DemoTitle("Кнопки Big")
        AppButton("Подтвердить", {}, style = AppButtonStyle.Primary)
        AppButton("Подтвердить", {}, style = AppButtonStyle.Primary, enabled = false)
        AppButton("Подтвердить", {}, style = AppButtonStyle.Outlined)
        AppButton("Подтвердить", {}, style = AppButtonStyle.Secondary)

        DemoTitle("Кнопки Small")
        Row(horizontalArrangement = Arrangement.spacedBy(spacing16)) {
            AppButton("Добавить", {}, size = AppButtonSize.Small)
            AppButton("Убрать", {}, size = AppButtonSize.Small, style = AppButtonStyle.Outlined)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(spacing16)) {
            AppButton("Добавить", {}, size = AppButtonSize.Small, enabled = false)
            AppButton("Подтвердить", {}, size = AppButtonSize.Small, style = AppButtonStyle.Secondary)
        }

        DemoTitle("Чипсы")
        Row(horizontalArrangement = Arrangement.spacedBy(spacing16)) {
            AppChip("Популярные", selected = chipSelected, onClick = { chipSelected = !chipSelected })
            AppChip("Популярные", selected = !chipSelected, onClick = { chipSelected = !chipSelected })
        }

        DemoTitle("Поля ввода")
        AppTextField(empty, { empty = it }, placeholderText = "Введите имя")
        AppTextField(filled, { filled = it }, placeholderText = "Введите имя")
        AppTextField(labeled, { labeled = it }, label = "Имя", placeholderText = "Введите имя")
        AppTextField(
            withError, { withError = it },
            placeholderText = "Имя",
            errorText = if (withError.isEmpty()) "Введите ваше имя" else null
        )
        AppTextField(password, { password = it }, isPassword = true)
        AppTextField(date, { date = it }, placeholderText = "--.--.----")

        DemoTitle("Селект")
        AppSelect(genders, gender, { gender = it }, placeholderText = "Пол")
        AppSelect(genders, gender2, { gender2 = it }, placeholderText = "Пол")

        DemoTitle("Поиск")
        AppSearchField(query, { query = it })

        DemoTitle("Хэдер")
        AppHeader(title = "Корзина", onBack = {}, actionIcon = delete, onAction = {})
        AppHeader(
            title = "Корзина", onBack = {}, actionIcon = delete, onAction = {}, centered = true
        )

        DemoTitle("Карточка")
        AppProductCard(
            title = "Рубашка Воскресенье для машинного вязания",
            category = "Мужская одежда",
            price = "300 ₽",
            inCart = inCart,
            onButtonClick = { inCart = !inCart }
        )
        AppProductCard(
            title = "Рубашка Воскресенье для машинного вязания",
            category = "Мужская одежда",
            price = "300 ₽",
            inCart = true,
            onButtonClick = {}
        )
        DemoTitle("Иконки (шрифт)")
        MatuleIcon.entries.chunked(6).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(spacing16)) {
                row.forEach { AppIcon(it, tint = description) }
            }
        }
        DemoTitle("BottomSheet")
        AppButton("Открыть BottomSheet", { showSheet = true }, style = AppButtonStyle.Outlined)
        if (showSheet) {
            AppBottomSheet(
                onDismiss = { showSheet = false },
                title = "Рубашка Воскресенье для машинного вязания"
            ) {
                Text("Описание товара. ".repeat(60), style = textRegular)
            }
        }
    }
}

@Composable
private fun DemoTitle(text: String) {
    Text(text = text, style = title2Semibold)
}
