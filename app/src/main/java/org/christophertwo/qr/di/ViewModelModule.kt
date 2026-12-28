package org.christophertwo.qr.di

import org.christophertwo.qr.generator.presentation.QrGeneratorViewModel
import org.christophertwo.qr.onboarding.presentation.OnboardingViewModel
import org.christophertwo.qr.scanner.presentation.QrScannerViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule: Module
    get() = module {
        viewModelOf(::QrGeneratorViewModel)
        viewModelOf(::QrScannerViewModel)
        viewModelOf(::OnboardingViewModel)
    }
