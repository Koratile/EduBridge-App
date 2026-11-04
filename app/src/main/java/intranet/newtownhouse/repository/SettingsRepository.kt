package intranet.newtownhouse.data.repository

import android.util.Log
import intranet.newtownhouse.data.mapper.toDomain
import intranet.newtownhouse.data.mapper.toDto
import intranet.newtownhouse.data.mapper.toEntity
import intranet.newtownhouse.data.local.dao.*
import intranet.newtownhouse.data.mapper.*
import intranet.newtownhouse.data.*
import intranet.newtownhouse.data.remote.*
import intranet.newtownhouse.data.model.*
import intranet.newtownhouse.util.*
import kotlinx.coroutines.flow.*
import intranet.newtownhouse.data.UserPreferences
import java.io.IOException
import javax.inject.*

@Singleton
class SettingsRepository @Inject constructor(
    private val api: EduBridgeApi,
    private val dao: SettingsDao,
    private val prefs: UserPreferences
) {
    private companion object { const val TAG = "EduBridge-Repo-Settings" }

    fun observe(userId: String): Flow<Settings> =
        dao.observe(userId).map { it?.toDomain() ?: Settings.default(userId) }

    suspend fun get(userId: String): Settings =
        dao.get(userId)?.toDomain() ?: Settings.default(userId)

    suspend fun update(settings: Settings): Resource<Settings> = try {
        Log.d(TAG, "Updating settings for userId=${settings.userId}")
        val dto = api.updateSettings(settings.toDto())
        val entity = dto.toEntity(settings.userId)
        dao.upsert(entity)
        prefs.setLanguage(settings.language)
        prefs.setBiometricEnabled(settings.biometricEnabled)
        Log.d(TAG, "Settings updated")
        Resource.Success(entity.toDomain())
    } catch (e: IOException) {
        Log.e(TAG, "Network failure updating settings", e)
        Resource.Error("Could not save — check connection", e)
    } catch (e: Exception) {
        Log.e(TAG, "Unexpected error updating settings", e)
        Resource.Error("Failed to save settings", e)
    }
}