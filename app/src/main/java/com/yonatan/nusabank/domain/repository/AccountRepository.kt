package com.yonatan.nusabank.domain.repository

import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.domain.model.account.AuditEvent
import com.yonatan.nusabank.domain.model.account.BankAccount
import com.yonatan.nusabank.domain.model.account.BankingInsightSummary
import com.yonatan.nusabank.domain.model.account.CustomerProfile
import com.yonatan.nusabank.domain.model.account.DebitCard
import com.yonatan.nusabank.domain.model.account.ScheduledTransfer
import com.yonatan.nusabank.domain.model.account.SecurityChecklistItem
import com.yonatan.nusabank.domain.model.account.SmartNotification
import com.yonatan.nusabank.domain.model.account.SpendingCategory
import kotlinx.coroutines.flow.Flow

interface AccountRepository {
    fun getProfile(): Flow<Resource<CustomerProfile>>
    fun getAccounts(): Flow<Resource<List<BankAccount>>>
    fun getBalance(accountNumber: String): Flow<Resource<BankAccount>>
    fun getInsightSummary(): Flow<Resource<BankingInsightSummary>>
    fun getSpendingCategories(): Flow<Resource<List<SpendingCategory>>>
    fun getCards(): Flow<Resource<List<DebitCard>>>
    fun getNotifications(): Flow<Resource<List<SmartNotification>>>
    fun getScheduledTransfers(): Flow<Resource<List<ScheduledTransfer>>>
    fun getSecurityChecklist(): Flow<Resource<List<SecurityChecklistItem>>>
    fun getAuditEvents(): Flow<Resource<List<AuditEvent>>>
}
