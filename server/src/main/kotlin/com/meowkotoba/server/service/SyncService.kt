/**
 * 文件职责：承载同步协议的业务编排，不直接拼接 SQL 或读取 HTTP 参数。
 *
 * 入口：
 * - pushEvents()、pullReviewStates() → sync routes
 */
package com.meowkotoba.server.service

import com.meowkotoba.core.model.LearningEvent
import com.meowkotoba.core.model.ReviewState
import com.meowkotoba.server.repository.SyncRepository

class SyncService(
    private val repository: SyncRepository,
) {
    suspend fun pushEvents(
        userId: String,
        events: List<LearningEvent>,
    ): List<String> {
        return repository.appendEvents(userId, events)
    }

    suspend fun pullReviewStates(
        userId: String,
        sinceServerVersion: Long,
    ): List<ReviewState> {
        return repository.findReviewStates(userId, sinceServerVersion)
    }
}
