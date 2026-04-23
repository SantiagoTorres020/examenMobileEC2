package com.ucb.app.config.domain

import com.ucb.app.config.data.AppConfigEntity
import kotlinx.coroutines.flow.Flow

interface AppConfigRepository {
    fun observeLocalConfig(): Flow<AppConfigEntity?>
    suspend fun saveConfig(config: AppConfigEntity)
    suspend fun syncInitialConfig()
}