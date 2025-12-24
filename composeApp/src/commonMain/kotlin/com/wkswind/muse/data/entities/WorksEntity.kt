package com.wkswind.muse.data.entities

/**
 * 作品实体类，对应数据库中的works表
 * 存储诗词歌赋等文学作品信息
 */
data class WorksEntity(
    /** 作品ID，主键 */
    val id: Int,
    /** 作品标题 */
    val title: String?,
    /** 显示顺序 */
    val showOrder: Int?,
    /** 帖子数量 */
    val postsCount: Int?,
    /** 作者作品数量 */
    val authorWorksCount: Int?,
    /** 引用次数 */
    val quotesCount: Int?,
    /** 收藏次数 */
    val collectionsCount: Int?,
    /** 作者姓名 */
    val author: String?,
    /** 作者描述 */
    val authorDesc: String?,
    /** 作者ID，外键，关联authors表的id字段 */
    val authorId: Int?,
    /** 作者远程ID */
    val authorRemoteId: String?,
    /** 朝代 */
    val dynasty: String?,
    /** 作品类型：shi(诗), ci(词), qu(曲), fu(赋), wen(文) */
    val kind: String?,
    /** 作品类型中文名称 */
    val kindCn: String?,
    /** 百度百科链接 */
    val baiduWiki: String?,
    /** 前言 */
    val foreword: String?,
    /** 作品内容 */
    val content: String?,
    /** 作品简介 */
    val intro: String?,
    /** 注释 */
    val annotation: String?,
    /** 翻译 */
    val translation: String?,
    /** 赏析 */
    val appreciations: String?,
    /** 名家点评 */
    val masterComment: String?,
    /** 布局方式 */
    val layout: String?,
    /** 高亮时间 */
    val highlightedAt: Int?,
    /** 远程ID */
    val remoteId: String?,
    /** 标题翻译 */
    val titleTr: String?,
    /** 作者翻译 */
    val authorTr: String?,
    /** 作者描述翻译 */
    val authorDescTr: String?,
    /** 朝代翻译 */
    val dynastyTr: String?,
    /** 作品类型中文名称翻译 */
    val kindCnTr: String?,
    /** 前言翻译 */
    val forewordTr: String?,
    /** 作品内容翻译 */
    val contentTr: String?,
    /** 作品简介翻译 */
    val introTr: String?,
    /** 注释翻译 */
    val annotationTr: String?,
    /** 翻译的翻译 */
    val translationTr: String?,
    /** 名家点评翻译 */
    val masterCommentTr: String?,
    /** 赏析翻译 */
    val appreciationsTr: String?
)