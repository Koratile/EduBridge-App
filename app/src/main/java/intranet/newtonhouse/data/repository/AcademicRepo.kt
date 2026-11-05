package intranet.newtonhouse.data.repository

import android.util.Log
import intranet.newtonhouse.data.*
import intranet.newtonhouse.data.model.*
import intranet.newtonhouse.data.local.dao.*
import intranet.newtonhouse.data.local.entity.*
import intranet.newtonhouse.data.remote.EduBridgeApi
import intranet.newtonhouse.data.remote.dto.StudentIdRequest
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

    fun observeMarks(studentId: String): Flow<List<Mark>> =
        markDao.observeByStudent(studentId).map { list -> list.map { it.toDomain() } }

    suspend fun refreshMarks(studentId: String): Resource<List<Mark>> {
        val token = prefs.getAccessToken() ?: return Resource.Error("Not logged in")
        return try {
            val response = api.getStudentMarks(token, StudentIdRequest(studentId.toIntOrNull() ?: 0))
            val body = response.body()
            if (!response.isSuccessful || body?.success != true) {
                return Resource.Error(body?.message ?: "Failed to fetch marks")
            }
            val dtos = body.data ?: emptyList()
            markDao.clearForStudent(studentId)
            markDao.upsertAll(dtos.map { it.toEntity(studentId) })
            Resource.Success(dtos.map { it.toDomain(studentId) })
        } catch (e: IOException) {
            Log.e(TAG, "Offline — using cache", e)
            Resource.Error("Offline — showing cached marks", e)
        }
    }

    fun observeAttendance(studentId: String): Flow<List<Attendance>> =
        attendanceDao.observeByStudent(studentId).map { list -> list.map { it.toDomain() } }

    suspend fun refreshAttendance(studentId: String): Resource<List<Attendance>> {
        return try {
            // Attendance endpoint not in C# yet — return cached
            Resource.Error("Attendance endpoint not implemented on server")
        } catch (e: Exception) {
            Resource.Error("Offline", e)
        }
    }

    private fun MarkEntity.toDomain() = Mark(
        id = markId.hashCode(),
        studentId = studentId,
        subject = subjectName,
        score = score.toInt(),
        term = academicPeriod
    )

    private fun intranet.newtonhouse.data.remote.dto.MarkRecordDto.toEntity(studentId: String) = MarkEntity(
        markId = resultID.toString(),
        studentId = studentId,
        subjectId = "subj-${subject.lowercase().replace(" ", "-")}",
        subjectName = subject,
        assessmentName = assessmentName,
        score = markObtained,
        academicPeriod = assessmentType,
        updatedAt = Instant.now()
    )

    private fun intranet.newtonhouse.data.remote.dto.MarkRecordDto.toDomain(studentId: String) = Mark(
        id = resultID,
        studentId = studentId,
        subject = subject,
        score = markObtained.toInt(),
        term = assessmentName
    )

    private fun AttendanceEntity.toDomain() = Attendance(
        id = attendanceId.hashCode(),
        studentId = studentId,
        date = date,
        status = AttendanceStatus.fromString(status.name),
        notes = notes
    )
}