package com.yonatan.nusabank.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.domain.model.account.BankAccount
import com.yonatan.nusabank.domain.usecase.account.GetAccountsUseCase
import com.yonatan.nusabank.domain.usecase.account.GetAuditEventsUseCase
import com.yonatan.nusabank.domain.usecase.account.GetCardsUseCase
import com.yonatan.nusabank.domain.usecase.account.GetInsightSummaryUseCase
import com.yonatan.nusabank.domain.usecase.account.GetNotificationsUseCase
import com.yonatan.nusabank.domain.usecase.account.GetProfileUseCase
import com.yonatan.nusabank.domain.usecase.account.GetScheduledTransfersUseCase
import com.yonatan.nusabank.domain.usecase.account.GetSecurityChecklistUseCase
import com.yonatan.nusabank.domain.usecase.account.GetSpendingCategoriesUseCase
import com.yonatan.nusabank.domain.usecase.transaction.GetTransactionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getAccountsUseCase: GetAccountsUseCase,
    private val getTransactionsUseCase: GetTransactionsUseCase,
    private val getProfileUseCase: GetProfileUseCase,
    private val getInsightSummaryUseCase: GetInsightSummaryUseCase,
    private val getSpendingCategoriesUseCase: GetSpendingCategoriesUseCase,
    private val getCardsUseCase: GetCardsUseCase,
    private val getNotificationsUseCase: GetNotificationsUseCase,
    private val getScheduledTransfersUseCase: GetScheduledTransfersUseCase,
    private val getSecurityChecklistUseCase: GetSecurityChecklistUseCase,
    private val getAuditEventsUseCase: GetAuditEventsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init { refreshDashboard() }

    fun refreshDashboard() {
        loadAccounts()
        loadProfile()
        loadInsightSummary()
        loadSpendingCategories()
        loadCards()
        loadNotifications()
        loadScheduledTransfers()
        loadSecurityChecklist()
        loadAuditEvents()
    }

    fun loadAccounts() = viewModelScope.launch {
        getAccountsUseCase().collect { result ->
            when (result) {
                is Resource.Loading -> _uiState.value = _uiState.value.copy(isLoading = true)
                is Resource.Success -> {
                    val selected = result.data.firstOrNull()
                    _uiState.value = _uiState.value.copy(isLoading = false, accounts = result.data, selectedAccount = selected)
                    selected?.let { loadTransactions(it.accountNumber) }
                }
                is Resource.Error -> _uiState.value = _uiState.value.copy(isLoading = false, errorMessage = result.message)
            }
        }
    }

    fun selectAccount(account: BankAccount) {
        _uiState.value = _uiState.value.copy(selectedAccount = account)
        loadTransactions(account.accountNumber)
    }

    fun toggleBalance() { _uiState.value = _uiState.value.copy(balanceVisible = !_uiState.value.balanceVisible) }

    private fun loadTransactions(accountNumber: String) = viewModelScope.launch {
        getTransactionsUseCase(accountNumber).collect { result ->
            if (result is Resource.Success) _uiState.value = _uiState.value.copy(transactions = result.data)
        }
    }

    private fun loadProfile() = viewModelScope.launch {
        getProfileUseCase().collect { result ->
            if (result is Resource.Success) _uiState.value = _uiState.value.copy(profile = result.data)
        }
    }

    private fun loadInsightSummary() = viewModelScope.launch {
        getInsightSummaryUseCase().collect { result ->
            if (result is Resource.Success) {
                val data = result.data
                _uiState.value = _uiState.value.copy(
                    insightSummary = data,
                    securityScore = data.financialHealthScore,
                    monthlyIncome = data.monthlyIncome,
                    monthlyExpense = data.monthlyExpense,
                    transferLimitDaily = data.availableDailyLimit
                )
            }
        }
    }

    private fun loadSpendingCategories() = viewModelScope.launch {
        getSpendingCategoriesUseCase().collect { result ->
            if (result is Resource.Success) _uiState.value = _uiState.value.copy(spendingCategories = result.data)
        }
    }

    private fun loadCards() = viewModelScope.launch {
        getCardsUseCase().collect { result ->
            if (result is Resource.Success) _uiState.value = _uiState.value.copy(cards = result.data)
        }
    }

    private fun loadNotifications() = viewModelScope.launch {
        getNotificationsUseCase().collect { result ->
            if (result is Resource.Success) _uiState.value = _uiState.value.copy(notifications = result.data)
        }
    }

    private fun loadScheduledTransfers() = viewModelScope.launch {
        getScheduledTransfersUseCase().collect { result ->
            if (result is Resource.Success) _uiState.value = _uiState.value.copy(scheduledTransfers = result.data)
        }
    }

    private fun loadSecurityChecklist() = viewModelScope.launch {
        getSecurityChecklistUseCase().collect { result ->
            if (result is Resource.Success) _uiState.value = _uiState.value.copy(securityChecklist = result.data)
        }
    }

    private fun loadAuditEvents() = viewModelScope.launch {
        getAuditEventsUseCase().collect { result ->
            if (result is Resource.Success) _uiState.value = _uiState.value.copy(auditEvents = result.data)
        }
    }
}
