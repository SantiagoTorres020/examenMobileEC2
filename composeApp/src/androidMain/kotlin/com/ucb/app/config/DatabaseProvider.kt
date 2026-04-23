package com.ucb.app.config

import android.content.Context
import androidx.room.Room
import com.ucb.app.config.data.AppDatabase

object DatabaseProvider {

    fun provideDatabase(context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_database"
        )
            .fallbackToDestructiveMigration(false)
            .build()
    }
}