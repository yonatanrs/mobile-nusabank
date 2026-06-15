package com.yonatan.nusabank.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yonatan.nusabank.core.common.Resource
import com.yonatan.nusabank.domain.usecase.auth.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(private val loginUseCase: LoginUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onUsernameChanged(value: String) { _uiState.value = _uiState.value.copy(username = value, errorMessage = null) }
    fun onPasswordChanged(value: String) { _uiState.value = _uiState.value.copy(password = value, errorMessage = null) }

    fun login() = viewModelScope.launch {
        loginUseCase(_uiState.value.username, _uiState.value.password).collect { result ->
            _uiState.value = when (result) {
                is Resource.Loading -> _uiState.value.copy(isLoading = true, errorMessage = null)
                is Resource.Success -> _uiState.value.copy(isLoading = false, isLoginSuccess = true)
                is Resource.Error -> _uiState.value.copy(isLoading = false, errorMessage = result.message)
            }
        }
    }
}
