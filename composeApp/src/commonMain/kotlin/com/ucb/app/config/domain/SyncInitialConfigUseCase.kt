package com.ucb.app.config.domain

class SyncInitialConfigUseCase(
    private val repository: AppConfigRepository
) {
    suspend operator fun invoke() {
        repository.syncInitialConfig()
    }
}