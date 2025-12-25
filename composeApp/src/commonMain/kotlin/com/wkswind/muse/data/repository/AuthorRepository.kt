package com.wkswind.muse.data.repository

import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import com.wkswind.muse.data.entities.AuthorEntity
import kotlinx.coroutines.flow.Flow

/**
 * 作者仓库接口，处理作者相关的数据库操作
 */
interface AuthorRepository {
    /**
     * 获取所有作者
     */
    suspend fun getAllAuthors(): List<AuthorEntity>
    
    /**
     * 获取作者分页数据（使用Paging 3）
     */
    fun getAuthorsPagingData(pagingConfig: PagingConfig = PagingConfig(pageSize = 20)): Flow<PagingData<AuthorEntity>>
    
    /**
     * 获取作者分页数据源
     */
    fun getAuthorsPagingSource(): PagingSource<Int, AuthorEntity>
    
    /**
     * 根据ID获取作者
     * @param id 作者ID
     */
    suspend fun getAuthorById(id: Int): AuthorEntity?
    
    /**
     * 根据朝代获取作者
     * @param dynasty 朝代名称
     */
    suspend fun getAuthorsByDynasty(dynasty: String): List<AuthorEntity>
}