package com.wkswind.muse.data.repository

/**
 * 通用分页结果类
 * @param T 数据类型
 */
data class Pagination<T>(
    val data: List<T>,
    val page: Int,
    val pageSize: Int,
    val total: Long,
    val totalPages: Int
) {
    /**
     * 是否有下一页
     */
    val hasNext: Boolean get() = page < totalPages
    
    /**
     * 是否有上一页
     */
    val hasPrevious: Boolean get() = page > 1
}