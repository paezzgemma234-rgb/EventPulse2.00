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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seminario2026.eventpulse.ui.components.NavCalendarIcon
import com.seminario2026.eventpulse.ui.components.NavFavoritesIcon
import com.seminario2026.eventpulse.ui.components.NavPassesIcon
import com.seminario2026.eventpulse.ui.components.VectorPersonIcon
import com.seminario2026.eventpulse.ui.theme.AcidLime
import com.seminario2026.eventpulse.ui.theme.CyberCyan
import com.seminario2026.eventpulse.ui.theme.DarkCharcoal
import com.seminario2026.eventpulse.ui.theme.DeepSpace
import com.seminario2026.eventpulse.ui.theme.ElectricViolet
import com.seminario2026.eventpulse.ui.theme.EventPulseTheme
import com.seminario2026.eventpulse.ui.theme.MidnightVoid
import com.seminario2026.eventpulse.ui.theme.MutedSilver
import com.seminario2026.eventpulse.ui.theme.NeonMagenta
import com.seminario2026.eventpulse.ui.theme.SoftWhite
import com.seminario2026.eventpulse.ui.theme.glassmorphic

@Composable
fun ProfileOptionCard(
    title: String,
    subtitle: String,
    accentColor: Color,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .glassmorphic(shape = RoundedCornerShape(20.dp), backgroundColor = DarkCharcoal.copy(alpha = 0.8f))
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(DarkCharcoal)
                    .border(1.dp, accentColor.copy(alpha = 0.6f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                icon()
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = SoftWhite
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MutedSilver
                )
            }

            Text(
                text = "→",
                style = MaterialTheme.typography.titleMedium,
                color = CyberCyan
            )
        }
    }
}

@Composable
fun ProfileScreen(
    onNavigateToFavorites: () -> Unit,
    onNavigateToSavedTickets: () -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MidnightVoid)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp)
            .padding(bottom = 110.dp)
    ) {
        // Header
        Text(
            text = "Mi Perfil",
            style = MaterialTheme.typography.displayMedium.copy(fontSize = 26.sp),
            fontWeight = FontWeight.Bold,
            color = SoftWhite
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Hero User Card matching Profile Mockup Image
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // User Avatar Container with Glowing Ring
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(NeonMagenta, CyberCyan, ElectricViolet)
                        )
                    )
                    .border(2.dp, SoftWhite, CircleShape)
                    .padding(3.dp)
                    .clip(CircleShape)
                    .background(DarkCharcoal),
                contentAlignment = Alignment.Center
            ) {
                VectorPersonIcon(iconSize = 38.dp, color = CyberCyan)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Gemma Paez",
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp),
                    fontWeight = FontWeight.Bold,
                    color = SoftWhite
                )

                Text(
                    text = "gemma.paez@email.com",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedSilver
                )

                Spacer(modifier = Modifier.height(6.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(ElectricViolet.copy(alpha = 0.3f))
                        .border(1.dp, ElectricViolet, RoundedCornerShape(50))
                        .padding(horizontal = 10.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "★ Miembro desde 2026",
                        style = MaterialTheme.typography.labelSmall,
                        color = SoftWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Section "Mis Estadísticas"
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(DeepSpace)
                .border(1.dp, CyberCyan.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                .padding(16.dp)
        ) {
            Column {
                Text(
                    text = "Mis Estadísticas",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = CyberCyan
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        NavPassesIcon(color = CyberCyan)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "2", style = MaterialTheme.typography.titleLarge, color = SoftWhite, fontWeight = FontWeight.Bold)
                        Text(text = "Pases obtenidos", style = MaterialTheme.typography.labelSmall, color = MutedSilver)
                    }

                    Box(modifier = Modifier.height(30.dp).width(1.dp).background(MutedSilver.copy(alpha = 0.2f)))

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        NavFavoritesIcon(isSelected = true, color = NeonMagenta)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "5", style = MaterialTheme.typography.titleLarge, color = SoftWhite, fontWeight = FontWeight.Bold)
                        Text(text = "Eventos favoritos", style = MaterialTheme.typography.labelSmall, color = MutedSilver)
                    }

                    Box(modifier = Modifier.height(30.dp).width(1.dp).background(MutedSilver.copy(alpha = 0.2f)))

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        NavCalendarIcon(color = ElectricViolet)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "12", style = MaterialTheme.typography.titleLarge, color = SoftWhite, fontWeight = FontWeight.Bold)
                        Text(text = "Eventos asistidos", style = MaterialTheme.typography.labelSmall, color = MutedSilver)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Options List
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            ProfileOptionCard(
                title = "Mis Favoritos",
                subtitle = "Guardá tus eventos preferidos",
                accentColor = NeonMagenta,
                icon = { NavFavoritesIcon(isSelected = true, color = NeonMagenta) },
                onClick = onNavigateToFavorites
            )

            ProfileOptionCard(
                title = "Mis Pases",
                subtitle = "Consultá tus pases obtenidos",
                accentColor = CyberCyan,
                icon = { NavPassesIcon(color = CyberCyan) },
                onClick = onNavigateToSavedTickets
            )

            ProfileOptionCard(
                title = "Notificaciones",
                subtitle = "Gestioná tus notificaciones",
                accentColor = ElectricViolet,
                icon = { VectorPersonIcon(color = ElectricViolet) },
                onClick = {}
            )

            ProfileOptionCard(
                title = "Configuración",
                subtitle = "Personalizá tu experiencia",
                accentColor = AcidLime,
                icon = { VectorPersonIcon(color = AcidLime) },
                onClick = {}
            )

            ProfileOptionCard(
                title = "Ayuda y Soporte",
                subtitle = "Obtené ayuda y contactanos",
                accentColor = CyberCyan,
                icon = { VectorPersonIcon(color = CyberCyan) },
                onClick = {}
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Logout Button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .clip(RoundedCornerShape(50))
                .background(DarkCharcoal)
                .border(1.dp, NeonMagenta, RoundedCornerShape(50))
                .clickable { onLogout() },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Cerrar Sesión",
                style = MaterialTheme.typography.titleMedium,
                color = NeonMagenta,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

// ------------------- PREVIEWS -------------------

@Preview(name = "Profile Screen Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun ProfileScreenPreview() {
    EventPulseTheme {
        ProfileScreen(
            onNavigateToFavorites = {},
            onNavigateToSavedTickets = {},
            onLogout = {}
        )
    }
}
