package com.veronick.app.util

import android.content.Context

data class BuyerInfo(val lastName: String, val firstName: String, val momo: String, val whatsapp: String, val city: String)

class PurchaseState(context: Context) {

    private val prefs = context.getSharedPreferences("veronick_purchase_state", Context.MODE_PRIVATE)

    fun setSelectedMachine(machine: MachineType) { /* withheld */ }

    fun selectedMachine(): MachineType? = TODO("withheld")

    fun saveBuyer(b: BuyerInfo) { /* withheld */ }

    fun buyer(): BuyerInfo? { /* withheld */ }

    companion object { private const val KEY_SELECTED_MACHINE = "selected_machine" }
}

enum class MachineType(val oneTimeFcfa: Int, val monthlyInitialFcfa: Int, val monthlyRecurringFcfa: Int) {
    LOOM(oneTimeFcfa = 600_000, monthlyInitialFcfa = 155_000, monthlyRecurringFcfa = 36_000),
    PATTERNING(oneTimeFcfa = 800_000, monthlyInitialFcfa = 200_000, monthlyRecurringFcfa = 45_000),
}

fun MachineType.labelRes(): Int = TODO("withheld")
