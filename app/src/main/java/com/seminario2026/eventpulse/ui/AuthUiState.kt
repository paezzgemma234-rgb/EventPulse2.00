package com.seminario2026.eventpulse.ui

sealed interface AuthUiState {
    object Idle : AuthUiState
    object Loading : AuthUiState
    data class Success(val message: String) : AuthUiState
    data class Error(val errorMessage: String) : AuthUiState
}
