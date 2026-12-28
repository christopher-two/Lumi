package org.christophertwo.qr.onboarding.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import org.christophertwo.qr.core.common.route.RoutesStart
import org.christophertwo.qr.onboarding.presentation.effect.NavigateToGeneratorEffect

@Composable
fun OnboardingRoute(
    viewModel: OnboardingViewModel,
    navController: NavController
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                NavigateToGeneratorEffect -> {
                    navController.navigate(RoutesStart.Generator.route) {
                        popUpTo(RoutesStart.Onboarding.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
        }
    }

    OnboardingScreen(
        state = state,
        onIntent = viewModel::onIntent
    )
}
