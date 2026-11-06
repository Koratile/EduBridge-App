package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.UserEntity
import intranet.newtonhouse.data.remote.dto.AppUserDto
import intranet.newtonhouse.data.remote.model.Role
import intranet.newtonhouse.data.remote.model.User
import java.time.Instant

fun UserEntity.toDomain() = User(
    id       = userId,
    name     = name,
    username = email.substringBefore("@"),
    email    = email,
    role     = role,
    language = language
)

fun User.toEntity(createdAt: Instant = Instant.now()) = UserEntity(
    userId    = id,
    name      = name,
    username = username,
    email     = email,
    role      = role,
    language  = language,
    createdAt = createdAt,
    updatedAt = Instant.now()
)

fun AppUserDto.toDomain() = User(
    id       = userID,
    name     = fullName ?: "",
    username = username                              // ← real field, not derived!
        ?: email?.substringBefore("@")
        ?: "user",
    email    = email ?: "",
    role     = Role.fromString(userRole),            // ← userRole, not role
    language = "en"                                   // ← no language field on DTO
)

fun AppUserDto.toEntity() = UserEntity(
    userId    = userID,                              // ← userID, not userId
    name      = fullName ?: "",
    username  = username ?: "",// ← fullName, not name
    email     = email ?: "",
    role      = Role.fromString(userRole),           // ← userRole, not role
    language  = "en",                                // ← default
    createdAt = Instant.now(),
    updatedAt = Instant.now()
)