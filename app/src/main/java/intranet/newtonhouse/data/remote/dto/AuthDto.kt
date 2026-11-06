package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ApiResponse<T>(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String?,
    @SerializedName("data")    val data: T?,
    @SerializedName("errors")  val errors: List<String>? = null
)

data class LoginRequest(
    @SerializedName("email")    val email: String,
    @SerializedName("password") val password: String
)

// Matches C# AuthResultDto
data class LoginResponse(
    @SerializedName("userID")    val userID: Int,
    @SerializedName("username")  val username: String,
    @SerializedName("fullname")  val fullname: String,
    @SerializedName("email")     val email: String,
    @SerializedName("userRole")  val userRole: String,
    @SerializedName("token")     val token: String,
    @SerializedName("expiresAt") val expiresAt: String
)

// Matches C# AppUserDto
data class AppUserDto(
    @SerializedName("userID")      val userID: Int,
    @SerializedName("username")    val username: String,
    @SerializedName("firstname")   val firstname: String,
    @SerializedName("lastname")    val lastname: String,
    @SerializedName("fullName")    val fullName: String,
    @SerializedName("email")       val email: String,
    @SerializedName("userRole")    val userRole: String,
    @SerializedName("isActive")    val isActive: Boolean,
    @SerializedName("dateCreated") val dateCreated: String,
    @SerializedName("modifiedAt")  val modifiedAt: String? = null
)

data class RegisterParentRequest(
    @SerializedName("username")      val username: String,
    @SerializedName("password")      val password: String,
    @SerializedName("firstname")     val firstname: String,
    @SerializedName("lastname")      val lastname: String,
    @SerializedName("email")         val email: String,
    @SerializedName("relationship")  val relationship: String,
    @SerializedName("contactNumber") val contactNumber: String? = null,
    @SerializedName("idNumber")      val idNumber: String? = null,
    @SerializedName("gender")        val gender: String? = null
)