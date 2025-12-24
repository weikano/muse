package com.wkswind.muse.data

import android.content.Context
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.wkswind.muse.data.entities.*
import com.wkswind.muse.data.repository.AuthorRepository
import com.wkswind.muse.data.repository.DynastyRepository
import com.wkswind.muse.data.repository.Pagination
import com.wkswind.muse.data.repository.RepositoryManager
import com.wkswind.muse.data.repository.WorksRepository

/**
 * Android平台的数据库管理器实现
 */
actual fun createDatabaseManager(context: Any?): DatabaseManager {
    require(context is Context) { "Android平台需要Context参数" }
    // 使用SQLDelight的AndroidSqliteDriver
    val driver = AndroidSqliteDriver(
        schema = MuseDatabase.Schema,
        context = context,
        name = "xcz_150.db"
    )
    val db = MuseDatabase(driver)
    return SqlDelightDatabaseManagerImpl(db)
}

/**
 * Android平台的仓库管理器实现
 */
actual fun createRepositoryManager(context: Any?): RepositoryManager {
    require(context is Context) { "Android平台需要Context参数" }
    // 使用SQLDelight的AndroidSqliteDriver
    val driver = AndroidSqliteDriver(
        schema = MuseDatabase.Schema,
        context = context,
        name = "xcz_150.db"
    )
    val db = MuseDatabase(driver)
    return SqlDelightDatabaseManagerImpl(db)
}

/**
 * SQLDelight数据库管理器的具体实现
 */
private class SqlDelightDatabaseManagerImpl(private val db: MuseDatabase) : DatabaseManager, RepositoryManager {
    // DatabaseManager接口实现
    override suspend fun getAllAuthors(): List<AuthorEntity> {
        return db.museQueries.selectAllAuthors().executeAsList().map { it.toAuthorEntity() }
    }

    override suspend fun getAuthorById(id: Int): AuthorEntity? {
        return db.museQueries.selectAuthorById(id.toLong()).executeAsOneOrNull()?.toAuthorEntity()
    }

    override suspend fun getAllDynasties(): List<DynastyEntity> {
        return db.museQueries.selectAllDynasties().executeAsList().map { it.toDynastyEntity() }
    }

    override suspend fun getAllWorks(): List<WorksEntity> {
        return db.museQueries.selectAllWorks().executeAsList().map { it.toWorksEntity() }
    }

    override suspend fun getWorksByAuthorId(authorId: Int): List<WorksEntity> {
        return db.museQueries.selectWorksByAuthorId(authorId.toLong()).executeAsList().map { it.toWorksEntity() }
    }

    // RepositoryManager接口实现
    override fun authorRepository(): AuthorRepository {
        return AuthorRepositoryImpl(db)
    }

    override fun dynastyRepository(): DynastyRepository {
        return DynastyRepositoryImpl(db)
    }

    override fun worksRepository(): WorksRepository {
        return WorksRepositoryImpl(db)
    }

    // 内部AuthorRepository实现
    private inner class AuthorRepositoryImpl(private val db: MuseDatabase) : AuthorRepository {
        override suspend fun getAllAuthors(): List<AuthorEntity> {
            return db.museQueries.selectAllAuthors().executeAsList().map { it.toAuthorEntity() }
        }

        override suspend fun getAuthors(page: Int, pageSize: Int): Pagination<AuthorEntity> {
            val offset = (page - 1) * pageSize
            val total = db.museQueries.selectAuthorsCount().executeAsOne()
            val data = db.museQueries.selectAuthorsPaginated(pageSize.toLong(), offset.toLong()).executeAsList().map { it.toAuthorEntity() }
            return Pagination(
                data = data,
                page = page,
                pageSize = pageSize,
                total = total,
                totalPages = ((total + pageSize - 1) / pageSize).toInt()
            )
        }

        override suspend fun getAuthorById(id: Int): AuthorEntity? {
            return db.museQueries.selectAuthorById(id.toLong()).executeAsOneOrNull()?.toAuthorEntity()
        }

        override suspend fun getAuthorsByDynasty(dynasty: String): List<AuthorEntity> {
            return db.museQueries.selectAuthorsByDynasty(dynasty).executeAsList().map { it.toAuthorEntity() }
        }
    }

    // 内部DynastyRepository实现
    private inner class DynastyRepositoryImpl(private val db: MuseDatabase) : DynastyRepository {
        override suspend fun getAllDynasties(): List<DynastyEntity> {
            return db.museQueries.selectAllDynasties().executeAsList().map { it.toDynastyEntity() }
        }

        override suspend fun getDynasties(page: Int, pageSize: Int): Pagination<DynastyEntity> {
            val offset = (page - 1) * pageSize
            val total = db.museQueries.selectDynastiesCount().executeAsOne()
            val data = db.museQueries.selectDynastiesPaginated(pageSize.toLong(), offset.toLong()).executeAsList().map { it.toDynastyEntity() }
            return Pagination(
                data = data,
                page = page,
                pageSize = pageSize,
                total = total,
                totalPages = ((total + pageSize - 1) / pageSize).toInt()
            )
        }

        override suspend fun getDynastyById(id: Int): DynastyEntity? {
            return db.museQueries.selectDynastyById(id.toLong()).executeAsOneOrNull()?.toDynastyEntity()
        }
    }

