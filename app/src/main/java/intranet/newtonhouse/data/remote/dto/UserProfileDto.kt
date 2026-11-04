package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

// From the login response or GET /api/People/staff/by-user
data class UserProfileDto(
    @SerializedName("userID")   val userID: Int,
    @SerializedName("username") val username: String,
    @SerializedName("fullName") val fullName: String,
    @SerializedName("email")    val email: String?,
    @SerializedName("userRole") val userRole: String
)