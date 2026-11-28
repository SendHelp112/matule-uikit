package com.example.uikit.components

import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.uikit.ui.accent
import com.example.uikit.ui.inputStroke
import com.example.uikit.ui.white
/**
 * Переключатель (Toggle): включён акцентным цветом, выключен серым.
 *
 * @param checked true, если переключатель включён.
 * @param onCheckedChange вызывается при нажатии, получает новое состояние.
 * @param modifier модификатор для внешних настроек.
 */
@Composable
fun AppToggle(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        colors = SwitchDefaults.colors(
            checkedThumbColor = white,
            checkedTrackColor = accent,
            uncheckedThumbColor = white,
            uncheckedTrackColor = inputStroke
        )
    )
}

@Preview(showBackground = true)
@Composable
private fun AppTogglePreview() {
    AppToggle(checked = true, onCheckedChange = {})
}