    // 内部WorksRepository实现
    private inner class WorksRepositoryImpl(private val db: MuseDatabase) : WorksRepository {
        override suspend fun getAllWorks(): List<WorksEntity> {
            return db.museQueries.selectAllWorks().executeAsList().map { it.toWorksEntity() }
        }

        override suspend fun getWorks(page: Int, pageSize: Int): Pagination<WorksEntity> {
            val offset = (page - 1) * pageSize
            val total = db.museQueries.selectWorksCount().executeAsOne()
            val data = db.museQueries.selectWorksPaginated(pageSize.toLong(), offset.toLong()).executeAsList().map { it.toWorksEntity() }
            return Pagination(
                data = data,
                page = page,
                pageSize = pageSize,
                total = total,
                totalPages = ((total + pageSize - 1) / pageSize).toInt()
            )
        }

        override suspend fun getWorksById(id: Int): WorksEntity? {
            return db.museQueries.selectWorksById(id.toLong()).executeAsOneOrNull()?.toWorksEntity()
        }

        override suspend fun getWorksByAuthorId(authorId: Int): List<WorksEntity> {
            return db.museQueries.selectWorksByAuthorId(authorId.toLong()).executeAsList().map { it.toWorksEntity() }
        }

        override suspend fun getWorksByAuthorId(authorId: Int, page: Int, pageSize: Int): Pagination<WorksEntity> {
            val offset = (page - 1) * pageSize
            val total = db.museQueries.selectWorksByAuthorIdCount(authorId.toLong()).executeAsOne()
            val data = db.museQueries.selectWorksByAuthorIdPaginated(authorId.toLong(), pageSize.toLong(), offset.toLong()).executeAsList().map { it.toWorksEntity() }
            return Pagination(
                data = data,
                page = page,
                pageSize = pageSize,
                total = total,
                totalPages = ((total + pageSize - 1) / pageSize).toInt()
            )
        }

        override suspend fun getWorksByDynasty(dynasty: String): List<WorksEntity> {
            return db.museQueries.selectWorksByDynasty(dynasty).executeAsList().map { it.toWorksEntity() }
        }

        override suspend fun getWorksByDynasty(dynasty: String, page: Int, pageSize: Int): Pagination<WorksEntity> {
            val offset = (page - 1) * pageSize
            val total = db.museQueries.selectWorksByDynastyCount(dynasty).executeAsOne()
            val data = db.museQueries.selectWorksByDynastyPaginated(dynasty, pageSize.toLong(), offset.toLong()).executeAsList().map { it.toWorksEntity() }
            return Pagination(
                data = data,
                page = page,
                pageSize = pageSize,
                total = total,
                totalPages = ((total + pageSize - 1) / pageSize).toInt()
            )
        }
    }
}

/**
 * SQLDelight生成的Authors转换为AuthorEntity
 */
private fun com.wkswind.muse.data.Authors.toAuthorEntity(): AuthorEntity {
    return AuthorEntity(
        id = id.toInt(),
        name = name,
        intro = intro,
        quotesCount = quotes_count?.toInt(),
        viewsCount = views_count?.toInt(),
        dynasty = dynasty,
        birthYear = birth_year,
        deathYear = death_year,
        updatedAt = updated_at,
        baiduWiki = baidu_wiki,
        remoteId = remote_id,
        worksCount = works_count?.toInt(),
        worksShiCount = works_shi_count?.toInt(),
        worksCiCount = works_ci_count?.toInt(),
        worksWenCount = works_wen_count?.toInt(),
        worksQuCount = works_qu_count?.toInt(),
        worksFuCount = works_fu_count?.toInt(),
        nameTr = name_tr,
        introTr = intro_tr,
        dynastyTr = dynasty_tr
    )
}

/**
 * SQLDelight生成的Dynasties转换为DynastyEntity
 */
private fun com.wkswind.muse.data.Dynasties.toDynastyEntity(): DynastyEntity {
    return DynastyEntity(
        id = id.toInt(),
        name = name,
        intro = intro,
        worksCount = null, // 数据库中没有这个字段
        authorsCount = null, // 数据库中没有这个字段
        startYear = start_year?.toInt(),
        endYear = end_year?.toInt(),
        remoteId = remote_id,
        nameTr = name_tr,
        introTr = intro_tr
    )
}

/**
 * SQLDelight生成的Works转换为WorksEntity
 */
private fun com.wkswind.muse.data.Works.toWorksEntity(): WorksEntity {
    return WorksEntity(
        id = id.toInt(),
        title = title,
        showOrder = show_order?.toInt(),
        postsCount = posts_count?.toInt(),
        authorWorksCount = author_works_count?.toInt(),
        quotesCount = quotes_count?.toInt(),
        collectionsCount = collections_count?.toInt(),
        author = author,
        authorDesc = author_desc,
        authorId = author_id?.toInt(),
        authorRemoteId = author_remote_id,
        dynasty = dynasty,
        kind = kind,
        kindCn = kind_cn,
        baiduWiki = baidu_wiki,
        foreword = foreword,
        content = content,
        intro = intro,
        annotation = annotation_,
        translation = translation,
        appreciations = appreciations,
        masterComment = master_comment,
        layout = layout,
        highlightedAt = highlighted_at?.toInt(),
        remoteId = remote_id,
        titleTr = title_tr,
        authorTr = author_tr,
        authorDescTr = author_desc_tr,
        dynastyTr = dynasty_tr,
        kindCnTr = kind_cn_tr,
        forewordTr = foreword_tr,
        contentTr = content_tr,
        introTr = intro_tr,
        annotationTr = annotation_tr,
        translationTr = translation_tr,
        masterCommentTr = master_comment_tr,
        appreciationsTr = appreciations_tr
    )
}