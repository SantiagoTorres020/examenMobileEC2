package com.ucb.app.eventlog

import com.ucb.app.eventlog.data.AppEventDao
import com.ucb.app.eventlog.data.AppEventEntity
import com.ucb.app.eventlog.domain.AppEventRepository

class AppEventRepositoryImpl(
    private val appEventDao: AppEventDao,
    private val eventRealtimeService: EventRealtimeService
) : AppEventRepository {

    override suspend fun registerEvent(type: String) {
        val event = AppEventEntity(
            type = type,
            timestamp = System.currentTimeMillis(),
            synced = false
        )

        appEventDao.insertEvent(event)
        syncPendingEvents()
    }

    override suspend fun syncPendingEvents() {
        val pendingEvents = appEventDao.getPendingEvents()

        pendingEvents.forEach { event ->
            try {
                eventRealtimeService.uploadEvent(
                    id = event.id,
                    type = event.type,
                    timestamp = event.timestamp
                )
                appEventDao.markAsSynced(event.id)
            } catch (_: Exception) {
            }
        }
    }
}