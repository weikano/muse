package com.wkswind.muse.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 作品集实体类，对应数据库中的collections表
 * 存储作品集合信息，用于对作品进行分类管理
 */
@Entity(tableName = "collections")
data class CollectionsEntity(
    /** 作品集ID，主键 */
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    /** 作品集名称 */
    val name: String?,
    /** 显示顺序 */
    @ColumnInfo(name = "show_order")
    val showOrder: Int?,
    /** 帖子数量 */
    @ColumnInfo(name = "posts_count")
    val postsCount: Int?,
    /** 作品数量 */
    @ColumnInfo(name = "works_count")
    val worksCount: Int?,
    /** 在线数据 */
    @ColumnInfo(name = "online_data")
    val onlineData: String?,
    /** 作品集名称翻译 */
    @ColumnInfo(name = "name_tr")
    val nameTr: String?
)