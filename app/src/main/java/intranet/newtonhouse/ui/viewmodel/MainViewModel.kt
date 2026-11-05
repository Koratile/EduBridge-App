package intranet.newtonhouse.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import intranet.newtonhouse.data.UserPreferences
import intranet.newtonhouse.data.model.Role
import intranet.newtonhouse.data.model.User
import intranet.newtonhouse.data.remote.EduBridgeApi
import intranet.newtonhouse.data.remote.dto.UserIdRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val api: EduBridgeApi,
    private val prefs: UserPreferences
) : ViewModel() {

    private val _studentId = MutableStateFlow(0)
    val studentId: StateFlow<Int> = _studentId

    fun loadStudentId(user: User) {
        if (user.role != Role.STUDENT) {
            return
        }

        viewModelScope.launch {
            try {
                val token = prefs.getAccessToken()
                if (token.isNullOrBlank()) {
                    return@launch
                }

                val response = api.getStudentIdByUserId("Bearer $token", UserIdRequest(user.id))
                val body = response.body()

                if (response.isSuccessful && body != null && body.success) {
                    val foundId = body.data
                    if (foundId != null) {
                        _studentId.value = foundId
                    }
                }
            } catch (e: Exception) {
                _studentId.value = 0
            }
        }
    }
}
