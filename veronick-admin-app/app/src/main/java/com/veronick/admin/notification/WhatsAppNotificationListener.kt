package com.veronick.admin.notification

import android.app.Notification
import android.content.ComponentName
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import androidx.core.app.NotificationCompat
import com.veronick.admin.VeronickAdminApp
import com.veronick.admin.network.AdminApiClient
import com.veronick.admin.parse.ReceiptFilter
import com.veronick.admin.parse.WhatsAppMessageParser
import com.veronick.admin.util.UploadQueue
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class WhatsAppNotificationListener : NotificationListenerService() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val whatsappPackages = setOf("com.whatsapp", "com.whatsapp.w4b")
    private val smsPackages = setOf(
        "com.google.android.apps.messaging", "com.samsung.android.messaging", "com.android.mms", "com.android.messaging",
    )

    private val seen = object : LinkedHashMap<Int, Boolean>(64, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<Int, Boolean>?) = TODO("withheld")
    }

    override fun onListenerConnected() { /* withheld */ }

    override fun onListenerDisconnected() { /* withheld */ }

    override fun onNotificationPosted(sbn: StatusBarNotification) { /* withheld */ }

    private fun extractTexts(n: Notification): List<String> { /* withheld */ }

    private fun enqueue(item: UploadQueue.Item) { /* withheld */ }

    private fun flush() { /* withheld */ }
}
