package intranet.newtonhouse.ui.viewmodel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import intranet.newtonhouse.data.model.User
import intranet.newtonhouse.data.repository.AcademicRepo
import intranet.newtonhouse.data.repository.CommunicationRepo
import intranet.newtonhouse.data.repository.StudentRepo
import intranet.newtonhouse.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardStats(
    val attendanceRate: Double = 0.0,
    val overallAverage: Double = 0.0,
    val students: Int = 0,
    val pendingConsents: Int = 0
)

data class DashboardUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val stats: DashboardStats = DashboardStats(),
    val weeklyAttendance: List<Pair<String, Float>> = emptyList(),
    val termProgression: List<Pair<String, Float>> = emptyList(),
    val currentTermAverage: Double = 0.0,
    val subjectBreakdown: List<Pair<String, Double>> = emptyList(),
    val upcomingAssessments: List<Triple<String, String, String>> = emptyList()
)

data class QuickLink(
    val route: String,
    val label: String,
    val icon: ImageVector
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val academicRepository: AcademicRepo,
    private val communicationRepository: CommunicationRepo,
    private val studentRepository: StudentRepo
) : ViewModel() {

    private val _state = MutableStateFlow(DashboardUiState())
    val state: StateFlow<DashboardUiState> = _state

    fun loadDashboard(userId: Int) {
        _state.value = _state.value.copy(isLoading = true, error = null)

        viewModelScope.launch {
            try {
                // Load students
                val studentsResult = studentRepository.refreshStudents()
                val students = if (studentsResult is Resource.Success) studentsResult.data else emptyList()

                // Load marks for the first student (or empty)
                val firstStudentId = students.firstOrNull()?.id
                val marks = if (firstStudentId != null) {
                    val marksResult = academicRepository.refreshMarks(firstStudentId)
                    if (marksResult is Resource.Success) marksResult.data else emptyList()
                } else emptyList()

                // Load notices to count unread
                val noticesResult = communicationRepository.refreshNotices()
                val notices = if (noticesResult is Resource.Success) noticesResult.data else emptyList()

                // Compute averages
                val overallAverage = if (marks.isNotEmpty()) marks.map { it.score }.average() else 0.0
                val subjectBreakdown = marks.groupBy { it.subject }.map { (subject, marksList) ->
                    subject to marksList.map { it.score }.average()
                }

                _state.value = DashboardUiState(
                    isLoading = false,
                    stats = DashboardStats(
                        attendanceRate = 96.4,   // TODO: wire to AttendanceRepository
                        overallAverage = overallAverage,
                        students = students.size,
                        pendingConsents = 0       // TODO: wire to ConsentRepository
                    ),
                    weeklyAttendance = listOf(
                        "Mon" to 98f, "Tue" to 95f, "Wed" to 100f, "Thu" to 94f, "Fri" to 97f
                    ),  // TODO: wire to AttendanceRepository
                    termProgression = listOf(
                        "Term 1" to 76f, "Term 2" to 78.5f, "Term 3" to 80f, "Term 4" to 81.5f
                    ),  // TODO: wire to ReportCardRepository
                    currentTermAverage = overallAverage,
                    subjectBreakdown = subjectBreakdown,
                    upcomingAssessments = emptyList()   // TODO: wire to AssessmentRepository
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load dashboard"
                )
            }
        }
    }

    fun quickLinksForRole(role: String): List<QuickLink> = when (role) {
        "Admin" -> listOf(
            QuickLink("/Students", "Students", Icons.Outlined.PeopleOutline),
            QuickLink("/Notices", "Notices", Icons.Outlined.Notifications),
            QuickLink("/Academic", "Academic", Icons.Outlined.School),
            QuickLink("/Forms", "Forms", Icons.Outlined.Description)
        )
        "Teacher", "HeadOfDepartment" -> listOf(
            QuickLink("/Students", "Students", Icons.Outlined.PeopleOutline),
            QuickLink("/Academic", "Academic", Icons.Outlined.School),
            QuickLink("/Notices", "Notices", Icons.Outlined.Notifications),
            QuickLink("/Contacts", "Contacts", Icons.Outlined.ContactPage)
        )
        "Parent" -> listOf(
            QuickLink("/Academic", "Academic", Icons.Outlined.School),
            QuickLink("/Payments", "Payments", Icons.Outlined.CreditCard),
            QuickLink("/Forms", "Forms", Icons.Outlined.Description),
            QuickLink("/Notices", "Notices", Icons.Outlined.Notifications)
        )
        "Student" -> listOf(
            QuickLink("/Academic", "Academic", Icons.Outlined.School),
            QuickLink("/Notices", "Notices", Icons.Outlined.Notifications),
            QuickLink("/Contacts", "Contacts", Icons.Outlined.ContactPage)
        )
        else -> emptyList()
    }
}
