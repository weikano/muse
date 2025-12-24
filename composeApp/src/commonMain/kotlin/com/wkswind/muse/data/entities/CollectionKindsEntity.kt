package com.wkswind.muse.data.entities

/**
 * 集合类型实体类，对应数据库中的collection_kinds表
 * 存储作品集的分类信息
 */
data class CollectionKindsEntity(
    /** 集合类型ID，主键 */
    val id: Int,
    /** 显示顺序 */
    val showOrder: Int?,
    /** 集合类型名称 */
    val name: String?,
    /** 限制数量 */
    val limit: Int?,
    /** 集合类型名称翻译 */
    val nameTr: String?
)