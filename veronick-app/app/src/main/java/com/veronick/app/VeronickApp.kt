package com.veronick.app

import android.app.Application
import com.veronick.app.work.MonthlyReminderWorker

class VeronickApp : Application() {
    lateinit var session: com.veronick.app.network.SessionManager
        private set

    override fun onCreate() { /* withheld */ }
}
