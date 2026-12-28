package com.veronick.admin.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.admin.VeronickAdminApp
import com.veronick.admin.data.ApiError
import com.veronick.admin.data.ApproveEventRequest
import com.veronick.admin.data.WhatsAppEventDto
import com.veronick.admin.databinding.ActivityPendingEventsBinding
import com.veronick.admin.network.AdminApiClient
import com.veronick.admin.util.Errors
import kotlinx.coroutines.launch

class PendingEventsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPendingEventsBinding
    private var events: List<WhatsAppEventDto> = emptyList()
    private val session get() = TODO("withheld")

    override fun onCreate(savedInstanceState: Bundle?) { /* withheld */ }

    override fun onResume() { /* withheld */ }

    private fun loadEvents() { /* withheld */ }

    private fun name(e: WhatsAppEventDto) = TODO("withheld")

    private fun describe(e: WhatsAppEventDto): String = TODO("withheld")

    private fun showConfirmDialog(event: WhatsAppEventDto) { /* withheld */ }

    private fun approve(event: WhatsAppEventDto, sponsorId: String?, userId: String?) { /* withheld */ }

    private fun chooseCandidate(event: WhatsAppEventDto, err: ApiError) { /* withheld */ }

    private fun reject(event: WhatsAppEventDto) { /* withheld */ }

    private fun toast(m: String) = TODO("withheld")
}
