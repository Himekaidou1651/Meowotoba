/**
 * 文件职责：编排 outbox 排空和服务端增量拉取，不感知 HTTP 或平台数据库。
 *
 * 依赖：
 * - LearningRepository → 具体平台提供本地缓存和远端 API 实现
 *
 * 入口：
 * - synchronize() → Android 生命周期、Web 页面恢复网络时调用
 */
package com.meowkotoba.core.sync

import com.meowkotoba.core.data.LearningRepository

data class SyncResult(
    val pushedCount: Int,
    val pulledCount: Int,
    val serverVersion: Long,
)

class SyncManager(
    private val repository: LearningRepository,
) {
    /**
     * 先推送本地事件，再拉取服务端变更，确保本地 outbox 最终收敛。
     */
    suspend fun synchronize(currentServerVersion: Long): SyncResult {
        val pushResponse = repository.pushPendingEvents()
        val pullResponse = repository.pullChanges(currentServerVersion)

        return SyncResult(
            pushedCount = pushResponse.accepted.size,
            pulledCount = pullResponse.reviewStates.size,
            serverVersion = pullResponse.nextServerVersion,
        )
    }
}
