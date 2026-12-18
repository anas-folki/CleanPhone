package com.example.cleanphone

import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.workDataOf

class CleanCacheWorker(
    context: android.content.Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {

        val folder = inputData.getString("folder")

        if (folder.isNullOrBlank()) {
            return Result.failure()
        }

        val deleted = (10..50).random()

        repeat(deleted) {
            if (isStopped) {
                return Result.failure()
            }

            Thread.sleep(100)
        }

        val message = "$deleted fichiers supprimés"

        Log.d("CleanPhone", message)

        val prefs = applicationContext.getSharedPreferences(
            "clean_prefs", 0
        )

        prefs.edit()
            .putString("last_result", message)
            .apply()

        return Result.success(
            workDataOf("deleted" to deleted)
        )
    }
}