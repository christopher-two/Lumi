package org.christophertwo.qr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.flow.firstOrNull
import org.christophertwo.qr.core.common.route.RoutesStart
import org.christophertwo.qr.core.ui.theme.QrTheme
import org.christophertwo.qr.onboarding.domain.usecase.IsOnboardingCompletedUseCase
import org.christophertwo.qr.presentation.navigation.NavigationStart
import org.koin.compose.koinInject

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val isOnboardingCompleted = koinInject<IsOnboardingCompletedUseCase>()
            var startDestination by remember { mutableStateOf<String?>(null) }

            LaunchedEffect(Unit) {
                val onboardingCompleted = isOnboardingCompleted().firstOrNull() == true
                startDestination = if (onboardingCompleted) {
                    RoutesStart.Generator.route
                } else {
                    RoutesStart.Onboarding.route
                }
            }

            QrTheme {
                startDestination?.let { destination ->
                    NavigationStart(
                        navController = navController,
                        startDestination = destination
                    )
                }
            }
        }
    }
}
