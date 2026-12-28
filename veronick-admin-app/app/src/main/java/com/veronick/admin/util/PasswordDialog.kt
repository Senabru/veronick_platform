package com.veronick.admin.util

import android.text.InputType
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.veronick.admin.VeronickAdminApp
import com.veronick.admin.data.ChangePasswordRequest
import com.veronick.admin.network.AdminApiClient
import kotlinx.coroutines.launch

object PasswordDialog {

    fun show(activity: AppCompatActivity, forced: Boolean, onDone: () -> Unit) { /* withheld */ }
}
