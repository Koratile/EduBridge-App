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
    attendanceId = id,
    studentId = studentId,
    date = date,
    status = status,
    notes = notes,
    updatedAt = Instant.now()
)

fun AttendanceDto.toAttendanceDomain() = Attendance(
    id = attendanceID,
    studentId = studentID.toString(),
    date = date,
    status = AttendanceStatus.fromString(status),
    notes = comment ?: ""
)

fun AttendanceDto.toAttendanceEntity() = AttendanceEntity(
    attendanceId = attendanceID,
    studentId = studentID,
    date = date,
    status = AttendanceStatus.fromString(status),
    notes = comment ?: "",
    updatedAt = Instant.now()
)
