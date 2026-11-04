package intranet.newtownhouse.data.mapper

import intranet.newtownhouse.data.local.entity.TimetableEntity
import intranet.newtownhouse.data.model.Timetable
import intranet.newtownhouse.data.remote.dto.TimetableDto

fun TimetableEntity.toDomain(periods: List<intranet.newtownhouse.data.model.ClassPeriod>) = Timetable(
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

fun TimetableDto.toDomain(periods: List<intranet.newtownhouse.data.model.ClassPeriod>) = Timetable(
    id = timetableId,
    studentId = studentId,
    academicYear = academicYear,
    term = term,
    periods = periods
)