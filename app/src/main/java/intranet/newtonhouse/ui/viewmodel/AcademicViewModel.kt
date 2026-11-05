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
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AcademicViewModel @Inject constructor(
    private val repository: AcademicRepo
) : ViewModel() {

    private val _studentId = MutableStateFlow<Int?>(null)

    val marks: StateFlow<List<Mark>> = _studentId
        .filterNotNull()
        .flatMapLatest { id -> repository.observeMarks(id) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _selectedTab = MutableStateFlow(0)
    val selectedTab: StateFlow<Int> = _selectedTab

    fun loadMarks(studentId: Int) {
        if (_studentId.value == studentId) return
        _studentId.value = studentId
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