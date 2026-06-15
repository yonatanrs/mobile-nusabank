package com.yonatan.nusabank

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.isSystemInDarkTheme
import com.yonatan.nusabank.presentation.navigation.NusaBankNavHost
import com.yonatan.nusabank.presentation.theme.NusaBankTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContent {
            NusaBankTheme(darkTheme = isSystemInDarkTheme()) {
                NusaBankNavHost()
            }
        }
    }
}
