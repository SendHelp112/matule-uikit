package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.*

/** Вид кнопки. */
enum class AppButtonStyle {
    /** Залитая акцентным цветом. В неактивном состоянии бледно-синяя. */
    Primary,

    /** Прозрачная, с акцентной обводкой. */
    Outlined,

    /** Серая, для второстепенных действий. */
    Secondary
}

/**
 * Размер кнопки.
 *
 * @param height высота кнопки.
 * @param width ширина кнопки; [Dp.Unspecified] означает «на всю доступную ширину».
 * @param horizontalPadding внутренний отступ слева и справа.
 * @param textStyle стиль текста на кнопке.
 */
enum class AppButtonSize(
    val height: Dp,
    val width: Dp,
    val horizontalPadding: Dp,
    val textStyle: TextStyle
) {
    /** Большая кнопка на всю ширину. */
    Big(56.dp, Dp.Unspecified, 16.dp, title3Semibold),

    /** Маленькая кнопка фиксированной ширины. */
    Small(40.dp, 96.dp, 14.dp, captionSemibold)
}

/** Набор цветов кнопки: фон, текст и обводка (null, если обводки нет). */
private class AppButtonColors(val container: Color, val content: Color, val border: Color?)

private fun buttonColors(style: AppButtonStyle, enabled: Boolean): AppButtonColors =
    when (style) {
        AppButtonStyle.Primary -> AppButtonColors(
            container = if (enabled) accent else accentInactive,
            content = Color.White,
            border = null
        )
        AppButtonStyle.Outlined -> {
            val color = if (enabled) accent else accentInactive
            AppButtonColors(Color.Transparent, color, color)
        }
        AppButtonStyle.Secondary -> AppButtonColors(
            container = inputBackground,
            content = if (enabled) black else description,
            border = null
        )
    }

/**
 * Кнопка приложения Matule.
 *
 * @param text текст на кнопке; если не помещается, обрезается многоточием.
 * @param onClick вызывается при нажатии.
 * @param modifier модификатор для внешних настроек (отступы, ширина).
 * @param style вид кнопки: [AppButtonStyle.Primary], [AppButtonStyle.Outlined] или [AppButtonStyle.Secondary].
 * @param size размер кнопки: [AppButtonSize.Big] или [AppButtonSize.Small].
 * @param enabled false делает кнопку неактивной: нажатия игнорируются, цвета бледнеют.
 */
@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: AppButtonStyle = AppButtonStyle.Primary,
    size: AppButtonSize = AppButtonSize.Big,
    enabled: Boolean = true
) {
    val colors = buttonColors(style, enabled)
    val shape = RoundedCornerShape(cornerRadius)
    val widthModifier =
        if (size.width == Dp.Unspecified) Modifier.fillMaxWidth() else Modifier.width(size.width)

    Box(
        modifier = modifier
            .then(widthModifier)
            .height(size.height)
            .clip(shape)
            .background(colors.container)
            .then(
                if (colors.border != null) Modifier.border(1.dp, colors.border, shape)
                else Modifier
            )
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = size.horizontalPadding),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = size.textStyle,
            color = colors.content,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
