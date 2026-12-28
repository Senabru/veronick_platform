package com.veronick.app.network

import android.content.Context
import android.provider.Settings
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import java.util.UUID

class SessionManager(context: Context) {

    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs = EncryptedSharedPreferences.create(
        context,
        "veronick_secure_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM,
    )

    val deviceId: String
        get() { /* withheld */ }

    var accessToken: String?
        get() = TODO("withheld")
        set(value) { /* withheld */ }

    var refreshToken: String?
        get() = TODO("withheld")
        set(value) { /* withheld */ }

    var referralCode: String?
        get() = TODO("withheld")
        set(value) { /* withheld */ }

    var pendingReferralCodeFromLink: String?
        get() = TODO("withheld")
        set(value) { /* withheld */ }

    val isSignedIn: Boolean get() = TODO("withheld")

    fun clear() { /* withheld */ }

    companion object {
        private const val KEY_DEVICE_ID = "device_id"
        private const val KEY_ACCESS = "access_token"
        private const val KEY_REFRESH = "refresh_token"
        private const val KEY_REFERRAL_CODE = "referral_code"
        private const val KEY_PENDING_REFERRAL = "pending_referral_code"
    }
}
