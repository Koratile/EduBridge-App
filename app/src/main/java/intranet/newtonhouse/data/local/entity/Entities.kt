package intranet.newtonhouse.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import intranet.newtonhouse.data.model.AttendanceStatus
import intranet.newtonhouse.data.model.NoticePriority
import intranet.newtonhouse.data.model.Role
import intranet.newtonhouse.data.model.SyncStatus
import java.time.Instant

@Entity(tableName = "attendance")
data class AttendanceEntity(
    @PrimaryKey val attendanceId: String,
    val studentId: String,
    val date: String,
    val status: AttendanceStatus,
    val notes: String?,
    val updatedAt: Instant
)

@Entity(tableName = "class_periods")
data class ClassPeriodEntity(
    @PrimaryKey val periodId: String,
    val timetableId: String,
    val subjectId: String,
    val subjectName: String,
    val teacherName: String,
    val location: String?,
    val dayOfWeek: Int,
    val startTime: String,
    val endTime: String
)

@Entity(tableName = "marks")
data class MarkEntity(
    @PrimaryKey val markId: String,
    val studentId: String,
    val subjectId: String,
    val subjectName: String,
    val assessmentName: String,
    val score: Double,
    val academicPeriod: String,
    val updatedAt: Instant
)

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val messageId: String,
    val senderId: String,
    val senderName: String,
    val recipientId: String,
    val subject: String,
    val body: String,
    val sentAt: Instant,
    val readAt: Instant?
)

@Entity(tableName = "notices")
data class NoticeEntity(
    @PrimaryKey val noticeId: String,
    val title: String,
    val body: String,
    val audienceRole: String?,
    val gradeId: String?,
    val priority: NoticePriority,
    val publishedAt: Instant,
    val expiresAt: Instant?,
    val isRead: Boolean
)

@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey val userId: String,
    val language: String,
    val notificationEnabled: Boolean,
    val biometricEnabled: Boolean,
    val darkModeEnabled: Boolean,
    val weatherCity: String,
    val updatedAt: Long
)

@Entity(tableName = "students")
data class StudentEntity(
    @PrimaryKey val studentId: String,
    val userId: String?,
    val schoolId: String,
    val gradeId: String,
    val firstName: String,
    val lastName: String,
    val studentNumber: String,
    val active: Boolean
)

@Entity(tableName = "timetables")
data class TimetableEntity(
    @PrimaryKey val timetableId: String,
    val studentId: String,
    val academicYear: Int,
    val term: Int
)

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val userId: String,
    val name: String,
    val email: String,
    val role: Role,
    val language: String,
    val createdAt: Instant,
    val updatedAt: Instant
)

@Entity(tableName = "sync_operations")
data class SyncOperationEntity(
    @PrimaryKey val operationId: String,
    val userId: String,
    val entityType: String,
    val entityId: String,
    val operationType: String,
    val payloadJson: String,
    val clientTimestamp: Instant,
    val syncStatus: SyncStatus
)