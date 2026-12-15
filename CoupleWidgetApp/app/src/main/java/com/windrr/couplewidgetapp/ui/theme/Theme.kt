package com.windrr.couplewidgetapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

private fun PlovePalette.lightScheme() = lightColorScheme(
    primary = accent, onPrimary = onAccent, secondary = accentText,
    background = bg, onBackground = textMain, surface = card, onSurface = textMain,
    onSurfaceVariant = textSub, error = deleteRed,
    inverseSurface = Color333, inverseOnSurface = card
)

private fun PlovePalette.darkScheme() = darkColorScheme(
    primary = accent, onPrimary = onAccent, secondary = accentText,
    background = bg, onBackground = textMain, surface = card, onSurface = textMain,
    onSurfaceVariant = textSub, error = deleteRed,
    inverseSurface = textMain, inverseOnSurface = bg
)

private val Color333 = androidx.compose.ui.graphics.Color(0xFF313033)

// 화면의 고정 색(Minimal*)과 Material 기본 컴포넌트가 같은 팔레트를 쓰도록 둘 다 여기서 정한다.
// 기기 배경화면 색(dynamic color)은 쓰지 않는다. 버튼 글자색이 기기마다 달라진다.
@Composable
fun CoupleWidgetAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val palette = if (darkTheme) DarkPlovePalette else LightPlovePalette
    CompositionLocalProvider(LocalPlovePalette provides palette) {
        MaterialTheme(
            colorScheme = if (darkTheme) palette.darkScheme() else palette.lightScheme(),
            typography = Typography,
            content = content
        )
    }
}
