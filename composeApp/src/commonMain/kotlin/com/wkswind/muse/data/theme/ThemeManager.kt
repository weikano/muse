package com.wkswind.muse.data.theme

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

// 提供一个全局的ThemeManager单例
object ThemeManager {
    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: MutableStateFlow<Boolean>
        get() = _isDarkTheme

    init {
        // 初始化时从DataStore加载主题设置
        CoroutineScope(Dispatchers.Default).launch {
            ThemeDataStore.isDarkTheme.collect {
                _isDarkTheme.value = it
            }
        }
    }

    fun toggleTheme() {
        val newTheme = !_isDarkTheme.value
        _isDarkTheme.value = newTheme
        CoroutineScope(Dispatchers.Default).launch {
            ThemeDataStore.setDarkTheme(newTheme)
        }
    }

    fun setDarkTheme(enabled: Boolean) {
        _isDarkTheme.value = enabled
        CoroutineScope(Dispatchers.Default).launch {
            ThemeDataStore.setDarkTheme(enabled)
        }
    }
}