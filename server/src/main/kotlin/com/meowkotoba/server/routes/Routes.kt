/**
 * 文件职责：定义薄路由层，只做路径、鉴权和协议编排。
 *
 * 业务行为留在 service；Repository 不在这里直接暴露。
 */
package com.meowkotoba.server.routes

import com.meowkotoba.core.model.SyncBootstrapResponse
import com.meowkotoba.core.model.LearningEvent
import com.meowkotoba.core.model.SyncPullResponse
import com.meowkotoba.core.model.SyncPushRequest
import com.meowkotoba.core.model.SyncPushResponse
import com.meowkotoba.core.model.ReviewState
import com.meowkotoba.server.model.HealthResponse
import com.meowkotoba.server.repository.SyncRepository
import com.meowkotoba.server.service.SyncService
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.configureRoutes(
    syncService: SyncService = SyncService(NoOpSyncRepository()),
) {
    get("/health") {
        call.respond(HealthResponse(status = "ok"))
    }

    route("/api/v1") {
        authRoutes()

        authenticate("jwt") {
            syncRoutes(syncService)
            get("/stats/overview") {
                call.respond(HttpStatusCode.NotImplemented)
            }
        }
    }
}

private fun Route.authRoutes() {
    route("/auth") {
        post("/register") {
            call.respond(HttpStatusCode.NotImplemented)
        }

        post("/login") {
            call.respond(HttpStatusCode.NotImplemented)
        }

        post("/refresh") {
            call.respond(HttpStatusCode.NotImplemented)
        }

        post("/logout") {
            call.respond(HttpStatusCode.NoContent)
        }
    }
}

private fun Route.syncRoutes(syncService: SyncService) {
    route("/sync") {
        post("/push") {
            val request = call.receive<SyncPushRequest>()
            val response = SyncPushResponse(
                accepted = syncService.pushEvents("authenticated-user", request.events),
                rejected = emptyList(),
            )

            call.respond(response)
        }

        get("/pull") {
            val since = call.request.queryParameters["since"]?.toLongOrNull() ?: 0L
            call.respond(
                SyncPullResponse(
                    reviewStates = emptyList(),
                    nextServerVersion = since,
                ),
            )
        }

        get("/bootstrap") {
            call.respond(
                SyncBootstrapResponse(
                    reviewStates = emptyList(),
                    summaries = emptyList(),
                    serverVersion = 0L,
                ),
            )
        }
    }
}

private class NoOpSyncRepository : SyncRepository {
    override suspend fun appendEvents(
        userId: String,
        events: List<LearningEvent>,
    ): List<String> {
        return events.map { it.id }
    }

    override suspend fun findReviewStates(
        userId: String,
        sinceServerVersion: Long,
    ): List<ReviewState> {
        return emptyList()
    }
}
