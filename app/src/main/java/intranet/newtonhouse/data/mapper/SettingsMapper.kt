  package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.SettingsEntity
import intranet.newtonhouse.data.model.Message
import intranet.newtonhouse.data.remote.dto.SettingsDto

fun SettingsEntity.toDomain() = Message.Settings(
    userId = userId,
    language = language,
    notificationEnabled = notificationEnabled,
    biometricEnabled = biometricEnabled,
    darkModeEnabled = darkModeEnabled,
    weatherCity = weatherCity,
    updatedAt = updatedAt
)

fun Message.Settings.toEntity() = SettingsEntity(
    userId = userId,
    language = language,
    notificationEnabled = notificationEnabled,
    biometricEnabled = biometricEnabled,
    darkModeEnabled = darkModeEnabled,
    weatherCity = weatherCity,
    updatedAt = updatedAt
)

fun SettingsDto.toEntity(userId: Int) = SettingsEntity(
    userId = userId,
    language = language,
    notificationEnabled = notificationEnabled,
    biometricEnabled = biometricEnabled,
    darkModeEnabled = darkModeEnabled,
    weatherCity = weatherCity,
    updatedAt = System.currentTimeMillis()
)

fun Message.Settings.toDto() = SettingsDto(
    language = language,
    notificationEnabled = notificationEnabled,
    biometricEnabled = biometricEnabled,
    darkModeEnabled = darkModeEnabled,
    weatherCity = weatherCity
)