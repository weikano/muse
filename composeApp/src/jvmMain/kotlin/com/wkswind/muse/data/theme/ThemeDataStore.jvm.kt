package com.wkswind.muse.data.theme

import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.PreferencesSerializer
import java.io.File
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers

// 实现createDataStore函数
actual fun createDataStore(): DataStore<Preferences> {
    // 在JVM/桌面平台，我们需要创建一个文件来存储DataStore数据
    val dataStoreFile = File(System.getProperty("user.home") + "/.muse/theme_preferences")
    
    // 确保目录存在
    dataStoreFile.parentFile?.mkdirs()
    
    // 创建DataStore实例，使用DataStoreFactory和PreferencesSerializer
    return DataStoreFactory.create(
        serializer = PreferencesSerializer,
        scope = CoroutineScope(Dispatchers.IO)
    ) { 
        dataStoreFile
    }
}