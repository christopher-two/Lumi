package org.christophertwo.qr.core.common.di

import org.koin.core.qualifier.named

object DiQualifiers {
    val SETTINGS_DATASTORE = named("SettingsDataStore")
}
