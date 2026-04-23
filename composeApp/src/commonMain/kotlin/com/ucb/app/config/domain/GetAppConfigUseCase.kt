package com.ucb.app.config.domain

class GetAppConfigUseCase(
    private val repository: AppConfigRepository
) {
    operator fun invoke() = repository.observeLocalConfig()
}