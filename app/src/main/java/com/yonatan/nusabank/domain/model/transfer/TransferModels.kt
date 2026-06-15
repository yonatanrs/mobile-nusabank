package com.yonatan.nusabank.domain.model.transfer

data class Beneficiary(
    val id: String,
    val bankCode: String,
    val bankName: String,
    val accountNumber: String,
    val accountName: String,
    val isFavorite: Boolean
)

data class TransferInquiry(
    val inquiryId: String,
    val sourceAccountNumber: String,
    val destinationAccountNumber: String,
    val destinationAccountName: String,
    val bankCode: String,
    val amount: Long,
    val adminFee: Long,
    val totalAmount: Long,
    val remark: String,
    val trustScore: Int = 0,
    val riskLevel: String = "LOW",
    val authorizationMode: String = "PIN",
    val expiresAt: String = ""
)

data class TransferReceipt(
    val idempotencyKey: String,
    val referenceNumber: String,
    val transactionDate: String,
    val sourceAccountNumber: String,
    val destinationAccountNumber: String,
    val destinationAccountName: String,
    val amount: Long,
    val adminFee: Long,
    val totalAmount: Long,
    val status: TransferStatus
)

enum class TransferStatus { SUCCESS, PENDING, FAILED }

data class DailyLimit(
    val currency: String,
    val limitAmount: Long,
    val usedAmount: Long,
    val remainingLimit: Long
)
