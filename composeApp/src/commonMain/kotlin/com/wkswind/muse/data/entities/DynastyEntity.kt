package com.wkswind.muse.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 朝代实体类，对应数据库中的dynasties表
 * 存储历史朝代信息
 */
@Entity(tableName = "dynasties")
data class DynastyEntity(
    /** 朝代ID，主键 */
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    /** 朝代名称 */
    val name: String?,
    /** 朝代简介 */
    val intro: String?,
    /** 该朝代作品总数 */
    @ColumnInfo(name = "works_count")
    val worksCount: Int?,
    /** 该朝代作者总数 */
    @ColumnInfo(name = "authors_count")
    val authorsCount: Int?,
    /** 朝代开始年份 */
    @ColumnInfo(name = "start_year")
    val startYear: Int?,
    /** 朝代结束年份 */
    @ColumnInfo(name = "end_year")
    val endYear: Int?,
    /** 远程ID */
    @ColumnInfo(name = "remote_id")
    val remoteId: String?,
    /** 朝代名称翻译 */
    @ColumnInfo(name = "name_tr")
    val nameTr: String?,
    /** 朝代简介翻译 */
    @ColumnInfo(name = "intro_tr")
    val introTr: String?
)