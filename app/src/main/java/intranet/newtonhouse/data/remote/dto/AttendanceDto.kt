package intranet.newtonhouse.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AttendanceDto(
    @SerializedName("attendanceId") val attendanceId: String,
    @SerializedName("studentId")    val studentId: String,
    @SerializedName("date")         val date: String,
    @SerializedName("status")       val status: String,           // "PRESENT" | "ABSENT" | "LATE"
    @SerializedName("notes")        val notes: String? = null,
    @SerializedName("updatedAt")    val updatedAt: String
)