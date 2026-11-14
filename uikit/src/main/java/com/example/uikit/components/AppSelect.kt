package com.example.uikit.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.ui.*

/**
 * Вариант выбора в селекте.
 *
 * @param text текст варианта.
 * @param emoji смайлик перед текстом; если null, смайлика нет.
 */
data class SelectOption(val text: String, val emoji: String? = null)

/**
 * Селект: поле, по нажатию на которое снизу открывается [AppBottomSheet] со списком вариантов.
 *
 * @param options список вариантов выбора.
 * @param selected выбранный вариант; если null, показывается подсказка.
 * @param onSelect вызывается при выборе варианта, получает выбранный вариант.
 * @param modifier модификатор для внешних настроек (отступы, ширина).
 * @param placeholderText подсказка, пока ничего не выбрано.
 * @param sheetTitle заголовок открывающейся панели.
 */
@Composable
fun AppSelect(
    options: List<SelectOption>,
    selected: SelectOption?,
    onSelect: (SelectOption) -> Unit,
    modifier: Modifier = Modifier,
    placeholderText: String = "",
    sheetTitle: String = placeholderText
) {
    var showSheet by remember { mutableStateOf(false) }

    Row(
        modifier = modifier
            .fieldSurface(inputBackground, inputStroke)
            .clickable(role = Role.Button) { showSheet = true }
            .padding(start = 14.dp, end = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(modifier = Modifier.weight(1f)) {
            if (selected != null) {
                OptionLabel(selected)
            } else {
                Text(text = placeholderText, style = headlineRegular, color = placeholder)
            }
        }
        Icon(
            painter = painterResource(down),
            contentDescription = null,
            tint = description,
            modifier = Modifier.size(24.dp)
        )
    }

    if (showSheet) {
        AppBottomSheet(onDismiss = { showSheet = false }, title = sheetTitle) {
            options.forEach { option ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clickable(role = Role.Button) {
                            onSelect(option)
                            showSheet = false
                        },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(modifier = Modifier.weight(1f)) { OptionLabel(option) }
                    if (option == selected) {
                        Icon(
                            painter = painterResource(check),
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }
        }
    }
}

/** Смайлик (если есть) и текст варианта; общий для поля и списка. */
@Composable
private fun OptionLabel(option: SelectOption) {
    if (option.emoji != null) {
        Text(text = option.emoji, fontSize = 20.sp)
        Spacer(modifier = Modifier.width(12.dp))
    }
    Text(text = option.text, style = headlineRegular, color = Color.Black)
}
