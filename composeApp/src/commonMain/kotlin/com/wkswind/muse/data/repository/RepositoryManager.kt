package com.wkswind.muse.data.repository

/**
 * 仓库管理器接口，整合所有仓库接口
 */
interface RepositoryManager {
    /**
     * 获取作者仓库
     */
    fun authorRepository(): AuthorRepository
    
    /**
     * 获取朝代仓库
     */
    fun dynastyRepository(): DynastyRepository
    
    /**
     * 获取作品仓库
     */
    fun worksRepository(): WorksRepository
}