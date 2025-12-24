package com.wkswind.muse.data.repository

import com.wkswind.muse.data.entities.WorksEntity

/**
 * 作品仓库接口，处理作品相关的数据库操作
 */
interface WorksRepository {
    /**
     * 获取所有作品
     */
    suspend fun getAllWorks(): List<WorksEntity>
    
    /**
     * 分页获取作品
     * @param page 页码，从1开始
     * @param pageSize 每页数量
     */
    suspend fun getWorks(page: Int, pageSize: Int): Pagination<WorksEntity>
    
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
     * 根据作者ID分页获取作品
     * @param authorId 作者ID
     * @param page 页码，从1开始
     * @param pageSize 每页数量
     */
    suspend fun getWorksByAuthorId(authorId: Int, page: Int, pageSize: Int): Pagination<WorksEntity>
    
    /**
     * 根据朝代获取作品
     * @param dynasty 朝代名称
     */
    suspend fun getWorksByDynasty(dynasty: String): List<WorksEntity>
    
    /**
     * 根据朝代分页获取作品
     * @param dynasty 朝代名称
     * @param page 页码，从1开始
     * @param pageSize 每页数量
     */
    suspend fun getWorksByDynasty(dynasty: String, page: Int, pageSize: Int): Pagination<WorksEntity>
}