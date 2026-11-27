package com.seminario2026.eventpulse.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seminario2026.eventpulse.ui.AuthUiState
import com.seminario2026.eventpulse.ui.AuthViewModel
import com.seminario2026.eventpulse.ui.components.EventPulseLogoHeader
import com.seminario2026.eventpulse.ui.components.NeonButton
import com.seminario2026.eventpulse.ui.theme.AcidLime
import com.seminario2026.eventpulse.ui.theme.CyberCyan
import com.seminario2026.eventpulse.ui.theme.DarkCharcoal
import com.seminario2026.eventpulse.ui.theme.DeepSpace
import com.seminario2026.eventpulse.ui.theme.EventPulseTheme
import com.seminario2026.eventpulse.ui.theme.MidnightVoid
import com.seminario2026.eventpulse.ui.theme.MutedSilver
import com.seminario2026.eventpulse.ui.theme.NeonMagenta
import com.seminario2026.eventpulse.ui.theme.SoftWhite

@Composable
fun ForgotPasswordScreen(
    authViewModel: AuthViewModel,
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("") }
    val uiState by authViewModel.uiState.collectAsState()

    val isEmailValid = authViewModel.isEmailValid(email)
    val isLoading = uiState is AuthUiState.Loading

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MidnightVoid)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            EventPulseLogoHeader(symbolSize = 44.dp, fontSize = 26f)

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Recuperar Contraseña",
                style = MaterialTheme.typography.titleLarge,
                color = SoftWhite,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Ingresa tu correo electrónico registrado y te enviaremos instrucciones para restablecer tu contraseña.",
                style = MaterialTheme.typography.bodyMedium,
                color = MutedSilver,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Form Container Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(DeepSpace.copy(alpha = 0.9f))
                    .padding(20.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Correo Electrónico",
                        style = MaterialTheme.typography.labelSmall,
                        color = SoftWhite,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            authViewModel.clearState()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("ejemplo@eventpulse.com", color = MutedSilver.copy(alpha = 0.6f)) },
                        leadingIcon = { Text("✉️", style = MaterialTheme.typography.titleSmall) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CyberCyan,
                            unfocusedBorderColor = DarkCharcoal,
                            focusedContainerColor = DarkCharcoal,
                            unfocusedContainerColor = DarkCharcoal,
                            focusedTextColor = SoftWhite,
                            unfocusedTextColor = SoftWhite
                        ),
                        shape = RoundedCornerShape(14.dp)
                    )

                    if (email.isNotEmpty() && !isEmailValid) {
                        Text(
                            text = "Formato de correo no válido",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = NeonMagenta,
                            modifier = Modifier.padding(top = 4.dp, start = 4.dp)
                        )
                    }

                    // Success Feedback State
                    if (uiState is AuthUiState.Success) {
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = (uiState as AuthUiState.Success).message,
                            style = MaterialTheme.typography.bodySmall,
                            color = AcidLime,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // Error Feedback State
                    if (uiState is AuthUiState.Error) {
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = (uiState as AuthUiState.Error).errorMessage,
                            style = MaterialTheme.typography.bodySmall,
                            color = NeonMagenta,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    if (isLoading) {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = CyberCyan, modifier = Modifier.size(36.dp))
                        }
                    } else {
                        NeonButton(
                            text = "ENVIAR ENLACE DE RECUPERACIÓN",
                            onClick = { authViewModel.resetPassword(email) },
                            modifier = Modifier.fillMaxWidth(),
                            gradientColors = if (isEmailValid) listOf(NeonMagenta, CyberCyan) else listOf(DarkCharcoal, DarkCharcoal)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Navigation to Login Link
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "← ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CyberCyan
                )
                Text(
                    text = "Volver al Inicio de Sesión",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CyberCyan,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigateToLogin() }
                )
            }
        }
    }
}

// ------------------- PREVIEWS -------------------

@Preview(name = "Forgot Password Screen Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun ForgotPasswordScreenPreview() {
    EventPulseTheme {
        val viewModel = remember { AuthViewModel() }
        ForgotPasswordScreen(
            authViewModel = viewModel,
            onNavigateToLogin = {}
        )
    }
}
