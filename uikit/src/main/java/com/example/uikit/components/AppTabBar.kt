package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.*

/**
 * Пункт нижней панели навигации.
 *
 * @param label подпись под иконкой.
 * @param icon ресурс иконки (например, [tabHome]).
 */
data class TabItem(val label: String, val icon: Int)

/**
 * Нижняя панель навигации (TabBar). Активный пункт выделяется акцентным цветом.
 * Учитывает системные отступы (панель навигации Android).
 *
 * @param items пункты панели.
 * @param selectedIndex индекс активного пункта.
 * @param onSelect вызывается при нажатии на пункт, получает его индекс.
 * @param modifier модификатор для внешних настроек.
 */
@Composable
fun AppTabBar(
    items: List<TabItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .navigationBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(inputStroke)
        )
        Row(modifier = Modifier.fillMaxWidth()) {
            items.forEachIndexed { index, item ->
                val color = if (index == selectedIndex) accent else inputIcon
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(role = Role. Tab) { onSelect(index) }
                        .padding(top = 13.dp, bottom = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = null,
                        tint = color,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(1.dp))
                    Text(
                        text = item.label,
                        style = caption2Regular,
                        color = color,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
