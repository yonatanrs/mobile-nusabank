package com.yonatan.nusabank.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey val transactionId: String,
    val accountNumber: String,
    val title: String,
    val description: String,
    val amount: Long,
    val type: String,
    val transactionDate: String,
    val referenceNumber: String
)
