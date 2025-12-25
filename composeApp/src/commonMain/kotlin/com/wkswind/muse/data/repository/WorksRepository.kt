package com.wkswind.muse.data.repository

import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import com.wkswind.muse.data.entities.WorksEntity
import kotlinx.coroutines.flow.Flow

/**
 * 作品仓库接口，处理作品相关的数据库操作
 */
interface WorksRepository {
    /**
     * 获取所有作品
     */
    suspend fun getAllWorks(): List<WorksEntity>
    
    /**
     * 获取作品分页数据（使用Paging 3）
     */
    fun getWorksPagingData(pagingConfig: PagingConfig = PagingConfig(pageSize = 20)): Flow<PagingData<WorksEntity>>
    
    /**
     * 获取作品分页数据源
     */
    fun getWorksPagingSource(): PagingSource<Int, WorksEntity>
    
    /**
     * 根据ID获取作品
     * @param id 作品ID
     */
    suspend fun getWorksById(id: Int): WorksEntity?
    
    /**
     * 根据作者ID获取作品
     * @param authorId 作者ID
     */
    suspend fun getWorksByAuthorId(authorId: Int): List<WorksEntity>
    
    /**
     * 根据作者ID获取作品分页数据（使用Paging 3）
     * @param authorId 作者ID
     */
    fun getWorksByAuthorIdPagingData(authorId: Int, pagingConfig: PagingConfig = PagingConfig(pageSize = 20)): Flow<PagingData<WorksEntity>>
    
    /**
     * 根据作者ID获取作品分页数据源
     * @param authorId 作者ID
     */
    fun getWorksByAuthorIdPagingSource(authorId: Int): PagingSource<Int, WorksEntity>
    
    /**
     * 根据朝代获取作品
     * @param dynasty 朝代名称
     */
    suspend fun getWorksByDynasty(dynasty: String): List<WorksEntity>
    
    /**
     * 根据朝代获取作品分页数据（使用Paging 3）
     * @param dynasty 朝代名称
     */
    fun getWorksByDynastyPagingData(dynasty: String, pagingConfig: PagingConfig = PagingConfig(pageSize = 20)): Flow<PagingData<WorksEntity>>
    
    /**
     * 根据朝代获取作品分页数据源
     * @param dynasty 朝代名称
     */
    fun getWorksByDynastyPagingSource(dynasty: String): PagingSource<Int, WorksEntity>
}