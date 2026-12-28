package org.christophertwo.qr.onboarding.domain.usecase

import kotlinx.coroutines.flow.Flow
import org.christophertwo.qr.onboarding.domain.repository.OnboardingRepository

class IsOnboardingCompletedUseCase(
    private val onboardingRepository: OnboardingRepository
) {
    operator fun invoke(): Flow<Boolean> {
        return onboardingRepository.isOnboardingCompleted()
    }
}
