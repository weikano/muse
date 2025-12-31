package com.wkswind.muse.data.theme

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit

/**
 * ThemeDataStore interface for managing theme preferences in KMP
 */

// 1. 定义 expect 函数
expect fun createDataStore(): DataStore<Preferences>

// 2. 为了方便业务调用，可以封装一个管理类
object ThemeDataStore {
    private val DARK_THEME_KEY = booleanPreferencesKey("dark_theme")
    
    // 延迟初始化，确保在具体平台调用时才创建
    private val dataStore: DataStore<Preferences> by lazy {
        createDataStore()
    }
    
    /**
     * Flow of dark theme state
     */
    val isDarkTheme: Flow<Boolean> = dataStore.data
        .map { preferences ->
            preferences[DARK_THEME_KEY] ?: false
        }

    /**
     * Set dark theme state
     */
    suspend fun setDarkTheme(isDark: Boolean) {
        dataStore.edit { preferences ->
            preferences[DARK_THEME_KEY] = isDark
        }
    }
}