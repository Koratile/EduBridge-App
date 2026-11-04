package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

// POST /api/Auth/login
data class LoginRequest(
    @SerializedName("username") val username: String,
    @SerializedName("password") val password: String
)

// Response wrapper — everything in C# is wrapped in ApiResponse<T>
data class ApiResponse<T>(
    @SerializedName("data")    val data: T?,
    @SerializedName("message") val message: String?,
    @SerializedName("success") val success: Boolean
)

// Nested inside ApiResponse<LoginResponse>
data class LoginResponse(
    @SerializedName("token")          val token: String,
    @SerializedName("userId")         val userId: Int,
    @SerializedName("userRole")       val userRole: String,     // "Admin" | "Teacher" | "Parent" | "Student"
    @SerializedName("fullName")       val fullName: String,
    @SerializedName("linkedChildren") val linkedChildren: List<ChildDto>? = null
)

data class ChildDto(
    @SerializedName("studentId") val studentId: Int,
    @SerializedName("fullName")  val fullName: String,
    @SerializedName("gradeName") val gradeName: String
)