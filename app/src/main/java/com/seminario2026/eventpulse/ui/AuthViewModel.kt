package com.seminario2026.eventpulse.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class AuthViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    fun isEmailValid(email: String): Boolean {
        val emailRegex = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return email.isNotBlank() && emailRegex.matches(email.trim())
    }

    fun isPasswordValid(password: String): Boolean {
        return password.length >= 6
    }

    fun login(email: String, password: String) {
        if (!isEmailValid(email)) {
            _uiState.value = AuthUiState.Error("Ingresa un correo electrónico válido.")
            return
        }
        if (!isPasswordValid(password)) {
            _uiState.value = AuthUiState.Error("La contraseña debe tener al menos 6 caracteres.")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            delay(1.seconds) // Simulación de autenticación local

            _isLoggedIn.value = true
            _uiState.value = AuthUiState.Success("¡Bienvenido a EventPulse!")
        }
    }

    fun register(name: String, email: String, password: String, confirmPass: String, termsAccepted: Boolean) {
        if (name.isBlank()) {
            _uiState.value = AuthUiState.Error("Ingresa tu nombre completo.")
            return
        }
        if (!isEmailValid(email)) {
            _uiState.value = AuthUiState.Error("Ingresa un correo electrónico válido.")
            return
        }
        if (!isPasswordValid(password)) {
            _uiState.value = AuthUiState.Error("La contraseña debe tener al menos 6 caracteres.")
            return
        }
        if (password != confirmPass) {
            _uiState.value = AuthUiState.Error("Las contraseñas no coinciden.")
            return
        }
        if (!termsAccepted) {
            _uiState.value = AuthUiState.Error("Debes aceptar los Términos y Condiciones.")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            delay(1.2.seconds) // Simulación de registro local

            _isLoggedIn.value = true
            _uiState.value = AuthUiState.Success("Cuenta creada exitosamente en EventPulse.")
        }
    }

    fun resetPassword(email: String) {
        if (!isEmailValid(email)) {
            _uiState.value = AuthUiState.Error("Ingresa un correo electrónico válido.")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            delay(1.seconds) // Simulación de envío de correo

            _uiState.value = AuthUiState.Success("Se ha enviado un enlace de recuperación a tu correo (Simulación local).")
        }
    }

    fun clearState() {
        _uiState.value = AuthUiState.Idle
    }

    fun logout() {
        _isLoggedIn.value = false
        _uiState.value = AuthUiState.Idle
    }
}
