/**
 * 文件职责：声明服务端同步持久化边界。
 *
 * Exposed 实现放在本包内部，路由和 service 只依赖该接口，避免泄漏 ORM Entity。
 */
package com.meowkotoba.server.repository

import com.meowkotoba.core.model.LearningEvent
import com.meowkotoba.core.model.ReviewState

interface SyncRepository {
    suspend fun appendEvents(userId: String, events: List<LearningEvent>): List<String>

    suspend fun findReviewStates(
        userId: String,
        sinceServerVersion: Long,
    ): List<ReviewState>
}
