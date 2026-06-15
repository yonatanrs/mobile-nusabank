package com.yonatan.nusabank.core.common

import java.text.NumberFormat
import java.util.Locale

object MoneyFormatter {
    private val idFormatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    fun rupiah(value: Long): String = idFormatter.format(value).replace(",00", "")
}
