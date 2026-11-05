package intranet.newtonhouse.data.repository

import android.util.Log
import intranet.newtonhouse.data.local.dao.AttendanceDao
import intranet.newtonhouse.data.local.dao.MarkDao
import intranet.newtonhouse.data.local.entity.AttendanceEntity
import intranet.newtonhouse.data.local.entity.MarkEntity
import intranet.newtonhouse.data.model.Attendance
import intranet.newtonhouse.data.model.AttendanceStatus
import intranet.newtonhouse.data.model.Mark
import intranet.newtonhouse.data.remote.EduBridgeApi
import intranet.newtonhouse.data.remote.dto.MarkRecordDto
import intranet.newtonhouse.data.remote.dto.StudentIdRequest
import intranet.newtonhouse.data.UserPreferences
import intranet.newtonhouse.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AcademicRepo @Inject constructor(
    private val api: EduBridgeApi,
    private val markDao: MarkDao,
    private val attendanceDao: AttendanceDao,
    private val prefs: UserPreferences
) {
    private companion object { const val TAG = "AcademicRepo" }

    // ── MARKS ────────────────────────────────────────────

    fun observeMarks(studentId: Int): Flow<List<Mark>> =
        markDao.observeByStudent(studentId).map { list -> list.map { it.toDomain() } }

    suspend fun refreshMarks(studentId: Int): Resource<List<Mark>> {
        val token = prefs.getAccessToken() ?: return Resource.Error("Not logged in")
        return try {
            val response = api.getStudentMarks("Bearer $token", StudentIdRequest(studentId))
            val body = response.body()

            if (!response.isSuccessful || body?.success != true) {
                return Resource.Error(body?.message ?: "Failed to fetch marks (HTTP ${response.code()})")
            }

            val dtos = body.data ?: emptyList()
            markDao.clearForStudent(studentId)
            markDao.upsertAll(dtos.map { it.toEntity(studentId) })
            Resource.Success(dtos.map { it.toDomain() })
        } catch (e: IOException) {
            Log.e(TAG, "Network failure fetching marks", e)
            Resource.Error("Offline — showing cached marks", e)
        } catch (e: Exception) {
            Log.e(TAG, "Unexpected error fetching marks", e)
            Resource.Error("Failed to load marks: ${e.message}", e)
        }
    }

    // ── ATTENDANCE ───────────────────────────────────────

    fun observeAttendance(studentId: Int): Flow<List<Attendance>> =
        attendanceDao.observeByStudent(studentId).map { list -> list.map { it.toDomain() } }

    fun observeAttendanceRange(
        studentId: Int,
        from: String,
        to: String
    ): Flow<List<Attendance>> =
        attendanceDao.observeByRange(studentId, from, to)
            .map { list -> list.map { it.toDomain() } }

    suspend fun refreshAttendance(studentId: Int): Resource<List<Attendance>> {
        val token = prefs.getAccessToken() ?: return Resource.Error("Not logged in")
        return try {
            // Attendance endpoint not yet converted to POST in C# — return cached only
            Resource.Empty("Attendance sync not yet implemented on server")
        } catch (e: Exception) {
            Resource.Error("Offline", e)
        }
    }

    // ── MAPPERS ──────────────────────────────────────────

    private fun MarkEntity.toDomain() = Mark(
        id = markId.hashCode(),
        studentId = studentId,
        subject = subjectName,
        score = score.toInt(),
        term = academicPeriod
    )

    private fun MarkRecordDto.toEntity(studentId: Int) = MarkEntity(
        markId = resultID.toString(),
        studentId = studentId,
        subjectId = "subj-${subject.lowercase().replace(" ", "-")}",
        subjectName = subject,
        assessmentName = assessmentName,
        score = markObtained,
        academicPeriod = assessmentType,
        updatedAt = Instant.now()
    )

    private fun MarkRecordDto.toDomain() = Mark(
        id = resultID,
        studentId = 0,
        subject = subject,
        score = markObtained.toInt(),
        term = assessmentName
    )

    private fun AttendanceEntity.toDomain() = Attendance(
        id = attendanceId,
        studentId = studentId,
        date = date,
        status = AttendanceStatus.fromString(status.name),
        notes = notes
    )
}