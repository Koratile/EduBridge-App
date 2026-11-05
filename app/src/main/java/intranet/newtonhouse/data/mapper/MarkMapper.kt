package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.MarkEntity
import intranet.newtonhouse.data.model.Mark
import intranet.newtonhouse.data.remote.dto.ResultDto
import java.time.Instant

fun MarkEntity.toMarkDomain() = Mark(
    id = markId.hashCode(),
    studentId = studentId,
    subject = subjectName,
    score = score.toInt(),
    term = academicPeriod
)

fun Mark.toMarkEntity(subjectId: String) = MarkEntity(
    markId = id.toString(),
    studentId = studentId,
    subjectId = subjectId,
    subjectName = subject,
    assessmentName = term,
    score = score.toDouble(),
    academicPeriod = term,
    updatedAt = Instant.now()
)

fun ResultDto.toMarkDomain(studentId: String = "") = Mark(
    id = resultID,
    studentId = studentId,
    subject = subject,
    score = markObtained.toInt(),
    term = assessmentName
)

fun ResultDto.toMarkEntity(studentId: String = "") = MarkEntity(
    markId = resultID,
    studentId = studentId,
    subjectId = subjectId,
    subjectName = subject,
    assessmentName = assessmentName,
    score = markObtained,
    academicPeriod = assessmentType,
    updatedAt = runCatching { Instant.parse(dateRecorded) }.getOrDefault(Instant.now())
)
