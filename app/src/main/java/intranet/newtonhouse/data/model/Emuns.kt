package intranet.newtonhouse.data.model

// Fixes the "Unresolved reference 'AttendanceStatus'" in Attendance.kt
enum class AttendanceStatus {
    PRESENT,
    ABSENT,
    LATE,
    EXCUSED
}

// Fixes the "Unresolved reference 'Role'" in User.kt
enum class Role {
    PARENT,
    STUDENT,
    TEACHER,
    ADMIN,
    UNKNOWN
}