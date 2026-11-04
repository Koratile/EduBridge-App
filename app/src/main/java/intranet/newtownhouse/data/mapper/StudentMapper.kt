package intranet.newtownhouse.data.mapper

import intranet.newtownhouse.data.local.entity.StudentEntity
import intranet.newtownhouse.data.model.Student
import intranet.newtownhouse.data.remote.dto.StudentDto

fun StudentEntity.toDomain() = Student(
    id = studentId,
    name = "$firstName $lastName".trim(),
    grade = gradeId,
    school = schoolId
)

fun Student.toEntity() = StudentEntity(
    studentId = id,
    userId = null,
    schoolId = school,
    gradeId = grade,
    firstName = name.substringBefore(" ", name),
    lastName = name.substringAfter(" ", ""),
    studentNumber = "",
    active = true
)

fun StudentDto.toDomain() = Student(
    id = studentId,
    name = "$firstName $lastName".trim(),
    grade = gradeName ?: gradeId,
    school = schoolName ?: schoolId
)
fun StudentDto.toEntity() = StudentEntity(
    studentId = studentId,
    userId = userId,
    schoolId = schoolId,
    gradeId = gradeId,
    firstName = firstName,
    lastName = lastName,
    studentNumber = studentNumber,
    active = active
)