package org.christophertwo.qr.di

import org.christophertwo.qr.core.common.di.DiQualifiers
import org.christophertwo.qr.generator.data.remote.GeminiQrRemoteDataSource
import org.christophertwo.qr.generator.data.repository.QrGenerationRepositoryImpl
import org.christophertwo.qr.generator.data.repository.QrImageRepositoryImpl
import org.christophertwo.qr.generator.domain.repository.QrGenerationRepository
import org.christophertwo.qr.generator.domain.repository.QrImageRepository
import org.christophertwo.qr.onboarding.data.repository.DataStoreOnboardingRepository
import org.christophertwo.qr.onboarding.domain.repository.OnboardingRepository
import org.christophertwo.qr.scanner.data.repository.MlKitBarcodeScannerRepositoryImpl
import org.christophertwo.qr.scanner.domain.repository.BarcodeScanningRepository
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val repositoryModule: Module
    get() = module {
        single<OnboardingRepository> {
            DataStoreOnboardingRepository(get(qualifier = DiQualifiers.SETTINGS_DATASTORE))
        }
        single { GeminiQrRemoteDataSource() }
        factoryOf(::QrGenerationRepositoryImpl).bind<QrGenerationRepository>()
        singleOf(::QrImageRepositoryImpl).bind<QrImageRepository>()
        factoryOf(::MlKitBarcodeScannerRepositoryImpl).bind<BarcodeScanningRepository>()
    }
