package com.wkswind.muse.data.database

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import com.wkswind.muse.data.entities.AuthorEntity

/**
 * 作者数据访问对象接口
 */
@Dao
interface AuthorDao {
    /**
     * 获取所有作者
     */
    @Query("SELECT * FROM authors")
    suspend fun getAllAuthors(): List<AuthorEntity>
    
    /**
     * 根据ID获取作者
     */
    @Query("SELECT * FROM authors WHERE id = :id")
    suspend fun getAuthorById(id: Int): AuthorEntity?
    
    /**
     * 获取作者分页数据（使用Paging 3）
     */
    @Query("SELECT * FROM authors")
    fun getAuthorsPagingSource(): PagingSource<Int, AuthorEntity>
    
    /**
     * 根据朝代获取作者
     */
    @Query("SELECT * FROM authors WHERE dynasty = :dynasty")
    suspend fun getAuthorsByDynasty(dynasty: String): List<AuthorEntity>
    
    /**
     * 根据朝代获取作者分页数据（使用Paging 3）
     */
    @Query("SELECT * FROM authors WHERE dynasty = :dynasty")
    fun getAuthorsByDynastyPagingSource(dynasty: String): PagingSource<Int, AuthorEntity>
}