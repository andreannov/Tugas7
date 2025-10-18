package com.example.tugas6revisi

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class LoginUiState(
    val email: String = "",
    val password: String = ""
)

data class RegisterUiState(
    val nim: String = "",
    val nama: String = "",
    val email: String = "",
    val alamat: String = ""
)


class AuthViewModel : ViewModel() {

    private val _loginUiState = MutableStateFlow(LoginUiState())
    val loginUiState: StateFlow<LoginUiState> = _loginUiState.asStateFlow()

    private val _registerUiState = MutableStateFlow(RegisterUiState())
    val registerUiState: StateFlow<RegisterUiState> = _registerUiState.asStateFlow()

    fun onLoginEmailChanged(email: String) {
        _loginUiState.update { it.copy(email = email) }
    }

    fun onLoginPasswordChanged(password: String) {
        _loginUiState.update { it.copy(password = password) }
    }

    fun onRegisterNimChanged(nim: String) {
        _registerUiState.update { it.copy(nim = nim) }
    }

    fun onRegisterNamaChanged(nama: String) {
        _registerUiState.update { it.copy(nama = nama) }
    }

    fun onRegisterEmailChanged(email: String) {
        _registerUiState.update { it.copy(email = email) }
    }

    fun onRegisterAlamatChanged(alamat: String) {
        _registerUiState.update { it.copy(alamat = alamat) }
    }

    fun handleLogin(onNavigateToDetail: (String) -> Unit) {
        val email = _loginUiState.value.email

        _loginUiState.update { LoginUiState() }

        onNavigateToDetail(email)
    }

    fun handleRegister(onNavigateToDetail: (String, String, String, String) -> Unit) {
        val nim = _registerUiState.value.nim
        val nama = _registerUiState.value.nama
        val email = _registerUiState.value.email
        val alamat = _registerUiState.value.alamat
        _registerUiState.update { RegisterUiState() }
        onNavigateToDetail(nim, nama, email, alamat)
    }
}