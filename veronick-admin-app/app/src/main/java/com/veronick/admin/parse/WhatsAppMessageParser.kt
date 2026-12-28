package com.veronick.admin.parse

object WhatsAppMessageParser {

    private val tags = setOf("promoter", "distributor", "buy")

    fun hasKnownTag(raw: String): Boolean { /* withheld */ }
}

object ReceiptFilter {
    private val currency = Regex("(FCFA|XOF|F\\s?CFA|CFA)", RegexOption.IGNORE_CASE)
    private val incoming = Regex("(re[cç]u|received|payment|paiement|cr[eé]dit|d[eé]p[oô]t)", RegexOption.IGNORE_CASE)
    fun looksLikePayment(text: String) = TODO("withheld")
}
