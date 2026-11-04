package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.SettingsEntity
import intranet.newtonhouse.data.model.Settings
import intranet.newtonhouse.data.remote.dto.SettingsDto

fun SettingsEntity.toDomain() = Settings(
    userId = userId,
    language = language,
    notificationEnabled = notificationEnabled,
    biometricEnabled = biometricEnabled,
    darkModeEnabled = darkModeEnabled,
    weatherCity = weatherCity,
    updatedAt = updatedAt
)

fun Settings.toEntity() = SettingsEntity(
    userId = userId,
    language = language,
    notificationEnabled = notificationEnabled,
    biometricEnabled = biometricEnabled,
    darkModeEnabled = darkModeEnabled,
    weatherCity = weatherCity,
    updatedAt = updatedAt
)

fun SettingsDto.toEntity(userId: String) = SettingsEntity(
    userId = userId,
    language = language,
    notificationEnabled = notificationEnabled,
    biometricEnabled = biometricEnabled,
    darkModeEnabled = darkModeEnabled,
    weatherCity = weatherCity,
    updatedAt = System.currentTimeMillis()
)

fun Settings.toDto() = SettingsDto(
    language = language,
    notificationEnabled = notificationEnabled,
    biometricEnabled = biometricEnabled,
    darkModeEnabled = darkModeEnabled,
    weatherCity = weatherCity
)