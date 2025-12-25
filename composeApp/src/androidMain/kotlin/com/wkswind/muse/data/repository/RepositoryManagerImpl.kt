package com.wkswind.muse.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import com.wkswind.muse.data.database.AuthorDao
import com.wkswind.muse.data.database.DatabaseManager
import com.wkswind.muse.data.database.DynastyDao
import com.wkswind.muse.data.database.WorksDao
import com.wkswind.muse.data.entities.AuthorEntity
import com.wkswind.muse.data.entities.DynastyEntity
import com.wkswind.muse.data.entities.WorksEntity
import kotlinx.coroutines.flow.Flow

/**
 * 仓库管理器的Android平台实现
 */
class RepositoryManagerImpl(private val databaseManager: DatabaseManager) : RepositoryManager {
    /**
     * 获取作者仓库
     */
    override fun authorRepository(): AuthorRepository {
        return AuthorRepositoryImpl(databaseManager.authorDao)
    }
    
    /**
     * 获取朝代仓库
     */
    override fun dynastyRepository(): DynastyRepository {
        return DynastyRepositoryImpl(databaseManager.dynastyDao)
    }
    
    /**
     * 获取作品仓库
     */
    override fun worksRepository(): WorksRepository {
        return WorksRepositoryImpl(databaseManager.worksDao)
    }
}

/**
 * 作者仓库的Android平台实现
 */
class AuthorRepositoryImpl(private val authorDao: AuthorDao) : AuthorRepository {
    /**
     * 获取所有作者
     */
    override suspend fun getAllAuthors(): List<AuthorEntity> {
        return authorDao.getAllAuthors()
    }
    
    /**
     * 根据ID获取作者
     */
    override suspend fun getAuthorById(id: Int): AuthorEntity? {
        return authorDao.getAuthorById(id)
    }
    
    /**
     * 获取作者分页数据（使用Paging 3）
     */
    override fun getAuthorsPagingData(pagingConfig: PagingConfig): Flow<PagingData<AuthorEntity>> {
        return Pager(pagingConfig) {
            getAuthorsPagingSource()
        }.flow
    }
    
    /**
     * 获取作者分页数据源
     */
    override fun getAuthorsPagingSource(): PagingSource<Int, AuthorEntity> {
        return authorDao.getAuthorsPagingSource()
    }
    
    /**
     * 根据朝代获取作者
     */
    override suspend fun getAuthorsByDynasty(dynasty: String): List<AuthorEntity> {
        return authorDao.getAuthorsByDynasty(dynasty)
    }
}

/**
 * 朝代仓库的Android平台实现
 */
class DynastyRepositoryImpl(private val dynastyDao: DynastyDao) : DynastyRepository {
    /**
     * 获取所有朝代
     */
    override suspend fun getAllDynasties(): List<DynastyEntity> {
        return dynastyDao.getAllDynasties()
    }
    
    /**
     * 获取朝代分页数据（使用Paging 3）
     */
    override fun getDynastiesPagingData(pagingConfig: PagingConfig): Flow<PagingData<DynastyEntity>> {
        return Pager(pagingConfig) {
            getDynastiesPagingSource()
        }.flow
    }
    
    /**
     * 获取朝代分页数据源
     */
    override fun getDynastiesPagingSource(): PagingSource<Int, DynastyEntity> {
        return dynastyDao.getDynastiesPagingSource()
    }
    
    /**
     * 根据ID获取朝代
     */
    override suspend fun getDynastyById(id: Int): DynastyEntity? {
        return dynastyDao.getDynastyById(id)
    }
}

/**
 * 作品仓库的Android平台实现
 */
class WorksRepositoryImpl(private val worksDao: WorksDao) : WorksRepository {
    /**
     * 获取所有作品
     */
    override suspend fun getAllWorks(): List<WorksEntity> {
        return worksDao.getAllWorks()
    }
    
    /**
     * 根据作者ID获取作品
     */
    override suspend fun getWorksByAuthorId(authorId: Int): List<WorksEntity> {
        return worksDao.getWorksByAuthorId(authorId)
    }
    
    /**
     * 获取作品分页数据（使用Paging 3）
     */
    override fun getWorksPagingData(pagingConfig: PagingConfig): Flow<PagingData<WorksEntity>> {
        return Pager(pagingConfig) {
            getWorksPagingSource()
        }.flow
    }
    
    /**
     * 获取作品分页数据源
     */
    override fun getWorksPagingSource(): PagingSource<Int, WorksEntity> {
        return worksDao.getWorksPagingSource()
    }
    
    /**
     * 根据作者ID获取作品分页数据（使用Paging 3）
     */
    override fun getWorksByAuthorIdPagingData(authorId: Int, pagingConfig: PagingConfig): Flow<PagingData<WorksEntity>> {
        return Pager(pagingConfig) {
            getWorksByAuthorIdPagingSource(authorId)
        }.flow
    }
    
    /**
     * 根据作者ID获取作品分页数据源
     */
    override fun getWorksByAuthorIdPagingSource(authorId: Int): PagingSource<Int, WorksEntity> {
        return worksDao.getWorksByAuthorIdPagingSource(authorId)
    }
    
    /**
     * 根据朝代获取作品分页数据（使用Paging 3）
     */
    override fun getWorksByDynastyPagingData(dynasty: String, pagingConfig: PagingConfig): Flow<PagingData<WorksEntity>> {
        return Pager(pagingConfig) {
            getWorksByDynastyPagingSource(dynasty)
        }.flow
    }
    
    /**
     * 根据朝代获取作品分页数据源
     */
    override fun getWorksByDynastyPagingSource(dynasty: String): PagingSource<Int, WorksEntity> {
        return worksDao.getWorksByDynastyPagingSource(dynasty)
    }
    
    /**
     * 根据ID获取作品
     */
    override suspend fun getWorksById(id: Int): WorksEntity? {
        return worksDao.getWorksById(id)
    }
    
    /**
     * 根据朝代获取作品
     */
    override suspend fun getWorksByDynasty(dynasty: String): List<WorksEntity> {
        return worksDao.getWorksByDynasty(dynasty)
    }
}