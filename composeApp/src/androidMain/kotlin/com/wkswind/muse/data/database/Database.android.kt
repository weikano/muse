package com.wkswind.muse.data.database

import android.content.Context
import android.database.sqlite.SQLiteException
import androidx.room.Room
import androidx.room.RoomDatabase
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream

/**
 * Android平台的数据库构建器实现
 */
actual fun createDatabaseBuilder(context: Any?): RoomDatabase.Builder<MuseRoomDatabase> {
    require(context is Context) { "Android平台需要Context参数" }
    val appContext = context.applicationContext
    
    // 复制数据库文件
    copyDatabaseFromAssets(appContext)
    
    val dbFile = appContext.getDatabasePath("xcz_150.db")
    return Room.databaseBuilder<MuseRoomDatabase>(
        context = appContext,
        name = dbFile.absolutePath
    )
}

/**
 * 从Assets目录复制数据库文件到设备内部存储
 */
private fun copyDatabaseFromAssets(context: Context) {
    val dbFile = context.getDatabasePath("xcz_150.db")
    
    // 如果数据库文件已存在，则跳过复制
    if (dbFile.exists()) {
        return
    }
    
    // 创建数据库目录
    dbFile.parentFile?.let { parentDir ->
        if (!parentDir.exists()) {
            parentDir.mkdirs()
        }
    }
    
    try {
        // 从Assets目录读取数据库文件
        val inputStream: InputStream = context.assets.open("xcz_150.db")
        val outputStream: OutputStream = FileOutputStream(dbFile)
        
        // 执行复制操作
        val buffer = ByteArray(1024 * 1024) // 1MB缓冲区
        var length: Int
        while (inputStream.read(buffer).also { length = it } > 0) {
            outputStream.write(buffer, 0, length)
        }
        
        // 关闭流
        outputStream.flush()
        outputStream.close()
        inputStream.close()
    } catch (e: IOException) {
        // 复制失败，删除不完整的数据库文件
        dbFile.delete()
        throw SQLiteException("Failed to copy database from assets", e)
    }
}