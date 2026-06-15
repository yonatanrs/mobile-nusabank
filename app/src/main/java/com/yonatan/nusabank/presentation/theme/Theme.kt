package com.yonatan.nusabank.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = BankGreen,
    secondary = BankGold,
    background = BankCream,
    surface = BankCream,
    onPrimary = BankCream,
    onSecondary = BankInk,
    onBackground = BankInk,
    onSurface = BankInk
)

@Composable
fun NusaBankTheme(darkTheme: Boolean = false, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = NusaTypography,
        content = content
    )
}
