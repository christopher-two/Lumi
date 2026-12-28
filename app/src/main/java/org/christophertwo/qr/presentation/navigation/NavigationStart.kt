package org.christophertwo.qr.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.christophertwo.qr.core.common.route.RoutesStart
import org.christophertwo.qr.generator.presentation.QrGeneratorRoute
import org.christophertwo.qr.onboarding.presentation.OnboardingRoute
import org.christophertwo.qr.scanner.presentation.QrScannerRoute
import org.koin.androidx.compose.koinViewModel

@Composable
fun NavigationStart(
    navController: NavHostController,
    startDestination: String = RoutesStart.Onboarding.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(RoutesStart.Onboarding.route) {
            OnboardingRoute(
                viewModel = koinViewModel(),
                navController = navController
            )
        }
        composable(RoutesStart.Generator.route) {
            QrGeneratorRoute(
                viewModel = koinViewModel(),
                onOpenScanner = {
                    navController.navigate(RoutesStart.Scanner.route) {
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(RoutesStart.Scanner.route) {
            QrScannerRoute(
                viewModel = koinViewModel(),
                onClose = {
                    if (!navController.popBackStack()) {
                        navController.navigate(RoutesStart.Generator.route) {
                            launchSingleTop = true
                        }
                    }
                }
            )
        }
    }
}
