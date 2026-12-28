package com.veronick.admin.util

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.veronick.admin.data.SubmitReceiptRequest
import com.veronick.admin.data.SubmitWhatsAppEventRequest
import com.veronick.admin.network.AdminApiService
import com.veronick.admin.network.AdminSessionManager
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

object UploadQueue {

    data class Item(val kind: String, val rawText: String, val sender: String?, val pkg: String?) 

    private val mutex = Mutex()
    private val gson = Gson()
    private val type = object : TypeToken<List<Item>>() {}.type

    private fun load(session: AdminSessionManager): List<Item> = TODO("withheld")

    private fun save(session: AdminSessionManager, items: List<Item>) { /* withheld */ }

    suspend fun enqueue(session: AdminSessionManager, item: Item) = TODO("withheld")

    suspend fun flush(session: AdminSessionManager, api: AdminApiService): Int = TODO("withheld")
}
