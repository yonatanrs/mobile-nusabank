package com.yonatan.nusabank.domain.repository

import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.domain.model.transaction.BankTransaction
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    fun getTransactions(accountNumber: String, fromDate: String, toDate: String): Flow<Resource<List<BankTransaction>>>
}
