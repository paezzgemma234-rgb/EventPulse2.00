package com.seminario2026.eventpulse.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seminario2026.eventpulse.ui.AuthUiState
import com.seminario2026.eventpulse.ui.AuthViewModel
import com.seminario2026.eventpulse.ui.components.EventPulseLogoHeader
import com.seminario2026.eventpulse.ui.components.NeonButton
import com.seminario2026.eventpulse.ui.components.VectorAppleIcon
import com.seminario2026.eventpulse.ui.components.VectorEyeIcon
import com.seminario2026.eventpulse.ui.components.VectorGoogleIcon
import com.seminario2026.eventpulse.ui.components.VectorLockIcon
import com.seminario2026.eventpulse.ui.components.VectorMailIcon
import com.seminario2026.eventpulse.ui.theme.CyberCyan
import com.seminario2026.eventpulse.ui.theme.DarkCharcoal
import com.seminario2026.eventpulse.ui.theme.DeepSpace
import com.seminario2026.eventpulse.ui.theme.EventPulseTheme
import com.seminario2026.eventpulse.ui.theme.MidnightVoid
import com.seminario2026.eventpulse.ui.theme.MutedSilver
import com.seminario2026.eventpulse.ui.theme.NeonMagenta
import com.seminario2026.eventpulse.ui.theme.SoftWhite

@Composable
fun LoginScreen(
    authViewModel: AuthViewModel,
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit,
    onNavigateToForgotPassword: () -> Unit,
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    val uiState by authViewModel.uiState.collectAsState()
    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()

    val isEmailValid = authViewModel.isEmailValid(email)
    val isPasswordValid = authViewModel.isPasswordValid(password)
    val isFormValid = isEmailValid && isPasswordValid
    val isLoading = uiState is AuthUiState.Loading

    LaunchedEffect(isLoggedIn) {
        if (isLoggedIn) {
            onLoginSuccess()
        }
    }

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

            EventPulseLogoHeader(symbolSize = 48.dp, fontSize = 28f)

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "¡Bienvenido a EventPulse!",
                style = MaterialTheme.typography.titleLarge,
                color = SoftWhite,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Ingresa a tu cuenta para explorar festivales de arte digital.",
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
                    // Email Field
                    Text(
                        text = "Correo electrónico",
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
                        placeholder = { Text("Correo electrónico", color = MutedSilver.copy(alpha = 0.6f)) },
                        leadingIcon = { VectorMailIcon(color = CyberCyan) },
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
                        shape = RoundedCornerShape(50)
                    )

                    if (email.isNotEmpty() && !isEmailValid) {
                        Text(
                            text = "Formato de correo no válido",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = NeonMagenta,
                            modifier = Modifier.padding(top = 4.dp, start = 8.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Password Field
                    Text(
                        text = "Contraseña",
                        style = MaterialTheme.typography.labelSmall,
                        color = SoftWhite,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            authViewModel.clearState()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Contraseña", color = MutedSilver.copy(alpha = 0.6f)) },
                        leadingIcon = { VectorLockIcon(color = CyberCyan) },
                        trailingIcon = {
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable { showPassword = !showPassword }
                                    .padding(4.dp)
                            ) {
                                VectorEyeIcon(isVisible = showPassword, color = MutedSilver)
                            }
                        },
                        singleLine = true,
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = CyberCyan,
                            unfocusedBorderColor = DarkCharcoal,
                            focusedContainerColor = DarkCharcoal,
                            unfocusedContainerColor = DarkCharcoal,
                            focusedTextColor = SoftWhite,
                            unfocusedTextColor = SoftWhite
                        ),
                        shape = RoundedCornerShape(50)
                    )

                    if (password.isNotEmpty() && !isPasswordValid) {
                        Text(
                            text = "Mínimo 6 caracteres requeridos",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = NeonMagenta,
                            modifier = Modifier.padding(top = 4.dp, start = 8.dp)
                        )
                    }

                    // Forgot Password Link
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "¿Olvidaste tu contraseña?",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 12.sp),
                            color = CyberCyan,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { onNavigateToForgotPassword() }
                        )
                    }

                    // Error Feedback State
                    if (uiState is AuthUiState.Error) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = (uiState as AuthUiState.Error).errorMessage,
                            style = MaterialTheme.typography.bodySmall,
                            color = NeonMagenta,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Login Button
                    if (isLoading) {
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = CyberCyan, modifier = Modifier.size(36.dp))
                        }
                    } else {
                        NeonButton(
                            text = "Ingresar",
                            onClick = { authViewModel.login(email, password) },
                            modifier = Modifier.fillMaxWidth(),
                            gradientColors = if (isFormValid) listOf(NeonMagenta, CyberCyan) else listOf(DarkCharcoal, DarkCharcoal)
                        )
                    }

                    // Social logins divider
                    Spacer(modifier = Modifier.height(18.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Spacer(
                            modifier = Modifier
                                .weight(1f)
                                .height(1.dp)
                                .background(MutedSilver.copy(alpha = 0.2f))
                        )
                        Text(
                            text = "  o continuá con  ",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = MutedSilver
                        )
                        Spacer(
                            modifier = Modifier
                                .weight(1f)
                                .height(1.dp)
                                .background(MutedSilver.copy(alpha = 0.2f))
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Social buttons row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Google Button
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                                .clip(RoundedCornerShape(50))
                                .background(DarkCharcoal)
                                .border(1.dp, MutedSilver.copy(alpha = 0.3f), RoundedCornerShape(50))
                                .clickable { authViewModel.login("google.user@eventpulse.com", "123456") },
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                VectorGoogleIcon(iconSize = 18.dp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Google",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = SoftWhite,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        // Apple Button
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                                .clip(RoundedCornerShape(50))
                                .background(DarkCharcoal)
                                .border(1.dp, MutedSilver.copy(alpha = 0.3f), RoundedCornerShape(50))
                                .clickable { authViewModel.login("apple.user@eventpulse.com", "123456") },
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                VectorAppleIcon(iconSize = 18.dp, color = SoftWhite)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Apple",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = SoftWhite,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Navigation to Register Link
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "¿No tenés cuenta? ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftWhite
                )
                Text(
                    text = "Registrate",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NeonMagenta,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigateToRegister() }
                )
            }
        }
    }
}

// ------------------- PREVIEWS -------------------

@Preview(name = "Login Screen Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun LoginScreenPreview() {
    EventPulseTheme {
        val viewModel = remember { AuthViewModel() }
        LoginScreen(
            authViewModel = viewModel,
            onLoginSuccess = {},
            onNavigateToRegister = {},
            onNavigateToForgotPassword = {}
        )
    }
}
