package com.yonatan.nusabank.data.repository

import com.yonatan.nusabank.BuildConfig

import com.yonatan.nusabank.core.common.AppDispatchers
import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.core.network.safeApiCall
import com.yonatan.nusabank.data.local.dao.TransactionDao
import com.yonatan.nusabank.data.mapper.toDomain
import com.yonatan.nusabank.data.mapper.toEntity
import com.yonatan.nusabank.data.mock.MockBankingData
import com.yonatan.nusabank.data.remote.api.TransactionApiService
import com.yonatan.nusabank.domain.model.transaction.BankTransaction
import com.yonatan.nusabank.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class TransactionRepositoryImpl @Inject constructor(
    private val api: TransactionApiService,
    private val dao: TransactionDao,
    private val dispatchers: AppDispatchers
) : TransactionRepository {
    override fun getTransactions(accountNumber: String, fromDate: String, toDate: String): Flow<Resource<List<BankTransaction>>> = flow {
        emit(Resource.Loading)
        val cached = dao.observeTransactions(accountNumber).first().map { it.toDomain() }
        if (cached.isNotEmpty()) emit(Resource.Success(cached))
        val remote = safeApiCall(dispatchers) { api.getTransactions(accountNumber, fromDate, toDate, 1, 30) }
        when (remote) {
            is Resource.Success -> {
                val domain = remote.data.map { it.toDomain() }
                dao.clearTransactions(accountNumber)
                dao.upsertTransactions(domain.map { it.toEntity() })
                emit(Resource.Success(domain))
            }
            is Resource.Error -> if (cached.isEmpty()) {
                if (BuildConfig.ENABLE_MOCK_FALLBACK) emit(Resource.Success(MockBankingData.transactions(accountNumber)))
                else emit(Resource.Error(remote.message, remote.code))
            }
            is Resource.Loading -> Unit
        }
    }
}
