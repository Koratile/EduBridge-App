package intranet.newtonhouse.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import intranet.newtonhouse.data.model.Mark
import intranet.newtonhouse.data.repository.AcademicRepo
import intranet.newtonhouse.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AcademicViewModel @Inject constructor(
    private val repository: AcademicRepository
) : ViewModel() {

    // Live marks list (backed by Room — updates automatically when cache changes)
    val marks: StateFlow<List<Mark>> = repository
        .observeMarks("") // we'll see the studentId issue below
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _selectedTab = MutableStateFlow(0)
    val selectedTab: StateFlow<Int> = _selectedTab

    private var loadedStudentId: String? = null

    fun loadMarks(studentId: String) {
        if (loadedStudentId == studentId) return
        loadedStudentId = studentId
        _isLoading.value = true
        _error.value = null

        viewModelScope.launch {
            when (val result = repository.refreshMarks(studentId)) {
                is Resource.Success -> _error.value = null
                is Resource.Error   -> _error.value = result.message
                is Resource.Empty   -> _error.value = "No marks available"
                else -> Unit
            }
            _isLoading.value = false
        }
    }

    fun selectTab(index: Int) {
        _selectedTab.value = index
    }

    fun clearError() {
        _error.value = null
    }
}