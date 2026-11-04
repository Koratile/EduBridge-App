package intranet.newtownhouse.data.model

import intranet.newtownhouse.data.*

data class Attendance(
    val id: Int,
    val studentId: String,
    val date: String,
    val status: AttendanceStatus,
    val notes: String? = null
)