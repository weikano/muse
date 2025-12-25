package com.wkswind.muse.data.database

import androidx.room.Room
import androidx.room.RoomDatabase
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream

/**
 * JVM平台的数据库构建器实现
 */
actual fun createDatabaseBuilder(context: Any?): RoomDatabase.Builder<MuseRoomDatabase> {
    // 使用用户主目录作为数据库路径，更持久
    val dbDir = File(System.getProperty("user.home"), ".muse/database")
    if (!dbDir.exists()) {
        dbDir.mkdirs()
    }
    
    val dbFile = File(dbDir, "xcz_150.db")
    
    // 复制数据库文件
    copyDatabaseFromResources(dbFile)
    
    return Room.databaseBuilder<MuseRoomDatabase>(
        name = dbFile.absolutePath
    )
}

/**
 * 从resources目录复制数据库文件到目标位置
 */
private fun copyDatabaseFromResources(dbFile: File) {
    // 如果数据库文件已存在，则跳过复制
    if (dbFile.exists()) {
        return
    }
    
    try {
        // 从resources目录读取数据库文件
        val inputStream: InputStream = object {}.javaClass.classLoader.getResourceAsStream("xcz_150.db")
            ?: throw IOException("无法找到数据库文件: xcz_150.db")
        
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
        throw RuntimeException("Failed to copy database from resources", e)
    }
}