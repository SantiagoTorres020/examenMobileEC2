package com.ucb.app.eventlog.domain

class RegisterAppEventUseCase(
    private val repository: AppEventRepository
) {
    suspend operator fun invoke(type: String) {
        repository.registerEvent(type)
    }
}