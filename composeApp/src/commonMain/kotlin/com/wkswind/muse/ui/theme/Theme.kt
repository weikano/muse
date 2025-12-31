package com.wkswind.muse.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 定义语义化颜色
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF6200EE),
    primaryContainer = Color(0xFFE7DFF9),
    secondary = Color(0xFF03DAC6),
    secondaryContainer = Color(0xFF9CF4EB),
    background = Color(0xFFF9F9F9),
    surface = Color(0xFFFFFFFF),
    error = Color(0xFFB00020),
    onPrimary = Color(0xFFFFFFFF),
    onPrimaryContainer = Color(0xFF1B004B),
    onSecondary = Color(0xFF000000),
    onSecondaryContainer = Color(0xFF001F1C),
    onBackground = Color(0xFF121212),
    onSurface = Color(0xFF121212),
    onError = Color(0xFFFFFFFF),
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFBB86FC),
    primaryContainer = Color(0xFF3700B3),
    secondary = Color(0xFF03DAC6),
    secondaryContainer = Color(0xFF03DAC6),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    error = Color(0xFFCF6679),
    onPrimary = Color(0xFF000000),
    onPrimaryContainer = Color(0xFFE7DFF9),
    onSecondary = Color(0xFF000000),
    onSecondaryContainer = Color(0xFF03DAC6),
    onBackground = Color(0xFFF9F9F9),
    onSurface = Color(0xFFF9F9F9),
    onError = Color(0xFF000000),
)

@Composable
fun AppTheme(
    useDarkTheme: Boolean = false, // 支持动态切换主题
    content: @Composable () -> Unit
) {
    // 简化的黑白主题配色
    val colorScheme = if (useDarkTheme) {
        // 夜间主题：黑色背景，白色文字，适配墨水屏
        darkColorScheme(
            primary = Color(0xFF808080), // 灰色
            primaryContainer = Color(0xFF404040), // 深灰色
            secondary = Color(0xFFA0A0A0), // 浅灰色
            secondaryContainer = Color(0xFF606060), // 中灰色
            background = Color(0xFF000000), // 黑色
            surface = Color(0xFF202020), // 深灰色
            error = Color(0xFF808080), // 灰色
            onPrimary = Color(0xFFFFFFFF), // 白色
            onPrimaryContainer = Color(0xFFFFFFFF), // 白色
            onSecondary = Color(0xFFFFFFFF), // 白色
            onSecondaryContainer = Color(0xFFFFFFFF), // 白色
            onBackground = Color(0xFFFFFFFF), // 白色
            onSurface = Color(0xFFFFFFFF), // 白色
            onError = Color(0xFFFFFFFF), // 白色
        )
    } else {
        // 日间主题：白色背景，黑色文字
        lightColorScheme(
            primary = Color(0xFF6200EE),
            background = Color(0xFFFFFFFF),
            surface = Color(0xFFFFFFFF),
            onPrimary = Color(0xFFFFFFFF),
            onBackground = Color(0xFF121212),
            onSurface = Color(0xFF121212),
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}