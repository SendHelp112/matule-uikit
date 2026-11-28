package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.ui.cornerRadius
import com.example.uikit.ui.headlineMedium
import com.example.uikit.ui.inputStroke

/**
 * Сервис, через который можно войти.
 *
 * @param title название сервиса в тексте кнопки.
 * @param logoColor цвет фона логотипа.
 * @param logoLetter буква или буквы на логотипе.
 * @param logoLetterColor цвет букв на логотипе.
 */
enum class SocialBrand(
    val title: String,
    val logoColor: Color,
    val logoLetter: String,
    val logoLetterColor: Color
) {
    /** ВКонтакте. */
    VK("VK", Color(0xFF0077FF), "VK", Color.White),

    /** Яндекс. */
    Yandex("Yandex", Color(0xFFFFCC00), "Я", Color.Black)
}

/**
 * Кнопка входа через соцсеть: белая, с обводкой, логотип и текст по центру.
 *
 * @param brand сервис, через который выполняется вход.
 * @param onClick вызывается при нажатии.
 * @param modifier модификатор для внешних настроек (отступы, ширина).
 * @param text текст кнопки; по умолчанию «Войти с <название сервиса>».
 */
@Composable
fun AppSocialButton(
    brand: SocialBrand,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String = "Войти с ${brand.title}"
) {
    val shape = RoundedCornerShape(cornerRadius)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(shape)
            .background(Color.White)
            .border(1.dp, inputStroke, shape)
            .clickable(role = Role.Button, onClick = onClick),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(brand.logoColor),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = brand.logoLetter,
                style = headlineMedium.copy(fontSize = 14.sp, fontWeight = FontWeight.Bold),
                color = brand.logoLetterColor
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = text, style = headlineMedium, color = Color.Black)
    }
}

@Preview(showBackground = true)
@Composable
private fun AppSocialButtonPreview() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        AppSocialButton(brand = SocialBrand.VK, onClick = {}, modifier = Modifier.width(180.dp))
        AppSocialButton(brand = SocialBrand.Yandex, onClick = {}, modifier = Modifier.width(180.dp))
    }
}