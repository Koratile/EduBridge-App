package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.StudentEntity
import intranet.newtonhouse.data.model.Student
import intranet.newtonhouse.data.remote.dto.StudentDto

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

fun StudentEntity.toDomain() = Student(
    id = studentId,
    name = "$firstName $lastName".trim(),
    grade = gradeId ?: "",
    school = schoolId ?: ""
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
)// StudentMapper.kt — verify this is what you have


fun StudentDto.toDomain() = Student(
    id = studentID,                       // ← Int (matches C# StudentID)
    name = fullname ?: "${firstname ?: ""} ${lastname ?: ""}".trim(),
    grade = gradeLevel ?: "",
    school = ""   // C# StudentDto doesn't have school; use classSymbol or leave blank
)