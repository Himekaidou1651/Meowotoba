/**
 * 文件职责：声明客户端读写学习数据所需的 Repository 边界。
 *
 * 依赖：
 * - core-model → DTO 和同步载荷
 * - core-domain → 领域调度入口
 *
 * 实现：
 * - Android 使用 SQLDelight + Ktor Client
 * - Web 使用 IndexedDB + Ktor Client
 */
package com.meowkotoba.core.data

import com.meowkotoba.core.model.DailyLearningSummary
import com.meowkotoba.core.model.LearningEvent
import com.meowkotoba.core.model.ReviewState
import com.meowkotoba.core.model.SyncBootstrapResponse
import com.meowkotoba.core.model.SyncPullResponse
import com.meowkotoba.core.model.SyncPushResponse

interface LearningRepository {
    suspend fun getReviewStates(): List<ReviewState>

    suspend fun getDailySummaries(): List<DailyLearningSummary>

    suspend fun enqueueEvent(event: LearningEvent)

    suspend fun pushPendingEvents(): SyncPushResponse

    suspend fun pullChanges(sinceServerVersion: Long): SyncPullResponse

    suspend fun bootstrap(): SyncBootstrapResponse
}
