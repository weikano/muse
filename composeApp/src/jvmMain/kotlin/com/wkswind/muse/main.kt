package com.wkswind.muse

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.wkswind.muse.data.theme.ThemeManager

fun main() = application {
    val windowState = rememberWindowState()
    
    Window(
        onCloseRequest = ::exitApplication,
        title = "muse",
        state = windowState,
        undecorated = true
    ) {
        val isDarkTheme by remember {
            ThemeManager.isDarkTheme
        }.collectAsState()
        
        App(
            isDarkTheme = isDarkTheme,
            onThemeChange = { ThemeManager.toggleTheme() },
            onClose = ::exitApplication
        )
    }
}