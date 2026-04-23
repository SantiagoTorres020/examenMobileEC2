package com.ucb.app.config

import com.ucb.app.config.data.AppConfigDao
import com.ucb.app.config.data.AppConfigEntity
import com.ucb.app.config.domain.AppConfigRepository
import kotlinx.coroutines.flow.Flow

class AppConfigRepositoryImpl(
    private val appConfigDao: AppConfigDao,
    private val remoteConfigService: RemoteConfigService
) : AppConfigRepository {

    override fun observeLocalConfig(): Flow<AppConfigEntity?> {
        return appConfigDao.observeConfig()
    }

    override suspend fun saveConfig(config: AppConfigEntity) {
        appConfigDao.insertConfig(config)
    }

    override suspend fun syncInitialConfig() {
        try {
            val message = remoteConfigService.fetchWelcomeMessage()

            appConfigDao.insertConfig(
                AppConfigEntity(
                    id = 0,
                    message = message
                )
            )
        } catch (e: Exception) {
            appConfigDao.insertConfig(
                AppConfigEntity(
                    id = 0,
                    message = "ERROR_REMOTE_CONFIG"
                )
            )
        }
    }
}