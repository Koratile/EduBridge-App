package intranet.newtonhouse.network

import com.google.gson.annotations.SerializedName

// ── The wrapper your C# API uses for ALL responses ──
data class ApiResponse<T>(
    @SerializedName("data") val data: T? = null,
    @SerializedName("message") val message: String? = null,
    @SerializedName("success") val success: Boolean = false
)

// ── AUTH ──
data class LoginRequest(
    @SerializedName("username") val username: String,
    @SerializedName("password") val password: String
)

data class LoginResponseDto(
    @SerializedName("token") val token: String,
    @SerializedName("userId") val userId: Int,
    @SerializedName("userRole") val userRole: String,
    @SerializedName("fullName") val fullName: String,
    @SerializedName("linkedChildren") val linkedChildren: List<ChildDto>? = null
)

data class ChildDto(
    @SerializedName("studentId") val studentId: Int,
    @SerializedName("fullName") val fullName: String,
    @SerializedName("gradeName") val gradeName: String
)

// ── REQUEST WRAPPERS (Since you want POST) ──
data class StudentIdRequest(@SerializedName("studentId") val studentId: Int)
data class UserIdRequest(@SerializedName("userId") val userId: Int)
data class EmptyRequest(@SerializedName("dummy") val dummy: String = "")

// ── ACADEMIC ──
data class MarkRecordDto(
    @SerializedName("resultID") val resultID: Int,
    @SerializedName("subject") val subject: String,
    @SerializedName("assessmentName") val assessmentName: String,
    @SerializedName("assessmentType") val assessmentType: String,
    @SerializedName("markObtained") val markObtained: Double,
    @SerializedName("totalMarks") val totalMarks: Double,
    @SerializedName("dateRecorded") val dateRecorded: String
)

// ── NOTICES ──
data class NoticeDto(
    @SerializedName("noticeID") val noticeID: Int,
    @SerializedName("noticeName") val noticeName: String,
    @SerializedName("noticeType") val noticeType: String,
    @SerializedName("description") val description: String,
    @SerializedName("staffName") val staffName: String,
    @SerializedName("datePosted") val datePosted: String,
    @SerializedName("isPinned") val isPinned: Boolean
)

// ── PAYMENTS ──
data class InvoiceDto(
    @SerializedName("invoiceID") val invoiceID: Int,
    @SerializedName("invoiceNumber") val invoiceNumber: String,
    @SerializedName("feeTypeName") val feeTypeName: String,
    @SerializedName("amount") val amount: Double,
    @SerializedName("amountPaid") val amountPaid: Double,
    @SerializedName("balance") val balance: Double,
    @SerializedName("statusName") val statusName: String,
    @SerializedName("dueDate") val dueDate: String
)