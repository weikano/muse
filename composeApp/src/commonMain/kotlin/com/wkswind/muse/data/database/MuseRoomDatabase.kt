package com.wkswind.muse.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.wkswind.muse.data.entities.AuthorEntity
import com.wkswind.muse.data.entities.CollectionKindsEntity
import com.wkswind.muse.data.entities.CollectionsEntity
import com.wkswind.muse.data.entities.DynastyEntity
import com.wkswind.muse.data.entities.WorksEntity

/**
 * Room数据库类
 */
@Database(
    entities = [
        AuthorEntity::class,
        DynastyEntity::class,
        WorksEntity::class,
        CollectionsEntity::class,
        CollectionKindsEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class MuseRoomDatabase : RoomDatabase() {
    /**
     * 获取作者DAO
     */
    abstract fun authorDao(): AuthorDao
    
    /**
     * 获取朝代DAO
     */
    abstract fun dynastyDao(): DynastyDao
    
    /**
     * 获取作品DAO
     */
    abstract fun worksDao(): WorksDao
}

/**
 * 创建数据库构建器
 * @param context Android上下文，仅在Android平台使用
 */
expect fun createDatabaseBuilder(context: Any? = null): RoomDatabase.Builder<MuseRoomDatabase>