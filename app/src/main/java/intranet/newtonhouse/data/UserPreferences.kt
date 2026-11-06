package intranet.newtonhouse.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore("user_prefs")

@Singleton
class UserPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val TOKEN = stringPreferencesKey("access_token")
    private val LANG = stringPreferencesKey("language")
    private val BIOMETRIC = booleanPreferencesKey("biometric_enabled")

    suspend fun saveAccessToken(token: String) {
        context.dataStore.edit { it[TOKEN] = token }
    }

    suspend fun getAccessToken(): String? =
        context.dataStore.data.map { it[TOKEN] }.first()

    suspend fun setLanguage(lang: String) {
        context.dataStore.edit { it[LANG] = lang }
    }

    suspend fun setBiometricEnabled(enabled: Boolean) {
        context.dataStore.edit { it[BIOMETRIC] = enabled }
    }

    suspend fun isBiometricEnabled(): Boolean =
        context.dataStore.data.map { it[BIOMETRIC] ?: false }.first()

    private val NOTIFICATIONS = booleanPreferencesKey("notifications_enabled")

    suspend fun getLanguage(): String =
        context.dataStore.data.map { it[LANG] ?: "en" }.first()

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[NOTIFICATIONS] = enabled }
    }

    suspend fun isNotificationsEnabled(): Boolean =
        context.dataStore.data.map { it[NOTIFICATIONS] ?: true }.first()

    suspend fun clearSession() {
        context.dataStore.edit { it.remove(TOKEN) }
    }
}