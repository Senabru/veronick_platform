package com.veronick.app.work

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.veronick.app.R
import com.veronick.app.ui.BuyActivity
import java.util.concurrent.TimeUnit

class MonthlyReminderWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result { /* withheld */ }

    private fun postNotification(machineName: String) { /* withheld */ }

    companion object {
        const val CHANNEL_ID = "veronick_monthly_reminder"
        private const val NOTIFICATION_ID = 4821
        private const val KEY_MACHINE = "machine"
        private const val KEY_OCCURRENCE = "occurrence"
        private const val KEY_MAX = "max"
        private const val DEFAULT_MAX_OCCURRENCES = 18 
        private const val INTERVAL_DAYS = 30L
        private const val WORK_NAME_PREFIX = "veronick_monthly_reminder_"

        fun ensureChannel(context: Context) { /* withheld */ }

        fun schedule(context: Context, machineName: String, occurrence: Int, max: Int = DEFAULT_MAX_OCCURRENCES) { /* withheld */ }

        fun cancel(context: Context, machineName: String) { /* withheld */ }
    }
}
