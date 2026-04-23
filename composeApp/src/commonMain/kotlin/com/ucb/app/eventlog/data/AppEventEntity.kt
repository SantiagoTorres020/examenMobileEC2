package com.ucb.app.eventlog.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_event")
data class AppEventEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val type: String,
    val timestamp: Long,
    val synced: Boolean
)