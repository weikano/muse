package com.wkswind.muse.data.repository

import com.wkswind.muse.data.entities.DynastyEntity

/**
 * 朝代仓库接口，处理朝代相关的数据库操作
 */
interface DynastyRepository {
    /**
     * 获取所有朝代
     */
    suspend fun getAllDynasties(): List<DynastyEntity>
    
    /**
     * 分页获取朝代
     * @param page 页码，从1开始
     * @param pageSize 每页数量
     */
    suspend fun getDynasties(page: Int, pageSize: Int): Pagination<DynastyEntity>
    
    /**
     * 根据ID获取朝代
     * @param id 朝代ID
     */
    suspend fun getDynastyById(id: Int): DynastyEntity?
}