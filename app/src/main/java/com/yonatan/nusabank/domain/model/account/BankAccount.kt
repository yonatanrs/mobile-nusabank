package com.yonatan.nusabank.domain.model.account

data class BankAccount(
    val accountId: String,
    val accountNumber: String,
    val accountName: String,
    val productName: String,
    val currency: String,
    val balance: Long,
    val availableBalance: Long
)
