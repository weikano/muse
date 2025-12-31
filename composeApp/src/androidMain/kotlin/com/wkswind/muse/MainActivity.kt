package com.wkswind.muse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.tooling.preview.Preview
import com.wkswind.muse.data.theme.ThemeManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            // 使用ThemeManager的主题状态
            val isDarkTheme by remember {
                ThemeManager.isDarkTheme
            }.collectAsState()
            
            App(
                isDarkTheme = isDarkTheme,
                onThemeChange = { ThemeManager.toggleTheme() },
                onClose = { finish() }
            )
        }
    }
}