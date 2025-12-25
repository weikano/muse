package com.wkswind.muse.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 集合类型实体类，对应数据库中的collection_kinds表
 * 存储作品集的分类信息
 */
@Entity(tableName = "collection_kinds")
data class CollectionKindsEntity(
    /** 集合类型ID，主键 */
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    /** 显示顺序 */
    @ColumnInfo(name = "show_order")
    val showOrder: Int?,
    /** 集合类型名称 */
    val name: String?,
    /** 限制数量 */
    val limit: Int?,
    /** 集合类型名称翻译 */
    @ColumnInfo(name = "name_tr")
    val nameTr: String?
)