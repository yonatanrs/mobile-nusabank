package com.yonatan.nusabank.presentation.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.yonatan.nusabank.presentation.components.NusaBankLogo
import com.yonatan.nusabank.presentation.components.NusaInput
import com.yonatan.nusabank.presentation.components.NusaPrimaryButton
import com.yonatan.nusabank.presentation.components.SoftCard
import com.yonatan.nusabank.presentation.theme.BankBlue
import com.yonatan.nusabank.presentation.theme.BankCream
import com.yonatan.nusabank.presentation.theme.BankGold
import com.yonatan.nusabank.presentation.theme.BankGreen

@Composable
fun LoginScreen(
    state: LoginUiState,
    onUsername: (String) -> Unit,
    onPassword: (String) -> Unit,
    onLogin: () -> Unit,
    onSuccess: () -> Unit
) {
    LaunchedEffect(state.isLoginSuccess) {
        if (state.isLoginSuccess) onSuccess()
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BankCream, Color.White)))
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            NusaBankLogo(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )

            Spacer(Modifier.height(10.dp))

            Text(
                "Secure mobile banking",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color = BankBlue
            )
            Text(
                "Clean Architecture, MVVM, Hilt, Retrofit, Room, and secure token flow",
                color = Color.DarkGray
            )

            Spacer(Modifier.height(26.dp))

            SoftCard {
                Text("Welcome back", fontWeight = FontWeight.ExtraBold, color = BankGreen, style = MaterialTheme.typography.titleLarge)
                Text("Sign in to continue to your NusaBank workspace", color = Color.Gray)
                Spacer(Modifier.height(6.dp))
                NusaInput(state.username, "Username", onValueChange = onUsername)
                NusaInput(
                    state.password,
                    "Password",
                    visualTransformation = PasswordVisualTransformation(),
                    onValueChange = onPassword
                )
                if (state.errorMessage != null) {
                    Text(state.errorMessage, color = MaterialTheme.colorScheme.error)
                }
                Spacer(Modifier.height(8.dp))
                NusaPrimaryButton(
                    text = if (state.isLoading) "Signing in" else "Secure Login",
                    enabled = !state.isLoading,
                    onClick = onLogin
                )
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        color = BankGold
                    )
                }
            }

            Spacer(Modifier.height(16.dp))
            Text(
                "Demo backend fallback is active, so you can run the app without a real server.",
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
