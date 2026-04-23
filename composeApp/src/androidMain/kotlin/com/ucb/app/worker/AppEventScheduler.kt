package com.ucb.app.worker

import android.content.Context
import androidx.work.Constraints
import androidx.work.Data
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager

class AppEventScheduler(
    private val context: Context
) {

    fun schedule(eventType: String) {
        val inputData = Data.Builder()
            .putString("event_type", eventType)
            .build()

        val request = OneTimeWorkRequestBuilder<AppEventWorker>()
            .setInputData(inputData)
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
                    .build()
            )
            .build()

        WorkManager.getInstance(context).enqueue(request)
    }
}