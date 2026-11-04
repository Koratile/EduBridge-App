package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.AttendanceEntity
import intranet.newtonhouse.data.model.Attendance
import intranet.newtonhouse.data.model.AttendanceStatus
import intranet.newtonhouse.data.remote.dto.AttendanceDto
import java.time.Instant

fun AttendanceEntity.toDomain() = Attendance(
    id = attendanceId.hashCode(),
    studentId = studentId,
    date = date,
    status = status,
    notes = notes
)

fun Attendance.toEntity() = AttendanceEntity(
    attendanceId = id.toString(),
    studentId = studentId,
    date = date,
    status = status,
    notes = notes,
    updatedAt = Instant.now()
)

fun AttendanceDto.toDomain() = Attendance(
    id = attendanceId.hashCode(),
    studentId = studentId,
    date = date,
    status = AttendanceStatus.fromString(status),
    notes = notes
)

fun AttendanceDto.toEntity() = AttendanceEntity(
    attendanceId = attendanceId,
    studentId = studentId,
    date = date,
    status = AttendanceStatus.fromString(status),
    notes = notes,
    updatedAt = runCatching { Instant.parse(updatedAt) }.getOrDefault(Instant.now())
)