package com.wkswind.muse.data.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 作品实体类，对应数据库中的works表
 * 存储诗词歌赋等文学作品信息
 */
@Entity(tableName = "works")
data class WorksEntity(
    /** 作品ID，主键 */
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    /** 作品标题 */
    val title: String?,
    /** 显示顺序 */
    @ColumnInfo(name = "show_order")
    val showOrder: Int?,
    /** 帖子数量 */
    @ColumnInfo(name = "posts_count")
    val postsCount: Int?,
    /** 作者作品数量 */
    @ColumnInfo(name = "author_works_count")
    val authorWorksCount: Int?,
    /** 引用次数 */
    @ColumnInfo(name = "quotes_count")
    val quotesCount: Int?,
    /** 收藏次数 */
    @ColumnInfo(name = "collections_count")
    val collectionsCount: Int?,
    /** 作者姓名 */
    val author: String?,
    /** 作者描述 */
    @ColumnInfo(name = "author_desc")
    val authorDesc: String?,
    /** 作者ID，外键，关联authors表的id字段 */
    @ColumnInfo(name = "author_id")
    val authorId: Int?,
    /** 作者远程ID */
    @ColumnInfo(name = "author_remote_id")
    val authorRemoteId: String?,
    /** 朝代 */
    val dynasty: String?,
    /** 作品类型：shi(诗), ci(词), qu(曲), fu(赋), wen(文) */
    val kind: String?,
    /** 作品类型中文名称 */
    @ColumnInfo(name = "kind_cn")
    val kindCn: String?,
    /** 百度百科链接 */
    @ColumnInfo(name = "baidu_wiki")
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
    @ColumnInfo(name = "master_comment")
    val masterComment: String?,
    /** 布局方式 */
    val layout: String?,
    /** 高亮时间 */
    @ColumnInfo(name = "highlighted_at")
    val highlightedAt: Int?,
    /** 远程ID */
    @ColumnInfo(name = "remote_id")
    val remoteId: String?,
    /** 标题翻译 */
    @ColumnInfo(name = "title_tr")
    val titleTr: String?,
    /** 作者翻译 */
    @ColumnInfo(name = "author_tr")
    val authorTr: String?,
    /** 作者描述翻译 */
    @ColumnInfo(name = "author_desc_tr")
    val authorDescTr: String?,
    /** 朝代翻译 */
    @ColumnInfo(name = "dynasty_tr")
    val dynastyTr: String?,
    /** 作品类型中文名称翻译 */
    @ColumnInfo(name = "kind_cn_tr")
    val kindCnTr: String?,
    /** 前言翻译 */
    @ColumnInfo(name = "foreword_tr")
    val forewordTr: String?,
    /** 作品内容翻译 */
    @ColumnInfo(name = "content_tr")
    val contentTr: String?,
    /** 作品简介翻译 */
    @ColumnInfo(name = "intro_tr")
    val introTr: String?,
    /** 注释翻译 */
    @ColumnInfo(name = "annotation_tr")
    val annotationTr: String?,
    /** 翻译的翻译 */
    @ColumnInfo(name = "translation_tr")
    val translationTr: String?,
    /** 名家点评翻译 */
    @ColumnInfo(name = "master_comment_tr")
    val masterCommentTr: String?,
    /** 赏析翻译 */
    @ColumnInfo(name = "appreciations_tr")
    val appreciationsTr: String?
)