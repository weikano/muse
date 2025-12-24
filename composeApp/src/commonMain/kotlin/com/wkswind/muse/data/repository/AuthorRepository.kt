package com.wkswind.muse.data.repository

import com.wkswind.muse.data.entities.AuthorEntity

/**
 * 作者仓库接口，处理作者相关的数据库操作
 */
interface AuthorRepository {
    /**
     * 获取所有作者
     */
    suspend fun getAllAuthors(): List<AuthorEntity>
    
    /**
     * 分页获取作者
     * @param page 页码，从1开始
     * @param pageSize 每页数量
     */
    suspend fun getAuthors(page: Int, pageSize: Int): Pagination<AuthorEntity>
    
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