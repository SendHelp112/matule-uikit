package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.*

/**
 * Поле ввода приложения Matule. Состояния: пустое, заполненное, активное (в фокусе) и с ошибкой.
 *
 * @param value текущий текст поля.
 * @param onValueChange вызывается при изменении текста, получает новый текст.
 * @param modifier модификатор для внешних настроек (отступы, ширина).
 * @param label подпись над полем; если null, подписи нет.
 * @param placeholderText подсказка внутри пустого поля.
 * @param errorText текст ошибки под полем; если не null, поле показывается в состоянии ошибки.
 * @param isPassword true для поля пароля: текст скрыт, справа кнопка «показать/скрыть».
 * @param enabled false делает поле недоступным для ввода.
 * @param keyboardOptions настройки клавиатуры (тип, действие Enter).
 * @param visualTransformation преобразование отображаемого текста (например, маска даты).
 */
@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholderText: String = "",
    errorText: String? = null,
    isPassword: Boolean = false,
    enabled: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None
) {
    var focused by remember { mutableStateOf(false) }
    var passwordVisible by remember { mutableStateOf(false) }
    val isError = errorText != null
    val shape = RoundedCornerShape(cornerRadius)

    val backgroundColor = if (isError) error.copy(alpha = 0.1f) else inputBackground
    val borderColor = when {
        isError -> error
        focused -> accent.copy(alpha = 0.5f)
        value.isNotEmpty() -> inputIcon
        else -> inputStroke
    }

    Column(modifier = modifier) {
        if (label != null) {
            Text(text = label, style = captionRegular, color = description)
            Spacer(modifier = Modifier.height(spacing8))
        }

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { focused = it.isFocused },
            enabled = enabled,
            singleLine = true,
            textStyle = textRegular.copy(color = Color.Black),
            cursorBrush = SolidColor(accent),
            keyboardOptions = if (isPassword) {
                KeyboardOptions(keyboardType = KeyboardType.Password)
            } else {
                keyboardOptions
            },
            visualTransformation = if (isPassword && !passwordVisible) {
                PasswordVisualTransformation()
            } else {
                visualTransformation
            },
            decorationBox = { innerTextField ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clip(shape)
                        .background(backgroundColor)
                        .border(1.dp, borderColor, shape)
                        .padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        if (value.isEmpty()) {
                            Text(text = placeholderText, style = textRegular, color = placeholder)
                        }
                        innerTextField()
                    }
                    if (isPassword) {
                        Icon(
                            painter = painterResource(
                                if (passwordVisible) visibility else visibilityOff
                            ),
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier
                                .size(20.dp)
                                .clickable { passwordVisible = !passwordVisible }
                        )
                    }
                }
            }
        )

        if (errorText != null) {
            Text(
                text = errorText,
                style = captionRegular,
                color = error,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}
