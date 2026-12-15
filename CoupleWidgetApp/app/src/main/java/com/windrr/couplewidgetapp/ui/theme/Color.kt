package com.windrr.couplewidgetapp.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class PlovePalette(
    val bg: Color,
    val card: Color,
    val textMain: Color,
    val textSub: Color,
    val accent: Color, // 버튼·강조 배경
    val onAccent: Color, // accent 배경 위 글자 (대비 4.5:1 이상)
    val accentText: Color, // bg·card 위 분홍 글자·아이콘 (대비 4.5:1 이상)
    val accentLight: Color, // 연한 분홍 배경 (배지·스와치)
    val deleteRed: Color,
    val snackbarAction: Color // 스낵바(반전 배경) 위 액션 글자
)

val LightPlovePalette = PlovePalette(
    bg = Color(0xFFF7F8F9),
    card = Color.White,
    textMain = Color(0xFF333333),
    textSub = Color(0xFF6E6E6E),
    accent = Color(0xFF9E5A64),
    onAccent = Color.White,
    accentText = Color(0xFF9E5A64),
    accentLight = Color(0xFFF8F0F1),
    deleteRed = Color(0xFFE57373),
    snackbarAction = Color(0xFFDDA6AE)
)

val DarkPlovePalette = PlovePalette(
    bg = Color(0xFF141213),
    card = Color(0xFF221E20),
    textMain = Color(0xFFEDE7E8),
    textSub = Color(0xFFB5ABAD),
    accent = Color(0xFFC48B93),
    onAccent = Color(0xFF2A1F21),
    accentText = Color(0xFFDDA6AE),
    accentLight = Color(0xFF3A2A2E),
    deleteRed = Color(0xFFE57373),
    snackbarAction = Color(0xFF7E4450)
)

val LocalPlovePalette = staticCompositionLocalOf { LightPlovePalette }

val MinimalBgColor: Color
    @Composable @ReadOnlyComposable get() = LocalPlovePalette.current.bg
val MinimalCardColor: Color
    @Composable @ReadOnlyComposable get() = LocalPlovePalette.current.card
val MinimalTextMain: Color
    @Composable @ReadOnlyComposable get() = LocalPlovePalette.current.textMain
val MinimalTextSub: Color
    @Composable @ReadOnlyComposable get() = LocalPlovePalette.current.textSub
val MinimalAccent: Color
    @Composable @ReadOnlyComposable get() = LocalPlovePalette.current.accent
val MinimalOnAccent: Color
    @Composable @ReadOnlyComposable get() = LocalPlovePalette.current.onAccent
val MinimalAccentText: Color
    @Composable @ReadOnlyComposable get() = LocalPlovePalette.current.accentText
val MinimalAccentLight: Color
    @Composable @ReadOnlyComposable get() = LocalPlovePalette.current.accentLight
val MinimalDeleteRed: Color
    @Composable @ReadOnlyComposable get() = LocalPlovePalette.current.deleteRed
val MinimalSnackbarAction: Color
    @Composable @ReadOnlyComposable get() = LocalPlovePalette.current.snackbarAction
