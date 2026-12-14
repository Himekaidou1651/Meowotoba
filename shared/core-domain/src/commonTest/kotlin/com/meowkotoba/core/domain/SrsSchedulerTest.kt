package com.meowkotoba.core.domain

import com.meowkotoba.core.model.ReviewState
import kotlinx.datetime.Instant
import kotlin.test.Test
import kotlin.test.assertEquals

class SrsSchedulerTest {
    @Test
    fun goodRatingDoublesInterval() {
        val now = Instant.parse("2026-01-01T00:00:00Z")
        val current = ReviewState(
            userId = "user-1",
            cardId = "card-1",
            intervalDays = 3,
            easeFactor = 2.5f,
            repetition = 2,
            nextReviewAt = now,
            serverVersion = 1,
            updatedAt = now,
        )

        val next = SrsScheduler().schedule(current, ReviewRating.GOOD, now)

        assertEquals(6, next.intervalDays)
        assertEquals(3, next.repetition)
    }
}
