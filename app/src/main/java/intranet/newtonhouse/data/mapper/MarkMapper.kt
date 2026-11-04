package intranet.newtonhouse.data.mapper

import intranet.newtonhouse.data.local.entity.MarkEntity
import intranet.newtonhouse.data.model.Mark
<<<<<<< Updated upstream
=======
import intranet.newtonhouse.data.remote.dto.ResultDto
>>>>>>> Stashed changes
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

fun ResultDto.toMarkDomain() = Mark(
    id = resultId.hashCode(),
    studentId = studentId,
    subject = subjectName,
    score = score.toInt(),
    term = academicPeriod
)

fun ResultDto.toMarkEntity() = MarkEntity(
    markId = resultId,
    studentId = studentId,
    subjectId = subjectId,
    subjectName = subjectName,
    assessmentName = assessmentName,
    score = score,
    academicPeriod = academicPeriod,
    updatedAt = runCatching { Instant.parse(updatedAt) }.getOrDefault(Instant.now())
)