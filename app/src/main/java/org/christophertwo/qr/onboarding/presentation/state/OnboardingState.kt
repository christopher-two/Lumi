package org.christophertwo.qr.onboarding.presentation.state

import androidx.compose.runtime.Immutable

@Immutable
data class OnboardingState(
    val isCompleting: Boolean = false,
    val error: String? = null
)
