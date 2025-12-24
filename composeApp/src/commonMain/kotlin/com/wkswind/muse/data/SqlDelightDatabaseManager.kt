package com.wkswind.muse.data

import com.wkswind.muse.data.entities.*
import com.wkswind.muse.data.repository.RepositoryManager

/**
 * SQLDelight数据库管理器的通用接口
 */
interface DatabaseManager {
    suspend fun getAllAuthors(): List<AuthorEntity>
    suspend fun getAuthorById(id: Int): AuthorEntity?
    suspend fun getAllDynasties(): List<DynastyEntity>
    suspend fun getAllWorks(): List<WorksEntity>
    suspend fun getWorksByAuthorId(authorId: Int): List<WorksEntity>
}

/**
 * 创建数据库管理器
 * @param context Android上下文，仅在Android平台使用
 */
expect fun createDatabaseManager(context: Any? = null): DatabaseManager

/**
 * 创建仓库管理器
 * @param context Android上下文，仅在Android平台使用
 */
expect fun createRepositoryManager(context: Any? = null): RepositoryManager