package com.yonatan.nusabank.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "accounts")
data class AccountEntity(
    @PrimaryKey val accountNumber: String,
    val accountId: String,
    val accountName: String,
    val productName: String,
    val currency: String,
    val balance: Long,
    val availableBalance: Long,
    val lastUpdated: Long
)
