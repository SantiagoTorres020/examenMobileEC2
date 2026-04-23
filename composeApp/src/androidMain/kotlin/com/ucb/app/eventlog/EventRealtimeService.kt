package com.ucb.app.eventlog

import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

class EventRealtimeService {

    private val database = FirebaseDatabase.getInstance()

    suspend fun uploadEvent(id: Int, type: String, timestamp: Long) {
        val data = mapOf(
            "id" to id,
            "type" to type,
            "timestamp" to timestamp
        )

        database
            .getReference("app_events")
            .push()
            .setValue(data)
            .await()
    }
}