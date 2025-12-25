package com.wkswind.muse.data.database

/**
 * 跨平台数据库管理器
 */
class DatabaseManager(
    private val roomDatabase: MuseRoomDatabase
) {
    /**
     * 获取作者数据访问对象
     */
    val authorDao: AuthorDao by lazy {
        roomDatabase.authorDao()
    }
    
    /**
     * 获取朝代数据访问对象
     */
    val dynastyDao: DynastyDao by lazy {
        roomDatabase.dynastyDao()
    }
    
    /**
     * 获取作品数据访问对象
     */
    val worksDao: WorksDao by lazy {
        roomDatabase.worksDao()
    }
}