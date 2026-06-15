package com.yonatan.nusabank.presentation.transfer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.domain.model.policy.TransferRiskLevel
import com.yonatan.nusabank.domain.model.transfer.Beneficiary
import com.yonatan.nusabank.domain.usecase.transfer.ExecuteTransferUseCase
import com.yonatan.nusabank.domain.usecase.transfer.GetBeneficiariesUseCase
import com.yonatan.nusabank.domain.usecase.transfer.GetDailyLimitUseCase
import com.yonatan.nusabank.domain.usecase.transfer.InquiryTransferUseCase
import com.yonatan.nusabank.domain.usecase.transfer.ValidateTransferPolicyUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransferViewModel @Inject constructor(
    private val inquiryUseCase: InquiryTransferUseCase,
    private val executeUseCase: ExecuteTransferUseCase,
    private val validateTransferPolicyUseCase: ValidateTransferPolicyUseCase,
    private val getBeneficiariesUseCase: GetBeneficiariesUseCase,
    private val getDailyLimitUseCase: GetDailyLimitUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(TransferUiState().withPolicyRecalculated())
    val uiState: StateFlow<TransferUiState> = _uiState.asStateFlow()

    init {
        loadServerTransferContext()
    }

    private fun loadServerTransferContext() {
        viewModelScope.launch {
            getBeneficiariesUseCase().collect { result ->
                if (result is Resource.Success && result.data.isNotEmpty()) {
                    val first = result.data.first()
                    _uiState.value = _uiState.value.copy(
                        beneficiaries = result.data,
                        selectedBeneficiary = first,
                        destinationAccountNumber = first.accountNumber,
                        bankCode = first.bankCode
                    ).withPolicyRecalculated()
                }
            }
        }
        viewModelScope.launch {
            getDailyLimitUseCase().collect { result ->
                if (result is Resource.Success) {
                    _uiState.value = _uiState.value.copy(
                        dailyLimit = result.data.limitAmount,
                        usedLimit = result.data.usedAmount
                    ).withPolicyRecalculated()
                }
            }
        }
    }

    fun selectBeneficiary(beneficiary: Beneficiary) {
        _uiState.value = _uiState.value.copy(
            selectedBeneficiary = beneficiary,
            destinationAccountNumber = beneficiary.accountNumber,
            bankCode = beneficiary.bankCode,
            errorMessage = null
        ).withPolicyRecalculated()
    }

    fun onDestination(value: String) {
        _uiState.value = _uiState.value.copy(
            destinationAccountNumber = value.filter { it.isDigit() },
            selectedBeneficiary = null,
            errorMessage = null
        ).withPolicyRecalculated()
    }

    fun onAmount(value: String) {
        _uiState.value = _uiState.value.copy(
            amount = value.filter { it.isDigit() },
            errorMessage = null
        ).withPolicyRecalculated()
    }

    fun onRemark(value: String) {
        _uiState.value = _uiState.value.copy(remark = value, errorMessage = null).withPolicyRecalculated()
    }

    fun onPin(value: String) {
        _uiState.value = _uiState.value.copy(pin = value.filter { it.isDigit() }.take(6), errorMessage = null)
    }

    fun onTransferMode(mode: TransferMode) {
        _uiState.value = _uiState.value.copy(
            transferMode = mode,
            scheduleDate = if (mode == TransferMode.REAL_TIME) "Today" else "2026-06-20",
            errorMessage = null
        ).withPolicyRecalculated()
    }

    fun onScheduleDate(value: String) {
        _uiState.value = _uiState.value.copy(scheduleDate = value, errorMessage = null).withPolicyRecalculated()
    }

    fun toggleSaveBeneficiary() {
        _uiState.value = _uiState.value.copy(saveBeneficiary = !_uiState.value.saveBeneficiary)
    }

    fun backToForm() {
        _uiState.value = _uiState.value.copy(step = TransferStep.FORM, errorMessage = null).withPolicyRecalculated()
    }

    fun proceedToPin() {
        val current = _uiState.value.withPolicyRecalculated()
        if (current.policyDecision?.allowExecution == false) {
            _uiState.value = current.copy(errorMessage = current.policyDecision.summary)
            return
        }
        _uiState.value = current.copy(step = TransferStep.PIN, errorMessage = null)
    }

    fun inquiry() = viewModelScope.launch {
        val current = _uiState.value.withPolicyRecalculated()
        val decision = current.policyDecision
        if (decision?.allowInquiry == false) {
            _uiState.value = current.copy(errorMessage = decision.summary)
            return@launch
        }

        _uiState.value = current
        inquiryUseCase(
            current.sourceAccountNumber,
            current.destinationAccountNumber,
            current.bankCode,
            current.amount.toLongOrNull() ?: 0L,
            current.remark
        ).collect { result ->
            _uiState.value = when (result) {
                is Resource.Loading -> _uiState.value.copy(isLoading = true, errorMessage = null)
                is Resource.Success -> _uiState.value.copy(isLoading = false, inquiry = result.data, step = TransferStep.CONFIRMATION, errorMessage = null)
                is Resource.Error -> _uiState.value.copy(isLoading = false, errorMessage = result.message)
            }
        }
    }

    fun execute() = viewModelScope.launch {
        val s = _uiState.value.withPolicyRecalculated()
        if (s.policyDecision?.allowExecution == false) {
            _uiState.value = s.copy(errorMessage = s.policyDecision.summary)
            return@launch
        }

        executeUseCase(s.inquiry?.inquiryId.orEmpty(), s.pin, s.idempotencyKey).collect { result ->
            _uiState.value = when (result) {
                is Resource.Loading -> _uiState.value.copy(isLoading = true, errorMessage = null)
                is Resource.Success -> _uiState.value.copy(isLoading = false, receipt = result.data, step = TransferStep.RECEIPT, errorMessage = null, pin = "")
                is Resource.Error -> _uiState.value.copy(isLoading = false, errorMessage = result.message)
            }
        }
    }

    private fun TransferUiState.withPolicyRecalculated(): TransferUiState {
        val amountValue = amount.toLongOrNull() ?: 0L
        val decision = validateTransferPolicyUseCase(
            sourceAccountNumber = sourceAccountNumber,
            sourceAvailableBalance = sourceAvailableBalance,
            destinationAccountNumber = destinationAccountNumber,
            bankCode = bankCode,
            amount = amountValue,
            remark = remark,
            isTrustedBeneficiary = selectedBeneficiary?.isFavorite == true,
            transferMode = transferMode.name,
            scheduleDate = scheduleDate,
            dailyLimit = dailyLimit,
            usedLimit = usedLimit
        )
        return copy(
            policyDecision = decision,
            riskLevel = when (decision.riskLevel) {
                TransferRiskLevel.LOW -> RiskLevel.LOW
                TransferRiskLevel.MEDIUM -> RiskLevel.MEDIUM
                TransferRiskLevel.HIGH, TransferRiskLevel.BLOCKED -> RiskLevel.HIGH
            }
        )
    }
}
