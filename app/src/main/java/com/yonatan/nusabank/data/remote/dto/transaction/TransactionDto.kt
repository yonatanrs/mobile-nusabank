package com.yonatan.nusabank.data.remote.dto.transaction

import com.squareup.moshi.Json

data class TransactionDto(
    @Json(name = "transaction_id") val transactionId: String?,
    @Json(name = "account_number") val accountNumber: String?,
    @Json(name = "title") val title: String?,
    @Json(name = "description") val description: String?,
    @Json(name = "amount") val amount: Long?,
    @Json(name = "type") val type: String?,
    @Json(name = "transaction_date") val transactionDate: String?,
    @Json(name = "reference_number") val referenceNumber: String?
)
