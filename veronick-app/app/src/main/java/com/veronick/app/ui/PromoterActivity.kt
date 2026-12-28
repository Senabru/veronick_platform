package com.veronick.app.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.app.R
import com.veronick.app.VeronickApp
import com.veronick.app.databinding.ActivityPromoterBinding
import com.veronick.app.network.ApiClient
import com.veronick.app.util.WhatsAppSender
import kotlinx.coroutines.launch

class PromoterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPromoterBinding
    private var referralLink: String = ""

    override fun onCreate(savedInstanceState: Bundle?) { /* withheld */ }

    override fun onResume() { /* withheld */ }

    private fun refresh() { /* withheld */ }

    private fun loadProfile() { /* withheld */ }

    private fun loadReferralLink() { /* withheld */ }

    private fun loadReferrals() { /* withheld */ }

    private fun signOut() { /* withheld */ }
}
