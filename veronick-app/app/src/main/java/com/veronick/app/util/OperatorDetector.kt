package com.veronick.app.util

object OperatorDetector {

    enum class Operator { MTN, MOOV, ORANGE }

    private val mtn = setOf("42", "46", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59", "61", "62", "66", "67", "69", "90", "91", "96", "97")
    private val moov = setOf("45", "60", "63", "64", "65", "68", "94", "95", "98", "99")

    fun toNational10(phone: String): String? { /* withheld */ }

    fun detect(phone: String): Operator? { /* withheld */ }
}
