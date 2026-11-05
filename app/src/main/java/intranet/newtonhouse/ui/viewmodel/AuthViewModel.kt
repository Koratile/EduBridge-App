package intranet.newtonhouse.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import intranet.newtonhouse.data.model.User
import intranet.newtonhouse.data.Repo.AuthRepo
import intranet.newtonhouse.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepo: AuthRepo
) : ViewModel() {

    private val _state = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val state: StateFlow<AuthUiState> = _state

    fun login(username: String, password: String) {
        if (username.isBlank() || password.isBlank()) {
            _state.value = AuthUiState.Error("Username and password are required.")
            return
        }
        _state.value = AuthUiState.Loading

        viewModelScope.launch {
            when (val result = authRepo.login(username, password)) {
                is Resource.Success -> _state.value = AuthUiState.Success(result.data)
                is Resource.Error   -> _state.value = AuthUiState.Error(result.message)
                is Resource.Empty   -> _state.value = AuthUiState.Error("Empty response from server.")
                else                -> _state.value = AuthUiState.Error("Login failed.")
            }
        }
    }

    fun logout() {
        viewModelScope.launch { authRepo.logout() }
        _state.value = AuthUiState.Idle
    }
}

sealed interface AuthUiState {
    object Idle : AuthUiState
    object Loading : AuthUiState
    data class Success(val user: User) : AuthUiState
    data class Error(val message: String) : AuthUiState
}