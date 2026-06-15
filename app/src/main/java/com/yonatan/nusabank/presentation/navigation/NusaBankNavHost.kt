package com.yonatan.nusabank.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yonatan.nusabank.presentation.dashboard.DashboardScreen
import com.yonatan.nusabank.presentation.dashboard.DashboardViewModel
import com.yonatan.nusabank.presentation.login.LoginScreen
import com.yonatan.nusabank.presentation.login.LoginViewModel
import com.yonatan.nusabank.presentation.transfer.TransferScreen
import com.yonatan.nusabank.presentation.transfer.TransferViewModel

object Routes {
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard"
    const val TRANSFER = "transfer"
}

@Composable
fun NusaBankNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) {
            val vm: LoginViewModel = hiltViewModel()
            val state by vm.uiState.collectAsState()
            LoginScreen(
                state = state,
                onUsername = vm::onUsernameChanged,
                onPassword = vm::onPasswordChanged,
                onLogin = vm::login,
                onSuccess = {
                    navController.navigate(Routes.DASHBOARD) { popUpTo(Routes.LOGIN) { inclusive = true } }
                }
            )
        }
        composable(Routes.DASHBOARD) {
            val vm: DashboardViewModel = hiltViewModel()
            val state by vm.uiState.collectAsState()
            DashboardScreen(state, onTransfer = { navController.navigate(Routes.TRANSFER) }, onToggleBalance = vm::toggleBalance)
        }
        composable(Routes.TRANSFER) {
            val vm: TransferViewModel = hiltViewModel()
            val state by vm.uiState.collectAsState()
            TransferScreen(
                state = state,
                onDestination = vm::onDestination,
                onAmount = vm::onAmount,
                onRemark = vm::onRemark,
                onPin = vm::onPin,
                onInquiry = vm::inquiry,
                onProceedToPin = vm::proceedToPin,
                onExecute = vm::execute,
                onBackHome = { navController.popBackStack(Routes.DASHBOARD, false) },
                onBackToForm = vm::backToForm,
                onBeneficiary = vm::selectBeneficiary,
                onTransferMode = vm::onTransferMode,
                onScheduleDate = vm::onScheduleDate,
                onToggleSaveBeneficiary = vm::toggleSaveBeneficiary
            )
        }
    }
}
