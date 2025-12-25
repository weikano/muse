package com.wkswind.muse.data.database

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import com.wkswind.muse.data.entities.DynastyEntity

/**
 * 朝代数据访问对象接口
 */
@Dao
interface DynastyDao {
    /**
     * 获取所有朝代
     */
    @Query("SELECT * FROM dynasties")
    suspend fun getAllDynasties(): List<DynastyEntity>
    
    /**
     * 根据ID获取朝代
     */
    @Query("SELECT * FROM dynasties WHERE id = :id")
    suspend fun getDynastyById(id: Int): DynastyEntity?
    
    /**
     * 获取朝代分页数据（使用Paging 3）
     */
    @Query("SELECT * FROM dynasties")
    fun getDynastiesPagingSource(): PagingSource<Int, DynastyEntity>
}