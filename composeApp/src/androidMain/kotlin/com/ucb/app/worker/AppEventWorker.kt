package com.ucb.app.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.ucb.app.eventlog.domain.RegisterAppEventUseCase
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class AppEventWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams), KoinComponent {

    private val registerAppEventUseCase: RegisterAppEventUseCase by inject()

    override suspend fun doWork(): Result {
        val eventType = inputData.getString("event_type") ?: return Result.failure()

        return try {
            registerAppEventUseCase(eventType)
            Result.success()
        } catch (_: Exception) {
            Result.retry()
        }
    }
}