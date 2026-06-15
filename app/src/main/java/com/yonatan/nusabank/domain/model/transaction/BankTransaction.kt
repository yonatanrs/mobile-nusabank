package com.yonatan.nusabank.domain.model.transaction

data class BankTransaction(
    val transactionId: String,
    val accountNumber: String,
    val title: String,
    val description: String,
    val amount: Long,
    val type: TransactionType,
    val transactionDate: String,
    val referenceNumber: String
)

enum class TransactionType { CREDIT, DEBIT }
