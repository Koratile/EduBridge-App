package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

// ============================================================
// GENERIC RESPONSE WRAPPER
// Every C# controller returns ApiResponse<T>
// ============================================================
data class ApiResponse<T>(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String?,
    @SerializedName("data")    val data: T?,
    @SerializedName("errors")  val errors: List<String>? = null
)

// ============================================================
// AUTH — C# AuthController.cs
// POST /api/Auth/login
// POST /api/Auth/register/parent
// ============================================================

data class LoginRequest(
    @SerializedName("username") val username: String,
    @SerializedName("password") val password: String
)

data class LoginResponse(
    @SerializedName("token")          val token: String,
    @SerializedName("userId")         val userId: Int,
    @SerializedName("userRole")       val userRole: String,
    @SerializedName("fullName")       val fullName: String,
    @SerializedName("linkedChildren") val linkedChildren: List<LinkedChildDto>? = null
)

data class LinkedChildDto(
    @SerializedName("studentId") val studentId: Int,
    @SerializedName("fullName")  val fullName: String,
    @SerializedName("gradeName") val gradeName: String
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