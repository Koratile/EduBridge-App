package intranet.newtonhouse.data.repository

import android.util.Log
import intranet.newtonhouse.data.remote.EduBridgeApi
import intranet.newtonhouse.data.local.dao.StudentDao
import intranet.newtonhouse.data.mapper.toDomain
import intranet.newtonhouse.data.mapper.toEntity
import intranet.newtonhouse.data.model.Student
import intranet.newtonhouse.data.remote.dto.CreateStudentWithParentRequest
import intranet.newtonhouse.util.Resource
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.IOException

class StudentRepo(
    private val api: EduBridgeApi,
    private val dao: StudentDao
) {
    private companion object { const val TAG = "EduBridge-Repo-Student" }

    fun observeStudents(): Flow<List<Student>> =
        dao.observeAll().map { list -> list.map { it.toDomain() } }

    fun observeStudent(studentId: String): Flow<Student?> =
        dao.observeById(studentId).map { it?.toDomain() }

    suspend fun refreshStudents(): Resource<List<Student>> {
        Log.d(TAG, "Refreshing students from API")
        return try {
            val dtos = api.getLinkedStudents()
            if (dtos.isEmpty()) {
                Log.w(TAG, "API returned empty student list")
                return Resource.Empty("No students found")
            }
            val domains = dtos.map { it.toDomain() }        // map once
            dao.upsertAll(domains.map { it.toEntity() })
            Log.d(TAG, "Cached ${domains.size} students")
            Resource.Success(domains)
        } catch (e: CancellationException) {
            throw e                                          // never swallow
        } catch (e: IOException) {
            Log.e(TAG, "Network failure refreshing students", e)
            Resource.Error("Offline — showing cached students", e)
        } catch (e: Exception) {
            Log.e(TAG, "Unexpected error refreshing students", e)
            Resource.Error("Failed to load students", e)
        }
    }

    suspend fun createStudentWithParent(
        request: CreateStudentWithParentRequest
    ): Resource<Student> {
        Log.d(TAG, "Creating student + parent")
        return try {
            val dto = api.createStudentWithParent(request)
            val domain = dto.toDomain()
            dao.upsertAll(listOf(domain.toEntity()))
            Log.d(TAG, "Created student ${domain.studentID}")
            Resource.Success(domain)
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            Log.e(TAG, "Network failure creating student", e)
            Resource.Error("No internet connection", e)
        } catch (e: Exception) {
            Log.e(TAG, "Error creating student", e)
            Resource.Error("Failed to create student", e)
        }
    }
}