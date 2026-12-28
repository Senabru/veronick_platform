package com.veronick.admin.util

import android.text.InputType
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.admin.VeronickAdminApp
import com.veronick.admin.data.ApproveAndPayRequest
import com.veronick.admin.data.PayMemberRequest
import com.veronick.admin.data.PayResult
import com.veronick.admin.network.AdminApiClient
import kotlinx.coroutines.launch
import java.util.Locale

object PayMemberFlow {

    private fun money(n: Int) = TODO("withheld")

    fun start(activity: AppCompatActivity, memberId: String, name: String, unpaidFcfa: Int?, onDone: () -> Unit) { /* withheld */ }

    private fun askReference(activity: AppCompatActivity, memberId: String, onDone: () -> Unit) { /* withheld */ }

    private fun execute(activity: AppCompatActivity, memberId: String, request: PayMemberRequest?, onDone: () -> Unit) { /* withheld */ }

    private fun summarize(activity: AppCompatActivity, results: List<PayResult>, onDone: () -> Unit) { /* withheld */ }

    private fun chooseOperators(activity: AppCompatActivity, pending: MutableList<PayResult>, onDone: () -> Unit) { /* withheld */ }

    private fun toast(activity: AppCompatActivity, m: String) = TODO("withheld")
}
