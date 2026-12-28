package org.christophertwo.qr.onboarding.presentation.model

import androidx.annotation.DrawableRes

data class OnboardingPage(
    val title: String,
    val description: String,
    @DrawableRes val iconRes: Int
)
