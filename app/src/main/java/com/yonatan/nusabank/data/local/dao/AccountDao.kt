package com.yonatan.nusabank.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.yonatan.nusabank.data.local.entity.AccountEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AccountDao {
    @Query("SELECT * FROM accounts") fun observeAccounts(): Flow<List<AccountEntity>>
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun upsertAccounts(accounts: List<AccountEntity>)
    @Query("DELETE FROM accounts") suspend fun clearAccounts()
}
