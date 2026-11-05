package intranet.newtonhouse.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import intranet.newtonhouse.data.remote.EduBridgeApi
import intranet.newtonhouse.data.remote.dto.AssessmentItemDto
import intranet.newtonhouse.data.remote.dto.MarkRecordDto
import intranet.newtonhouse.data.remote.dto.StudentIdRequest
import intranet.newtonhouse.data.UserPreferences
import intranet.newtonhouse.data.repository.AcademicRepo
import intranet.newtonhouse.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject

data class AcademicUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val marks: List<MarkRecordDto> = emptyList(),
    val assessments: List<AssessmentItemDto> = emptyList(),
    val studentId: Int = 0
)

@HiltViewModel
class AcademicViewModel @Inject constructor(
    private val api: EduBridgeApi,
    private val prefs: UserPreferences
) : ViewModel() {

    private val _state = MutableStateFlow(AcademicUiState())
    val state: StateFlow<AcademicUiState> = _state

    fun load(studentId: Int) {
        if (_state.value.studentId == studentId && _state.value.marks.isNotEmpty()) return
        _state.value = _state.value.copy(isLoading = true, error = null, studentId = studentId)

        viewModelScope.launch {
            try {
                val token = prefs.getAccessToken()
                if (token.isNullOrBlank()) {
                    _state.value = _state.value.copy(isLoading = false, error = "Not logged in")
                    return@launch
                }

                val marksResponse = api.getStudentMarks("Bearer $token", StudentIdRequest(studentId))
                val marks = marksResponse.body()?.data.orEmpty()

                val assessmentsResponse = api.getStudentAssessments("Bearer $token", StudentIdRequest(studentId))
                val assessments = assessmentsResponse.body()?.data.orEmpty()

                _state.value = AcademicUiState(
                    isLoading = false,
                    marks = marks,
                    assessments = assessments,
                    studentId = studentId
                )
            } catch (e: IOException) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = "Cannot reach server. Check connection."
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load academic data"
                )
            }
        }
    }
}