package com.veronick.admin.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.admin.VeronickAdminApp
import com.veronick.admin.data.AdminSignInRequest
import com.veronick.admin.databinding.ActivitySignInBinding
import com.veronick.admin.network.AdminApiClient
import com.veronick.admin.util.Errors
import com.veronick.admin.util.PasswordDialog
import kotlinx.coroutines.launch

class SignInActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignInBinding

    override fun onCreate(savedInstanceState: Bundle?) { /* withheld */ }

    private fun doSignIn() { /* withheld */ }

    private fun goToDashboard() { /* withheld */ }
}
