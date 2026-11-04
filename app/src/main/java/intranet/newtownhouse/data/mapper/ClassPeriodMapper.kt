package intranet.newtownhouse.data.mapper

import intranet.newtownhouse.data.local.entity.ClassPeriodEntity
import intranet.newtownhouse.data.model.ClassPeriod
import intranet.newtownhouse.data.remote.dto.ClassPeriodDto
import java.time.LocalTime

fun ClassPeriodEntity.toDomain() = ClassPeriod(
    id = periodId,
    subjectName = subjectName,
    teacherName = teacherName,
    location = location,
    dayOfWeek = dayOfWeek,
    startTime = runCatching { LocalTime.parse(startTime) }.getOrDefault(LocalTime.MIN),
    endTime = runCatching { LocalTime.parse(endTime) }.getOrDefault(LocalTime.MAX)
)

fun ClassPeriodDto.toEntity() = ClassPeriodEntity(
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

fun ClassPeriodDto.toDomain() = ClassPeriod(
    id = periodId,
    subjectName = subjectName,
    teacherName = teacherName,
    location = location,
    dayOfWeek = dayOfWeek,
    startTime = runCatching { LocalTime.parse(startTime) }.getOrDefault(LocalTime.MIN),
    endTime = runCatching { LocalTime.parse(endTime) }.getOrDefault(LocalTime.MAX)
)