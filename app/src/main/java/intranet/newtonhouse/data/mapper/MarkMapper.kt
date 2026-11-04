package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.MarkEntity
import intranet.newtonhouse.data.model.Mark
import intranet.newtonhouse.data.remote.dto.MarkRecordDto
import java.time.Instant

fun MarkEntity.toDomain() = Mark(
    id = markId.hashCode(),
    studentId = studentId,
    subject = subjectName,
    score = score.toInt(),
    term = academicPeriod
)

fun Mark.toEntity(subjectId: String) = MarkEntity(
    markId = id.toString(),
    studentId = studentId,
    subjectId = subjectId,
    subjectName = subject,
    assessmentName = term,
    score = score.toDouble(),
    academicPeriod = term,
    updatedAt = Instant.now()
)

fun MarkRecordDto.toDomain() = Mark(
    id = resultId.hashCode(),
    studentId = studentId,
    subject = subjectName,
    score = score.toInt(),
    term = academicPeriod
)

fun MarkRecordDto.toEntity() = MarkEntity(
    markId = resultId,
    studentId = studentId,
    subjectId = subjectId,
    subjectName = subjectName,
    assessmentName = assessmentName,
    score = score,
    academicPeriod = academicPeriod,
    updatedAt = runCatching { Instant.parse(updatedAt) }.getOrDefault(Instant.now())
)