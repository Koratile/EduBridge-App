package intranet.newtonhouse.data.model

// ============================================================
// ROLE
// Matches C# UserRoles: "Admin" | "Teacher" | "HeadOfDepartment"
//                       | "Parent" | "Student"
// ============================================================
enum class Role { ADMIN, TEACHER, HEAD_OF_DEPARTMENT, PARENT, STUDENT, UNKNOWN;

    companion object {
        fun fromString(value: String?): Role = when (value?.trim()?.replace(" ", "")) {
            "Admin"            -> ADMIN
            "Teacher"          -> TEACHER
            "HeadOfDepartment" -> HEAD_OF_DEPARTMENT
            "Parent"           -> PARENT
            "Student"          -> STUDENT
            else               -> UNKNOWN
        }
    }
}

// ============================================================
// ATTENDANCE STATUS
// Matches C# AttendanceStatusCodes / "Present" | "Absent" |
//                        "Late" | "Excused"
// ============================================================
enum class AttendanceStatus { PRESENT, ABSENT, LATE, EXCUSED;

    companion object {
        fun fromString(value: String?): AttendanceStatus =
            entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: ABSENT
    }
}

// ============================================================
// NOTICE PRIORITY
// Used by NoticeEntity + NoticeMapper. Not stored in C# SQL
// (C# uses NoticeType instead) — this is a client-side hint
// mapped from NoticeType if you want.
// ============================================================
enum class NoticePriority { HIGH, MEDIUM, LOW;

    companion object {
        fun fromString(value: String?): NoticePriority =
            entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: MEDIUM
    }
}

// ============================================================
// SYNC STATUS
// Used by SyncOperationEntity + SyncOperationDao.
// ============================================================
enum class SyncStatus { PENDING, SUCCESS, FAILED;

    companion object {
        fun fromString(value: String?): SyncStatus =
            entries.firstOrNull { it.name.equals(value, ignoreCase = true) } ?: PENDING
    }
}
data class IncidentItem(
    val id: String,
    val studentName: String,
    val severity: String,
    val description: String,
    val category: String,
    val occurredAt: String
)