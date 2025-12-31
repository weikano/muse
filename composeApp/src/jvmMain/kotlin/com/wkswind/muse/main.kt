package com.wkswind.muse

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.wkswind.muse.App

fun main() = application {
    val windowState = rememberWindowState()
    // 主题状态：true为深色主题，false为浅色主题
    val isDarkTheme = remember { mutableStateOf(false) }
    
    Window(
        onCloseRequest = ::exitApplication,
        title = "muse",
        state = windowState,
        undecorated = true
    ) {
        App(
            isDarkTheme = isDarkTheme.value,
            onThemeChange = { isDarkTheme.value = !isDarkTheme.value },
            onClose = ::exitApplication
        )
    }
}