package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.ClassPeriodEntity
import intranet.newtonhouse.data.model.ClassPeriod
import intranet.newtonhouse.data.remote.dto.ClassPeriodDto
import java.time.LocalTime

fun ClassPeriodEntity.toClassPeriodDomain() = ClassPeriod(
    id = periodId,
    subjectName = subjectName,
    teacherName = teacherName,
    location = location,
    dayOfWeek = dayOfWeek,
    startTime = runCatching { LocalTime.parse(startTime) }.getOrDefault(LocalTime.MIN),
    endTime = runCatching { LocalTime.parse(endTime) }.getOrDefault(LocalTime.MAX)
)

fun ClassPeriodDto.toClassPeriodEntity() = ClassPeriodEntity(
    periodId = periodId,
    timetableId = timetableId,
    subjectId = subjectId,
    subjectName = subjectName,
    teacherName = teacherName,
    location = location,
    dayOfWeek = dayOfWeek,
    startTime = startTime,
    endTime = endTime
)

fun ClassPeriodDto.toClassPeriodDomain() = ClassPeriod(
    id = periodId,
    subjectName = subjectName,
    teacherName = teacherName,
    location = location,
    dayOfWeek = dayOfWeek,
    startTime = runCatching { LocalTime.parse(startTime) }.getOrDefault(LocalTime.MIN),
    endTime = runCatching { LocalTime.parse(endTime) }.getOrDefault(LocalTime.MAX)
)