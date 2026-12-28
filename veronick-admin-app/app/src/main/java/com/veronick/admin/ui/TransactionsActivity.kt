package com.veronick.admin.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.admin.VeronickAdminApp
import com.veronick.admin.databinding.ActivityTransactionsBinding
import com.veronick.admin.network.AdminApiClient
import kotlinx.coroutines.launch

class TransactionsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTransactionsBinding

    override fun onCreate(savedInstanceState: Bundle?) { /* withheld */ }

    private fun loadTransactions() { /* withheld */ }
}
