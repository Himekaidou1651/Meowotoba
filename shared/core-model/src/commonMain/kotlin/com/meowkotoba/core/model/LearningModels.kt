/**
 * 文件职责：定义客户端和服务端共同使用的学习领域 DTO。
 *
 * 依赖：
 * - kotlinx.serialization → 网络和本地同步载荷
 * - kotlinx.datetime      → 跨平台时间表示
 *
 * 入口：
 * - SyncPushRequest、SyncPullResponse → server 路由和客户端 Repository
 */
package com.meowkotoba.core.model

import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

/* ==========================================================================
 * §1 学习事件
 * ========================================================================== */

@Serializable
enum class LearningEventType {
    CARD_STARTED,
    CARD_REVIEWED,
    CARD_COMPLETED,
    SESSION_FINISHED
}

@Serializable
data class LearningEvent(
    val id: String,
    val clientSeq: Long,
    val eventType: LearningEventType,
    val cardId: String? = null,
    val skillTag: String,
    val payload: JsonObject = JsonObject(emptyMap()),
    val occurredAt: Instant,
)

/* ==========================================================================
 * §2 SRS 状态
 * ========================================================================== */

@Serializable
data class ReviewState(
    val userId: String,
    val cardId: String,
    val intervalDays: Int,
    val easeFactor: Float,
    val repetition: Int,
    val nextReviewAt: Instant,
    val serverVersion: Long,
    val updatedAt: Instant,
)

/* ==========================================================================
 * §3 面板统计
 * ========================================================================== */

@Serializable
data class DailyLearningSummary(
    val userId: String,
    val date: LocalDate,
    val xp: Int,
    val minutes: Int,
    val cardsCompleted: Int,
    val newCards: Int,
    val reviewCards: Int,
    val accuracy: Float,
    val skillBreakdown: JsonObject = JsonObject(emptyMap()),
)

/* ==========================================================================
 * §4 同步协议
 * ========================================================================== */

@Serializable
data class SyncPushRequest(
    val events: List<LearningEvent>,
)

@Serializable
data class SyncPushResponse(
    val accepted: List<String>,
    val rejected: List<SyncRejection>,
)

@Serializable
data class SyncRejection(
    val eventId: String,
    val reason: String,
)

@Serializable
data class SyncPullResponse(
    val reviewStates: List<ReviewState>,
    val nextServerVersion: Long,
)

@Serializable
data class SyncBootstrapResponse(
    val reviewStates: List<ReviewState>,
    val summaries: List<DailyLearningSummary>,
    val serverVersion: Long,
)
