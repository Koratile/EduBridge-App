package intranet.newtonhouse.data.model

import intranet.newtonhouse.data.*

data class Attendance(
    val id: Int,
    val studentId: String,
    val date: String,
    val status: AttendanceStatus,
    val notes: String? = null
)