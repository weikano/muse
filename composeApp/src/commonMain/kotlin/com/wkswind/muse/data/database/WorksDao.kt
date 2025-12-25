package com.wkswind.muse.data.database

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import com.wkswind.muse.data.entities.WorksEntity

/**
 * 作品数据访问对象接口
 */
@Dao
interface WorksDao {
    /**
     * 获取所有作品
     */
    @Query("SELECT * FROM works")
    suspend fun getAllWorks(): List<WorksEntity>
    
    /**
     * 根据作者ID获取作品
     */
    @Query("SELECT * FROM works WHERE author_id = :authorId")
    suspend fun getWorksByAuthorId(authorId: Int): List<WorksEntity>
    
    /**
     * 根据ID获取作品
     */
    @Query("SELECT * FROM works WHERE id = :id")
    suspend fun getWorksById(id: Int): WorksEntity?
    
    /**
     * 获取作品分页数据（使用Paging 3）
     */
    @Query("SELECT * FROM works")
    fun getWorksPagingSource(): PagingSource<Int, WorksEntity>
    
    /**
     * 根据作者ID获取作品分页数据（使用Paging 3）
     */
    @Query("SELECT * FROM works WHERE author_id = :authorId")
    fun getWorksByAuthorIdPagingSource(authorId: Int): PagingSource<Int, WorksEntity>
    
    /**
     * 根据朝代获取作品
     */
    @Query("SELECT * FROM works WHERE dynasty = :dynasty")
    suspend fun getWorksByDynasty(dynasty: String): List<WorksEntity>
    
    /**
     * 根据朝代获取作品分页数据（使用Paging 3）
     */
    @Query("SELECT * FROM works WHERE dynasty = :dynasty")
    fun getWorksByDynastyPagingSource(dynasty: String): PagingSource<Int, WorksEntity>
}