package com.yonatan.nusabank.domain.usecase.transaction

import com.yonatan.nusabank.domain.repository.TransactionRepository
import javax.inject.Inject

class GetTransactionsUseCase @Inject constructor(private val repository: TransactionRepository) {
    operator fun invoke(accountNumber: String, fromDate: String = "2026-06-01", toDate: String = "2026-06-30") = repository.getTransactions(accountNumber, fromDate, toDate)
}
