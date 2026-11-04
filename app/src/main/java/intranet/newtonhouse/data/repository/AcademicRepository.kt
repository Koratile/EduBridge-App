package intranet.newtonhouse.data.repository

import android.util.Log
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import intranet.newtonhouse.data.local.dao.AttendanceDao
import intranet.newtonhouse.data.local.dao.MarkDao
import intranet.newtonhouse.data.local.dao.TimetableDao
import intranet.newtonhouse.data.mapper.*
import intranet.newtonhouse.data.model.Attendance
import intranet.newtonhouse.data.model.ClassPeriod
import intranet.newtonhouse.data.model.Mark
import intranet.newtonhouse.data.model.Timetable
import intranet.newtonhouse.data.remote.EduBridgeApi
import intranet.newtonhouse.util.Resource
import java.io.IOException

class AcademicRepository(
    private val api: EduBridgeApi,
    private val markDao: MarkDao,
    private val attendanceDao: AttendanceDao,
    private val timetableDao: TimetableDao
) {
    private companion object { const val TAG = "EduBridge-Repo-Academic" }

    // ── Marks ────────────────────────────────────────────
    fun observeMarks(studentId: String): Flow<List<Mark>> =
        markDao.observeByStudent(studentId).map { list -> list.map { it.toMarkDomain() } }

    suspend fun refreshMarks(studentId: String): Resource<List<Mark>> = try {
        Log.d(TAG, "Fetching marks for student=$studentId")
        val dtos = api.getResults(studentId)
        markDao.clearForStudent(studentId)
        markDao.upsertAll(dtos.map { it.toMarkEntity() })
        Log.d(TAG, "Cached ${dtos.size} marks")
        Resource.Success(dtos.map { it.toMarkDomain() })
    } catch (e: IOException) {
        Log.e(TAG, "Network failure fetching marks", e)
        Resource.Error("Offline — showing cached marks", e) as Resource<List<Mark>>
    }

    // ── Attendance ───────────────────────────────────────
    fun observeAttendance(studentId: String): Flow<List<Attendance>> =
        attendanceDao.observeByStudent(studentId).map { list -> list.map { it.toAttendanceDomain() } }

    fun observeAttendanceRange(studentId: String, from: String, to: String): Flow<List<Attendance>> =
        attendanceDao.observeByRange(studentId, from, to).map { list -> list.map { it.toAttendanceDomain() } }

    suspend fun refreshAttendance(studentId: String): Resource<List<Attendance>> = try {
        Log.d(TAG, "Fetching attendance for student=$studentId")
        val dtos = api.getAttendance(studentId)
        attendanceDao.clearForStudent(studentId)
        attendanceDao.upsertAll(dtos.map { it.toAttendanceEntity() })
        Log.d(TAG, "Cached ${dtos.size} attendance records")
        Resource.Success(dtos.map { it.toAttendanceDomain() })
    } catch (e: IOException) {
        Log.e(TAG, "Network failure fetching attendance", e)
        Resource.Error("Offline — showing cached attendance", e) as Resource<List<Attendance>>
    }

    // ── Timetable ────────────────────────────────────────
    fun observeTimetable(studentId: String): Flow<Timetable?> =
        timetableDao.observeTimetable(studentId).map { entity ->
            entity?.let {
                val periods = timetableDao.observePeriods(it.timetableId).first()
                    .map { p -> p.toClassPeriodDomain() }
                it.toTimetableDomain(periods)
            }
        }

    fun observePeriods(timetableId: String): Flow<List<ClassPeriod>> =
        timetableDao.observePeriods(timetableId).map { list -> list.map { it.toClassPeriodDomain() } }

    suspend fun refreshTimetable(studentId: String): Resource<Timetable> = try {
        Log.d(TAG, "Fetching timetable for student=$studentId")
        val dto = api.getTimetable(studentId)

        val periodDtos = dto.periods
        val periods = periodDtos.map { it.toClassPeriodDomain() }
        val timetable = dto.toTimetableDomain(periods)

        timetableDao.replaceTimetable(
            timetable = dto.toTimetableEntity(),
            periods = periodDtos.map { it.toClassPeriodEntity() }
        )
        Log.d(TAG, "Cached timetable with ${periods.size} periods")
        Resource.Success(timetable)
    } catch (e: IOException) {
        Log.e(TAG, "Network failure fetching timetable", e)
        Resource.Error("Offline — showing cached timetable", e) as Resource<Timetable>
    }
}