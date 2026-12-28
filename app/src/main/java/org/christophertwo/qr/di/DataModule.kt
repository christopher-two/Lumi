package org.christophertwo.qr.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import org.christophertwo.qr.core.common.di.DiQualifiers
import org.christophertwo.qr.generator.data.local.media.QrImageLocalDataSource
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "settings_prefs")

val DataModule: Module
    get() = module {
        single(qualifier = DiQualifiers.SETTINGS_DATASTORE) {
            androidContext().settingsDataStore
        }
        single {
            QrImageLocalDataSource(androidContext())
        }
    }
