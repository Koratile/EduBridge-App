package intranet.newtonhouse.data.model

data class Attendance(
    val id: Int,
    val studentId: Int,
    val date: String,
    val status: AttendanceStatus,   // same package, no import needed
    val notes: String? = null
)