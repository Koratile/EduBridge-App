package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.TimetableEntity
import intranet.newtonhouse.data.model.Timetable
<<<<<<< Updated upstream
=======
import intranet.newtonhouse.data.remote.dto.TimetableDto
import intranet.newtonhouse.data.model.ClassPeriod
>>>>>>> Stashed changes

fun TimetableEntity.toTimetableDomain(periods: List<ClassPeriod>) = Timetable(
    id = timetableId,
    studentId = studentId,
    academicYear = academicYear,
    term = term,
    periods = periods
)

fun TimetableDto.toTimetableEntity() = TimetableEntity(
    timetableId = timetableId,
    studentId = studentId,
    academicYear = academicYear,
    term = term
)

fun TimetableDto.toTimetableDomain(periods: List<ClassPeriod>) = Timetable(
    id = timetableId,
    studentId = studentId,
    academicYear = academicYear,
    term = term,
    periods = periods
)