package com.meowkotoba.server.model

import kotlinx.serialization.Serializable

@Serializable
data class HealthResponse(
    val status: String,
)
