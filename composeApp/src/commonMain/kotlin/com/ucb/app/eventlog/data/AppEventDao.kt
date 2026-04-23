package com.ucb.app.eventlog.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface AppEventDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: AppEventEntity)

    @Query("SELECT * FROM app_event WHERE synced = 0")
    suspend fun getPendingEvents(): List<AppEventEntity>

    @Query("UPDATE app_event SET synced = 1 WHERE id = :eventId")
    suspend fun markAsSynced(eventId: Int)
}