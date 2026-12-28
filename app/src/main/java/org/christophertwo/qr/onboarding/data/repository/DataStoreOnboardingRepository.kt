package org.christophertwo.qr.onboarding.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import org.christophertwo.qr.onboarding.domain.repository.OnboardingRepository
import java.io.IOException

class DataStoreOnboardingRepository(
    private val dataStore: DataStore<Preferences>
) : OnboardingRepository {

    private val onboardingCompletedKey = booleanPreferencesKey("onboarding_completed")

    override fun isOnboardingCompleted(): Flow<Boolean> {
        return dataStore.data
            .catch { exception ->
                if (exception is IOException) {
                    emit(emptyPreferences())
                } else {
                    throw exception
                }
            }
            .map { preferences ->
                preferences[onboardingCompletedKey] ?: false
            }
    }

    override suspend fun setOnboardingCompleted(): Result<Unit> {
        return try {
            dataStore.edit { preferences ->
                preferences[onboardingCompletedKey] = true
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
