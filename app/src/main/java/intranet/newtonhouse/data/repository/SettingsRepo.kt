package intranet.newtonhouse.data.repository

import android.util.Log
import intranet.newtonhouse.data.mapper.toDomain
import intranet.newtonhouse.data.mapper.toDto
import intranet.newtonhouse.data.mapper.toEntity
import intranet.newtonhouse.data.local.dao.*
import intranet.newtonhouse.data.mapper.*
import intranet.newtonhouse.data.*
import intranet.newtonhouse.data.remote.*
import intranet.newtonhouse.data.model.*
import intranet.newtonhouse.util.*
import kotlinx.coroutines.flow.*
import intranet.newtonhouse.data.UserPreferences
import java.io.IOException

class SettingsRepo (
    private val api: EduBridgeApi,
    private val dao: SettingsDao,
    private val prefs: UserPreferences
) {
    private companion object { const val TAG = "EduBridge-Repo-Settings" }

    fun observe(userId: Int): Flow<intranet.newtonhouse.data.remote.model.Message.Settings> =
        dao.observe(userId).map { it?.toDomain() ?: _root_ide_package_.intranet.newtonhouse.data.remote.model.Message.Settings.default(userId) }

    suspend fun get(userId: Int): intranet.newtonhouse.data.remote.model.Message.Settings =
        dao.get(userId)?.toDomain() ?: _root_ide_package_.intranet.newtonhouse.data.remote.model.Message.Settings.default(userId)

    suspend fun update(settings: intranet.newtonhouse.data.remote.model.Message.Settings) {
        dao.upsert(settings.toEntity())
        prefs.setLanguage(settings.language)
        prefs.setBiometricEnabled(settings.biometricEnabled)
    }
}