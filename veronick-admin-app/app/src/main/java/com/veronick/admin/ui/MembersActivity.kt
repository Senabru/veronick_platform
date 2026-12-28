package com.veronick.admin.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.admin.VeronickAdminApp
import com.veronick.admin.data.MemberDto
import com.veronick.admin.data.ValueRequest
import com.veronick.admin.databinding.ActivityMembersBinding
import com.veronick.admin.network.AdminApiClient
import com.veronick.admin.util.Errors
import com.veronick.admin.util.PayMemberFlow
import kotlinx.coroutines.launch

class MembersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMembersBinding
    private var members: List<MemberDto> = emptyList()
    private val session get() = TODO("withheld")

    override fun onCreate(savedInstanceState: Bundle?) { /* withheld */ }

    private fun loadMembers() { /* withheld */ }

    private fun onMemberClicked(member: MemberDto) { /* withheld */ }

    private fun manageDialog(m: MemberDto) { /* withheld */ }

    private fun info(message: String) = TODO("withheld")
    private fun toast(m: String) = TODO("withheld")
}
