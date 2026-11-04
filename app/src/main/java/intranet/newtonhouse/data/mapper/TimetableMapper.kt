package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.TimetableEntity
import intranet.newtonhouse.data.model.Timetable
import intranet.newtonhouse.data.remote.dto.TimetableDto

fun TimetableEntity.toDomain(periods: List<intranet.newtonhouse.data.model.ClassPeriod>) = Timetable(
    id = timetableId,
    studentId = studentId,
    academicYear = academicYear,
    term = term,
    periods = periods
)

fun TimetableDto.toEntity() = TimetableEntity(
    timetableId = timetableId,
    studentId = studentId,
    academicYear = academicYear,
    term = term
)

fun TimetableDto.toDomain(periods: List<intranet.newtonhouse.data.model.ClassPeriod>) = Timetable(
    id = timetableId,
    studentId = studentId,
    academicYear = academicYear,
    term = term,
    periods = periods
)