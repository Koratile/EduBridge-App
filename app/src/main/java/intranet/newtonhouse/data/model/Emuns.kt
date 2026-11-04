package intranet.newtonhouse.data.model

// Fixes the "Unresolved reference 'AttendanceStatus'" in Attendance.kt
enum class AttendanceStatus {
    PRESENT,
    ABSENT,
    LATE,
    EXCUSED;

    companion object {
        fun fromString(value: String?): AttendanceStatus {
            return try {
                valueOf(value?.uppercase() ?: "PRESENT")
            } catch (e: Exception) {
                PRESENT
            }
        }
    }
}

// Fixes the "Unresolved reference 'Role'" in User.kt
enum class Role {
    PARENT,
    STUDENT,
    TEACHER,
    ADMIN,
    UNKNOWN;

    companion object {
        fun fromString(value: String?): Role {
            return try {
                valueOf(value?.uppercase() ?: "UNKNOWN")
            } catch (e: Exception) {
                UNKNOWN
            }
        }
    }
}

enum class NoticePriority {
    LOW, MEDIUM, HIGH;

    companion object {
        fun fromString(value: String?): NoticePriority {
            return try {
                valueOf(value?.uppercase() ?: "MEDIUM")
            } catch (e: Exception) {
                MEDIUM
            }
        }
    }
}