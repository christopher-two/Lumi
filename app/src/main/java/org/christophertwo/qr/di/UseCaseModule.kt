package org.christophertwo.qr.di

import org.christophertwo.qr.generator.domain.usecase.BuildQrPayloadUseCase
import org.christophertwo.qr.generator.domain.usecase.GenerateQrContentUseCase
import org.christophertwo.qr.generator.domain.usecase.SaveQrImageUseCase
import org.christophertwo.qr.onboarding.domain.usecase.CompleteOnboardingUseCase
import org.christophertwo.qr.onboarding.domain.usecase.IsOnboardingCompletedUseCase
import org.christophertwo.qr.scanner.domain.usecase.ScanBarcodeUseCase
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val useCaseModule: Module
    get() = module {
        factoryOf(::CompleteOnboardingUseCase)
        factoryOf(::IsOnboardingCompletedUseCase)
        factoryOf(::GenerateQrContentUseCase)
        factoryOf(::BuildQrPayloadUseCase)
        factoryOf(::SaveQrImageUseCase)
        factoryOf(::ScanBarcodeUseCase)
    }
