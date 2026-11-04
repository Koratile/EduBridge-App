package intranet.newtonhouse.data

import android.content.Context
import android.content.SharedPreferences

class UserPreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("newtonhouse_prefs", Context.MODE_PRIVATE)

    fun saveAccessToken(token: String) {
        prefs.edit().putString("access_token", token).apply()
    }

    fun getAccessToken(): String? {
        return prefs.getString("access_token", null)
    }

    fun clear() {
        prefs.edit().clear().apply()
    }

    fun saveRefreshToken(token: String) { /* prefs.edit().putString("refresh_token", token).apply() */ }
    fun getRefreshToken(): String? { return null } // Or actual implementation
    fun clearSession() { /* prefs.edit().clear().apply() */ }
    fun setLanguage(lang: String) { /* ... */ }
    fun setBiometricEnabled(enabled: Boolean) { /* ... */ }
    fun setLastSyncAt(time: String) { /* ... */ }
    val lastSyncFlow: Flow<String?> // You can return an empty flow for now
}