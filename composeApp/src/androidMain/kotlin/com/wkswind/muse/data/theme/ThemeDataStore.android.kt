package com.wkswind.muse.data.theme

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.wkswind.muse.MuseApplication

// 扩展属性，用于创建DataStore
private val MuseApplication.dataStore: DataStore<Preferences> by preferencesDataStore(name = "theme_preferences")

// 实现createDataStore函数
actual fun createDataStore(): DataStore<Preferences> {
    // 从应用程序上下文中获取DataStore
    return MuseApplication.context.dataStore
}