package com.wkswind.muse.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 作者实体类，对应数据库中的authors表
 * 存储诗词歌赋的作者信息
 */
@Entity(tableName = "authors")
data class AuthorEntity(
    /** 作者ID，主键 */
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    /** 作者姓名 */
    val name: String?,
    /** 作者简介 */
    val intro: String?,
    /** 引用次数 */
    @ColumnInfo(name = "quotes_count")
    val quotesCount: Int?,
    /** 查看次数 */
    @ColumnInfo(name = "views_count")
    val viewsCount: Int?,
    /** 朝代 */
    val dynasty: String?,
    /** 出生年份 */
    @ColumnInfo(name = "birth_year")
    val birthYear: String?,
    /** 去世年份 */
    @ColumnInfo(name = "death_year")
    val deathYear: String?,
    /** 更新时间 */
    @ColumnInfo(name = "updated_at")
    val updatedAt: String?,
    /** 百度百科链接 */
    @ColumnInfo(name = "baidu_wiki")
    val baiduWiki: String?,
    /** 远程ID */
    @ColumnInfo(name = "remote_id")
    val remoteId: String?,
    /** 作品总数 */
    @ColumnInfo(name = "works_count")
    val worksCount: Int?,
    /** 诗作品数量 */
    @ColumnInfo(name = "works_shi_count")
    val worksShiCount: Int?,
    /** 词作品数量 */
    @ColumnInfo(name = "works_ci_count")
    val worksCiCount: Int?,
    /** 文作品数量 */
    @ColumnInfo(name = "works_wen_count")
    val worksWenCount: Int?,
    /** 曲作品数量 */
    @ColumnInfo(name = "works_qu_count")
    val worksQuCount: Int?,
    /** 赋作品数量 */
    @ColumnInfo(name = "works_fu_count")
    val worksFuCount: Int?,
    /** 姓名翻译 */
    @ColumnInfo(name = "name_tr")
    val nameTr: String?,
    /** 简介翻译 */
    @ColumnInfo(name = "intro_tr")
    val introTr: String?,
    /** 朝代翻译 */
    @ColumnInfo(name = "dynasty_tr")
    val dynastyTr: String?
)