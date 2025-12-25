package com.wkswind.muse.data.repository

import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import com.wkswind.muse.data.entities.DynastyEntity
import kotlinx.coroutines.flow.Flow

/**
 * 朝代仓库接口，处理朝代相关的数据库操作
 */
interface DynastyRepository {
    /**
     * 获取所有朝代
     */
    suspend fun getAllDynasties(): List<DynastyEntity>
    
    /**
     * 获取朝代分页数据（使用Paging 3）
     */
    fun getDynastiesPagingData(pagingConfig: PagingConfig = PagingConfig(pageSize = 20)): Flow<PagingData<DynastyEntity>>
    
    /**
     * 获取朝代分页数据源
     */
    fun getDynastiesPagingSource(): PagingSource<Int, DynastyEntity>
    
    /**
     * 根据ID获取朝代
     * @param id 朝代ID
     */
    suspend fun getDynastyById(id: Int): DynastyEntity?
}