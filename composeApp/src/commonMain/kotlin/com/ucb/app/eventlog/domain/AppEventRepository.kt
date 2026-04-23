package com.ucb.app.eventlog.domain

interface AppEventRepository {
    suspend fun registerEvent(type: String)
    suspend fun syncPendingEvents()
}