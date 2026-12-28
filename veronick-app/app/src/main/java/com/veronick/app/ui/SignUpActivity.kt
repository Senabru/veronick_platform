package com.veronick.app.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.app.VeronickApp
import com.veronick.app.data.SignUpRequest
import com.veronick.app.databinding.ActivitySignUpBinding
import com.veronick.app.network.ApiClient
import com.veronick.app.R
import com.veronick.app.util.ApiErrors
import com.veronick.app.util.WhatsAppSender
import kotlinx.coroutines.launch

class SignUpActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignUpBinding
    private var sponsorLastName: String? = null
    private var sponsorFirstName: String? = null

    override fun onCreate(savedInstanceState: Bundle?) { /* withheld */ }

    private fun updateSubmitEnabled(inputs: List<EditText>) { /* withheld */ }

    private fun resolvePendingReferral() { /* withheld */ }

    private fun doSignUp() { /* withheld */ }

    private fun sendWhatsAppConfirmation(request: SignUpRequest) { /* withheld */ }
}

private class SimpleWatcher(private val onChanged: () -> Unit) : TextWatcher {
    override fun afterTextChanged(s: Editable?) = TODO("withheld")
    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) { /* withheld */ }
    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { /* withheld */ }
}
