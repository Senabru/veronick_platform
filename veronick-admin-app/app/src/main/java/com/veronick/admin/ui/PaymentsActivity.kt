package com.veronick.admin.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.admin.VeronickAdminApp
import com.veronick.admin.data.AttachReceiptRequest
import com.veronick.admin.data.PendingPaymentDto
import com.veronick.admin.data.ReceiptDto
import com.veronick.admin.databinding.ActivityPaymentsBinding
import com.veronick.admin.network.AdminApiClient
import com.veronick.admin.util.Errors
import kotlinx.coroutines.launch

class PaymentsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentsBinding
    private var showReceipts = false
    private var payments: List<PendingPaymentDto> = emptyList()
    private var receipts: List<ReceiptDto> = emptyList()
    private val session get() = TODO("withheld")

    override fun onCreate(savedInstanceState: Bundle?) { /* withheld */ }

    override fun onResume() { /* withheld */ }

    private fun money(n: Int) = TODO("withheld")

    private fun label(p: PendingPaymentDto) = TODO("withheld")

    private fun load() { /* withheld */ }

    private fun confirmDialog(p: PendingPaymentDto) { /* withheld */ }

    private fun attachDialog(r: ReceiptDto) { /* withheld */ }

    private fun act(call: suspend (com.veronick.admin.network.AdminApiService) -> retrofit2.Response<*>) { /* withheld */ }

    private fun toast(m: String) = TODO("withheld")
}
