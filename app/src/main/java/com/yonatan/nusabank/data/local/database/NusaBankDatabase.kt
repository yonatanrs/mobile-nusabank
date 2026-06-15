package com.yonatan.nusabank.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.yonatan.nusabank.data.local.dao.AccountDao
import com.yonatan.nusabank.data.local.dao.TransactionDao
import com.yonatan.nusabank.data.local.entity.AccountEntity
import com.yonatan.nusabank.data.local.entity.TransactionEntity

@Database(
    entities = [AccountEntity::class, TransactionEntity::class],
    version = 1,
    exportSchema = true
)
abstract class NusaBankDatabase : RoomDatabase() {
    abstract fun accountDao(): AccountDao
    abstract fun transactionDao(): TransactionDao
}
