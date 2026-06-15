package com.yonatan.nusabank.data.repository

import com.yonatan.nusabank.BuildConfig
import com.yonatan.nusabank.core.common.AppDispatchers
import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.core.network.safeApiCall
import com.yonatan.nusabank.data.local.dao.AccountDao
import com.yonatan.nusabank.data.mapper.toDomain
import com.yonatan.nusabank.data.mapper.toEntity
import com.yonatan.nusabank.data.mock.MockBankingData
import com.yonatan.nusabank.data.remote.api.AccountApiService
import com.yonatan.nusabank.domain.model.account.AuditEvent
import com.yonatan.nusabank.domain.model.account.BankAccount
import com.yonatan.nusabank.domain.model.account.BankingInsightSummary
import com.yonatan.nusabank.domain.model.account.CustomerProfile
import com.yonatan.nusabank.domain.model.account.DebitCard
import com.yonatan.nusabank.domain.model.account.ScheduledTransfer
import com.yonatan.nusabank.domain.model.account.SecurityChecklistItem
import com.yonatan.nusabank.domain.model.account.SmartNotification
import com.yonatan.nusabank.domain.model.account.SpendingCategory
import com.yonatan.nusabank.domain.repository.AccountRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor(
    private val api: AccountApiService,
    private val accountDao: AccountDao,
    private val dispatchers: AppDispatchers
) : AccountRepository {
    override fun getAccounts(): Flow<Resource<List<BankAccount>>> = flow {
        emit(Resource.Loading)
        val cached = accountDao.observeAccounts().first().map { it.toDomain() }
        if (cached.isNotEmpty()) emit(Resource.Success(cached))

        val remote = safeApiCall(dispatchers) { api.getAccounts() }
        when (remote) {
            is Resource.Success -> {
                accountDao.clearAccounts()
                accountDao.upsertAccounts(remote.data.map { it.toEntity(System.currentTimeMillis()) })
                emit(Resource.Success(accountDao.observeAccounts().first().map { it.toDomain() }))
            }
            is Resource.Error -> {
                if (cached.isEmpty()) {
                    if (BuildConfig.ENABLE_MOCK_FALLBACK) {
                        val demo = MockBankingData.accounts()
                        accountDao.upsertAccounts(demo.map { it.toEntity(System.currentTimeMillis()) })
                        emit(Resource.Success(demo))
                    } else {
                        emit(Resource.Error(remote.message, remote.code))
                    }
                }
            }
            is Resource.Loading -> Unit
        }
    }

    override fun getBalance(accountNumber: String): Flow<Resource<BankAccount>> = flow {
        emit(Resource.Loading)
        val account = accountDao.observeAccounts().first().map { it.toDomain() }.firstOrNull { it.accountNumber == accountNumber }
        if (account != null) {
            emit(Resource.Success(account))
        } else if (BuildConfig.ENABLE_MOCK_FALLBACK) {
            emit(Resource.Success(MockBankingData.accounts().first()))
        } else {
            emit(Resource.Error("Account not found in local cache. Refresh account data first."))
        }
    }

    override fun getProfile(): Flow<Resource<CustomerProfile>> = flow {
        emit(Resource.Loading)
        when (val remote = safeApiCall(dispatchers) { api.getProfile().toDomain() }) {
            is Resource.Success -> emit(Resource.Success(remote.data))
            is Resource.Error -> emit(Resource.Error(remote.message, remote.code))
            is Resource.Loading -> Unit
        }
    }

    override fun getInsightSummary(): Flow<Resource<BankingInsightSummary>> = flow {
        emit(Resource.Loading)
        when (val remote = safeApiCall(dispatchers) { api.getInsightSummary().toDomain() }) {
            is Resource.Success -> emit(Resource.Success(remote.data))
            is Resource.Error -> emit(Resource.Error(remote.message, remote.code))
            is Resource.Loading -> Unit
        }
    }

    override fun getSpendingCategories(): Flow<Resource<List<SpendingCategory>>> = flow {
        emit(Resource.Loading)
        when (val remote = safeApiCall(dispatchers) { api.getSpendingCategories().map { it.toDomain() } }) {
            is Resource.Success -> emit(Resource.Success(remote.data))
            is Resource.Error -> emit(Resource.Error(remote.message, remote.code))
            is Resource.Loading -> Unit
        }
    }

    override fun getCards(): Flow<Resource<List<DebitCard>>> = flow {
        emit(Resource.Loading)
        when (val remote = safeApiCall(dispatchers) { api.getCards().map { it.toDomain() } }) {
            is Resource.Success -> emit(Resource.Success(remote.data))
            is Resource.Error -> emit(Resource.Error(remote.message, remote.code))
            is Resource.Loading -> Unit
        }
    }

    override fun getNotifications(): Flow<Resource<List<SmartNotification>>> = flow {
        emit(Resource.Loading)
        when (val remote = safeApiCall(dispatchers) { api.getNotifications().map { it.toDomain() } }) {
            is Resource.Success -> emit(Resource.Success(remote.data))
            is Resource.Error -> emit(Resource.Error(remote.message, remote.code))
            is Resource.Loading -> Unit
        }
    }

    override fun getScheduledTransfers(): Flow<Resource<List<ScheduledTransfer>>> = flow {
        emit(Resource.Loading)
        when (val remote = safeApiCall(dispatchers) { api.getScheduledTransfers().map { it.toDomain() } }) {
            is Resource.Success -> emit(Resource.Success(remote.data))
            is Resource.Error -> emit(Resource.Error(remote.message, remote.code))
            is Resource.Loading -> Unit
        }
    }

    override fun getSecurityChecklist(): Flow<Resource<List<SecurityChecklistItem>>> = flow {
        emit(Resource.Loading)
        when (val remote = safeApiCall(dispatchers) { api.getSecurityChecklist().map { it.toDomain() } }) {
            is Resource.Success -> emit(Resource.Success(remote.data))
            is Resource.Error -> emit(Resource.Error(remote.message, remote.code))
            is Resource.Loading -> Unit
        }
    }

    override fun getAuditEvents(): Flow<Resource<List<AuditEvent>>> = flow {
        emit(Resource.Loading)
        when (val remote = safeApiCall(dispatchers) { api.getAuditEvents().map { it.toDomain() } }) {
            is Resource.Success -> emit(Resource.Success(remote.data))
            is Resource.Error -> emit(Resource.Error(remote.message, remote.code))
            is Resource.Loading -> Unit
        }
    }
}
