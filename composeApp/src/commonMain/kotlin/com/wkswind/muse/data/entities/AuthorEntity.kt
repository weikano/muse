package com.wkswind.muse.data.entities

/**
 * 作者实体类，对应数据库中的authors表
 * 存储诗词歌赋的作者信息
 */
data class AuthorEntity(
    /** 作者ID，主键 */
    val id: Int,
    /** 作者姓名 */
    val name: String?,
    /** 作者简介 */
    val intro: String?,
    /** 引用次数 */
    val quotesCount: Int?,
    /** 查看次数 */
    val viewsCount: Int?,
    /** 朝代 */
    val dynasty: String?,
    /** 出生年份 */
    val birthYear: String?,
    /** 去世年份 */
    val deathYear: String?,
    /** 更新时间 */
    val updatedAt: String?,
    /** 百度百科链接 */
    val baiduWiki: String?,
    /** 远程ID */
    val remoteId: String?,
    /** 作品总数 */
    val worksCount: Int?,
    /** 诗作品数量 */
    val worksShiCount: Int?,
    /** 词作品数量 */
    val worksCiCount: Int?,
    /** 文作品数量 */
    val worksWenCount: Int?,
    /** 曲作品数量 */
    val worksQuCount: Int?,
    /** 赋作品数量 */
    val worksFuCount: Int?,
    /** 姓名翻译 */
    val nameTr: String?,
    /** 简介翻译 */
    val introTr: String?,
    /** 朝代翻译 */
    val dynastyTr: String?
)