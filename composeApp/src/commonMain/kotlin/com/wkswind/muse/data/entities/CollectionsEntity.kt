package com.wkswind.muse.data.entities

/**
 * 作品集实体类，对应数据库中的collections表
 * 存储作品集合信息，用于对作品进行分类管理
 */
data class CollectionsEntity(
    /** 作品集ID，主键 */
    val id: Int,
    /** 作品集名称 */
    val name: String?,
    /** 显示顺序 */
    val showOrder: Int?,
    /** 帖子数量 */
    val postsCount: Int?,
    /** 作品数量 */
    val worksCount: Int?,
    /** 在线数据 */
    val onlineData: String?,
    /** 作品集名称翻译 */
    val nameTr: String?
)