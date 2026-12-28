package org.christophertwo.qr.onboarding.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.christophertwo.qr.onboarding.domain.usecase.CompleteOnboardingUseCase
import org.christophertwo.qr.onboarding.presentation.effect.NavigateToGeneratorEffect
import org.christophertwo.qr.onboarding.presentation.effect.OnboardingEffect
import org.christophertwo.qr.onboarding.presentation.intent.CompleteOnboardingIntent
import org.christophertwo.qr.onboarding.presentation.intent.OnboardingIntent
import org.christophertwo.qr.onboarding.presentation.state.OnboardingState

class OnboardingViewModel(
    private val completeOnboardingUseCase: CompleteOnboardingUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(OnboardingState())
    val state = _state.asStateFlow()

    private val _effect = Channel<OnboardingEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    private var onboardingCompleted = false

    fun onIntent(intent: OnboardingIntent) {
        when (intent) {
            CompleteOnboardingIntent -> completeOnboarding()
        }
    }

    private fun completeOnboarding() {
        if (_state.value.isCompleting || onboardingCompleted) return

        viewModelScope.launch {
            _state.update { it.copy(isCompleting = true, error = null) }
            completeOnboardingUseCase().fold(
                onSuccess = {
                    onboardingCompleted = true
                    _state.update { it.copy(isCompleting = false) }
                    _effect.send(NavigateToGeneratorEffect)
                },
                onFailure = { throwable ->
                    _state.update {
                        it.copy(
                            isCompleting = false,
                            error = throwable.message
                                ?: "No se pudo guardar el progreso del onboarding."
                        )
                    }
                }
            )
        }
    }
}
