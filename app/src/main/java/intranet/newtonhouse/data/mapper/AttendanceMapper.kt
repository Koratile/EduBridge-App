package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.AttendanceEntity
import intranet.newtonhouse.data.model.Attendance
import intranet.newtonhouse.data.model.AttendanceStatus
import intranet.newtonhouse.data.remote.dto.AttendanceDto
import java.time.Instant

fun AttendanceEntity.toAttendanceDomain() = Attendance(
    id = attendanceId.hashCode(),
    studentId = studentId,
    date = date,
    status = status,
    notes = notes
)

fun Attendance.toAttendanceEntity() = AttendanceEntity(
    attendanceId = id.toString(),
    studentId = studentId,
    date = date,
    status = status,
    notes = notes,
    updatedAt = Instant.now()
)

fun AttendanceDto.toAttendanceDomain() = Attendance(
    id = attendanceId.hashCode(),
    studentId = studentId,
    date = date,
    status = AttendanceStatus.fromString(status),
    notes = notes
)

fun AttendanceDto.toAttendanceEntity() = AttendanceEntity(
    attendanceId = attendanceId,
    studentId = studentId,
    date = date,
    status = AttendanceStatus.fromString(status),
    notes = notes,
    updatedAt = runCatching { Instant.parse(updatedAt) }.getOrDefault(Instant.now())
)