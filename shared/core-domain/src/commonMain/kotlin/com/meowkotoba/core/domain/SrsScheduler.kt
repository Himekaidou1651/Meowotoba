/**
 * 文件职责：提供无平台依赖的间隔重复调度规则。
 *
 * 依赖：
 * - ReviewState → core-model 中的共享状态
 *
 * 入口：
 * - SrsScheduler.schedule() → 学习完成事件处理流程
 */
package com.meowkotoba.core.domain

import com.meowkotoba.core.model.ReviewState
import kotlinx.datetime.Instant
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.plus

/* ==========================================================================
 * §1 评分和调度结果
 * ========================================================================== */

enum class ReviewRating {
    AGAIN,
    HARD,
    GOOD,
    EASY
}

class SrsScheduler {
    /**
     * 根据本次评分生成下一次复习状态。
     *
     * 规则保持故意简单，先为 MVP 提供可测试的默认算法；后续可替换为独立策略。
     */
    fun schedule(
        current: ReviewState,
        rating: ReviewRating,
        now: Instant,
    ): ReviewState {
        val nextInterval = calculateInterval(current, rating)
        val nextEaseFactor = calculateEaseFactor(current, rating)
        val nextRepetition = calculateRepetition(current, rating)

        return current.copy(
            intervalDays = nextInterval,
            easeFactor = nextEaseFactor,
            repetition = nextRepetition,
            nextReviewAt = now.plus(nextInterval * 24L * 60L * 60L, DateTimeUnit.SECOND),
            updatedAt = now,
        )
    }

    /* ----------------------------------------------------------------------
     * §1.1 计算间隔
     * ---------------------------------------------------------------------- */

    private fun calculateInterval(
        current: ReviewState,
        rating: ReviewRating,
    ): Int {
        return when (rating) {
            ReviewRating.AGAIN -> 1
            ReviewRating.HARD -> maxOf(1, current.intervalDays)
            ReviewRating.GOOD -> maxOf(1, current.intervalDays * 2)
            ReviewRating.EASY -> maxOf(2, (current.intervalDays * current.easeFactor).toInt())
        }
    }

    private fun calculateEaseFactor(
        current: ReviewState,
        rating: ReviewRating,
    ): Float {
        val delta = when (rating) {
            ReviewRating.AGAIN -> -0.2f
            ReviewRating.HARD -> -0.05f
            ReviewRating.GOOD -> 0.0f
            ReviewRating.EASY -> 0.15f
        }

        return (current.easeFactor + delta).coerceIn(1.3f, 3.0f)
    }

    private fun calculateRepetition(
        current: ReviewState,
        rating: ReviewRating,
    ): Int {
        return when (rating) {
            ReviewRating.AGAIN -> 0
            else -> current.repetition + 1
        }
    }
}
