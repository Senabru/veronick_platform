package com.veronick.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.app.VeronickApp
import com.veronick.app.data.SignInRequest
import com.veronick.app.databinding.ActivitySignInBinding
import com.veronick.app.R
import com.veronick.app.network.ApiClient
import com.veronick.app.util.ApiErrors
import kotlinx.coroutines.launch

class SignInActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignInBinding

    override fun onCreate(savedInstanceState: Bundle?) { /* withheld */ }

    private fun doSignIn() { /* withheld */ }
}
