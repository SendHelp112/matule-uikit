package com.example.uikit.components

import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.uikit.R

/** Шрифт с иконками Matule (файл res/font/matule_icons.ttf). Иконки лежат в области Unicode U+E000... */
val MatuleIconsFontFamily = FontFamily(Font(R.font.matule_icons))

/**
 * Иконки библиотеки. Каждая иконка это символ шрифта [MatuleIconsFontFamily].
 *
 * @param glyph символ иконки в шрифте.
 */
enum class MatuleIcon(val glyph: Char) {
    /** Скрепка. */
    Attach('\uE000'),

    /** Крестик. */
    Close('\uE001'),

    /** Крестик в квадрате. */
    CloseSquare('\uE002'),

    /** Скачать. */
    Download('\uE003'),

    /** Фильтр. */
    Filter('\uE004'),

    /** Карта. */
    Map('\uE005'),

    /** Три точки. */
    More('\uE006'),

    /** Корзина. */
    Cart('\uE007'),

    /** Глаз (показать). */
    Visibility('\uE008'),

    /** Перечёркнутый глаз (скрыть). */
    VisibilityOff('\uE009'),

    /** Чат. */
    Chat('\uE00A'),

    /** Галочка. */
    Check('\uE00B'),

    /** Плюс. */
    Add('\uE00C'),

    /** Минус. */
    Minus('\uE00D'),

    /** Удалить (урна). */
    Delete('\uE00E'),

    /** Документ. */
    Docs('\uE00F'),

    /** Стрелка вниз. */
    Down('\uE010'),

    /** Стрелка влево. */
    Left('\uE011'),

    /** Микрофон. */
    Mic('\uE012'),

    /** Лупа. */
    Search('\uE013'),

    /** Отправить. */
    Send('\uE014'),

    /** Таббар: главная. */
    TabHome('\uE015'),

    /** Таббар: каталог. */
    TabCatalog('\uE016'),

    /** Таббар: проекты. */
    TabProjects('\uE017'),

    /** Таббар: профиль. */
    TabProfile('\uE018');
}

/**
 * Иконка из шрифта Matule. Размер не зависит от настройки размера шрифта в системе.
 *
 * @param icon какая иконка отображается.
 * @param modifier модификатор для внешних настроек (отступы, нажатие).
 * @param size размер иконки.
 * @param tint цвет иконки; по умолчанию цвет содержимого вокруг.
 */
@Composable
fun AppIcon(
    icon: MatuleIcon,
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    tint: Color = LocalContentColor.current
) {
    val sizeSp = with(LocalDensity.current) { size.toSp() }
    Text(
        text = icon.glyph.toString(),
        modifier = modifier,
        color = tint,
        style = TextStyle(
            fontFamily = MatuleIconsFontFamily,
            fontSize = sizeSp,
            lineHeight = sizeSp
        ),
        maxLines = 1,
        softWrap = false
    )
}
