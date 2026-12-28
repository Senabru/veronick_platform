package com.veronick.admin

import android.app.Application

class VeronickAdminApp : Application() {
    lateinit var session: com.veronick.admin.network.AdminSessionManager
        private set

    override fun onCreate() { /* withheld */ }
}
