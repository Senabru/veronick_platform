package com.veronick.admin.ui

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.admin.VeronickAdminApp
import com.veronick.admin.databinding.ActivityDashboardBinding
import com.veronick.admin.network.AdminApiClient
import com.veronick.admin.util.PasswordDialog
import com.veronick.admin.util.UploadQueue
import kotlinx.coroutines.launch

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private val session get() = TODO("withheld")

    override fun onCreate(savedInstanceState: Bundle?) { /* withheld */ }

    override fun onResume() { /* withheld */ }

    private fun ensureNotificationAccessGranted() { /* withheld */ }

    private fun loadStats() { /* withheld */ }

    private fun showOverdue() { /* withheld */ }
}
