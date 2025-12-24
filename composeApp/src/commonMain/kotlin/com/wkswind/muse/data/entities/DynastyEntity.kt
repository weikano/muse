package com.wkswind.muse.data.entities

/**
 * 朝代实体类，对应数据库中的dynasties表
 * 存储历史朝代信息
 */
data class DynastyEntity(
    /** 朝代ID，主键 */
    val id: Int,
    /** 朝代名称 */
    val name: String?,
    /** 朝代简介 */
    val intro: String?,
    /** 该朝代作品总数 */
    val worksCount: Int?,
    /** 该朝代作者总数 */
    val authorsCount: Int?,
    /** 朝代开始年份 */
    val startYear: Int?,
    /** 朝代结束年份 */
    val endYear: Int?,
    /** 远程ID */
    val remoteId: String?,
    /** 朝代名称翻译 */
    val nameTr: String?,
    /** 朝代简介翻译 */
    val introTr: String?
)