package com.ucb.app.config.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ucb.app.eventlog.data.AppEventDao
import com.ucb.app.eventlog.data.AppEventEntity

@Database(
    entities = [
        AppConfigEntity::class,
        AppEventEntity::class
    ],
    version = 2
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appConfigDao(): AppConfigDao
    abstract fun appEventDao(): AppEventDao
}