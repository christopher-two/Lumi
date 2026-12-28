package org.christophertwo.qr.onboarding.domain.usecase

import org.christophertwo.qr.onboarding.domain.repository.OnboardingRepository

class CompleteOnboardingUseCase(
    private val onboardingRepository: OnboardingRepository
) {
    suspend operator fun invoke(): Result<Unit> {
        return onboardingRepository.setOnboardingCompleted()
    }
}
