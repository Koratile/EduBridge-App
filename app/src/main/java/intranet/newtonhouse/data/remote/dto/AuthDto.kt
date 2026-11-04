package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AuthRequest(
    @SerializedName("provider") val provider: String,
    @SerializedName("identityToken") val identityToken: String,
    @SerializedName("deviceId") val deviceId: String
)

data class AuthResponse(
    @SerializedName("accessToken") val accessToken: String,
    @SerializedName("refreshToken") val refreshToken: String?,
    @SerializedName("expiresIn") val expiresIn: Int,
    @SerializedName("user") val user: UserProfileDto
)

data class RefreshRequest(
    @SerializedName("refreshToken") val refreshToken: String
)