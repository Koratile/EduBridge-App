package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

// GET /api/Academic/student/{studentId}/attendance (or similar)
data class AttendanceDto(
    @SerializedName("attendanceID") val attendanceID: Int,
    @SerializedName("studentID")    val studentID: Int,
    @SerializedName("date")         val date: String,         // "2026-09-15"
    @SerializedName("status")       val status: String,       // "Present" | "Absent" | "Late" | "Excused"
    @SerializedName("comment")      val comment: String? = null
)