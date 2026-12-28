package org.christophertwo.qr.onboarding.domain.repository

import kotlinx.coroutines.flow.Flow

interface OnboardingRepository {
    /**
     * Emite si el onboarding ya fue completado por el usuario.
     */
    fun isOnboardingCompleted(): Flow<Boolean>

    /**
     * Marca el onboarding como completado de forma persistente.
     */
    suspend fun setOnboardingCompleted(): Result<Unit>
}
