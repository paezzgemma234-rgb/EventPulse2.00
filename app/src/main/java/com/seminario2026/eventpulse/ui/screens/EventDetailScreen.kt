package com.seminario2026.eventpulse.ui.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seminario2026.eventpulse.data.EventRepositoryImpl
import com.seminario2026.eventpulse.model.DigitalTicket
import com.seminario2026.eventpulse.ui.AuthViewModel
import com.seminario2026.eventpulse.ui.MainViewModel
import com.seminario2026.eventpulse.ui.components.AudioPulseVisualizer
import com.seminario2026.eventpulse.ui.components.GlassChip
import com.seminario2026.eventpulse.ui.components.NeonButton
import com.seminario2026.eventpulse.ui.components.VectorHeartIcon
import com.seminario2026.eventpulse.ui.components.VenueMapZoomDialog
import com.seminario2026.eventpulse.ui.theme.AcidLime
import com.seminario2026.eventpulse.ui.theme.CyberCyan
import com.seminario2026.eventpulse.ui.theme.DarkCharcoal
import com.seminario2026.eventpulse.ui.theme.DeepSpace
import com.seminario2026.eventpulse.ui.theme.DigitalOrange
import com.seminario2026.eventpulse.ui.theme.ElectricViolet
import com.seminario2026.eventpulse.ui.theme.EventPulseTheme
import com.seminario2026.eventpulse.ui.theme.MidnightVoid
import com.seminario2026.eventpulse.ui.theme.MutedSilver
import com.seminario2026.eventpulse.ui.theme.NeonMagenta
import com.seminario2026.eventpulse.ui.theme.SoftWhite
import com.seminario2026.eventpulse.ui.theme.SurfaceGlassBorder
import com.seminario2026.eventpulse.ui.theme.glassmorphic
import com.seminario2026.eventpulse.ui.theme.pulsingGlow

@Composable
fun EventDetailScreen(
    eventId: String,
    viewModel: MainViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel? = null,
    onNavigateToMap: (() -> Unit)? = null,
    onNavigateToLogin: (() -> Unit)? = null,
    onNavigateToSavedTickets: (() -> Unit)? = null
) {
    val event = viewModel.getEventById(eventId) ?: return
    val isLoggedIn by authViewModel?.isLoggedIn?.collectAsState() ?: remember { mutableStateOf(true) }
    var selectedTab by remember { mutableIntStateOf(0) }
    var showTicketModal by remember { mutableStateOf(false) }
    var showMapDialog by remember { mutableStateOf(false) }
    var generatedTicket by remember { mutableStateOf<DigitalTicket?>(null) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MidnightVoid)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 110.dp)
        ) {
            // Hero Image / Header Banner matching Event Detail Mockup
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(ElectricViolet.copy(alpha = 0.85f), DeepSpace, MidnightVoid)
                            )
                        )
                        .padding(20.dp)
                ) {
                    // Top Overlay Navigation Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(DarkCharcoal.copy(alpha = 0.8f))
                                .border(1.dp, CyberCyan.copy(alpha = 0.5f), CircleShape)
                                .clickable { onBackClick() },
                            contentAlignment = Alignment.Center
                        ) {
                            FilterBackIcon(color = SoftWhite)
                        }

                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(DarkCharcoal.copy(alpha = 0.8f))
                                .border(1.dp, NeonMagenta.copy(alpha = 0.6f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            VectorHeartIcon(
                                isFavorite = event.isFavorite,
                                onClick = { viewModel.toggleFavorite(event.id) }
                            )
                        }
                    }
                }
            }

            // Title, Category Chips, Date & Location Content below Image
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    Text(
                        text = event.title,
                        style = MaterialTheme.typography.displayMedium.copy(fontSize = 26.sp),
                        fontWeight = FontWeight.Bold,
                        color = SoftWhite
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Category Pills Row
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        GlassChip(
                            text = event.category.title,
                            isSelected = true,
                            onClick = {},
                            accentColor = ElectricViolet
                        )
                        GlassChip(
                            text = "Arte Digital",
                            isSelected = true,
                            onClick = {},
                            accentColor = AcidLime
                        )
                        GlassChip(
                            text = "Interacción",
                            isSelected = true,
                            onClick = {},
                            accentColor = CyberCyan
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Date & Time Row with Vector Calendar Icon
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Canvas(modifier = Modifier.size(18.dp)) {
                            val w = size.width
                            val h = size.height
                            val stroke = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.6f.dp.toPx())
                            drawRoundRect(
                                color = SoftWhite,
                                topLeft = androidx.compose.ui.geometry.Offset(0f, h * 0.2f),
                                size = androidx.compose.ui.geometry.Size(w, h * 0.8f),
                                cornerRadius = androidx.compose.ui.geometry.CornerRadius(2.dp.toPx(), 2.dp.toPx()),
                                style = stroke
                            )
                            drawLine(SoftWhite, androidx.compose.ui.geometry.Offset(w * 0.25f, 0f), androidx.compose.ui.geometry.Offset(w * 0.25f, h * 0.3f), strokeWidth = 1.6f.dp.toPx())
                            drawLine(SoftWhite, androidx.compose.ui.geometry.Offset(w * 0.75f, 0f), androidx.compose.ui.geometry.Offset(w * 0.75f, h * 0.3f), strokeWidth = 1.6f.dp.toPx())
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = "${event.date} • 16:00 - 17:00",
                            style = MaterialTheme.typography.bodyLarge,
                            color = SoftWhite,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Location Row with Vector Pin Icon & Matching Zone Color
                    val locationColor = when {
                        event.location.contains("Sala 3", ignoreCase = true) -> DigitalOrange
                        event.location.contains("Sala 2", ignoreCase = true) -> ElectricViolet
                        event.location.contains("Sala Principal", ignoreCase = true) -> NeonMagenta
                        event.location.contains("Patio Central", ignoreCase = true) -> AcidLime
                        else -> CyberCyan
                    }

                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                val roomId = when {
                                    event.location.contains("Sala 3", ignoreCase = true) -> "sala-3"
                                    event.location.contains("Sala 2", ignoreCase = true) -> "sala-2"
                                    event.location.contains("Sala Principal", ignoreCase = true) -> "sala-principal"
                                    event.location.contains("Patio Central", ignoreCase = true) -> "patio-central"
                                    else -> "sala-3"
                                }
                                viewModel.selectRoomOnMap(roomId)
                                if (onNavigateToMap != null) {
                                    onNavigateToMap()
                                } else {
                                    showMapDialog = true
                                }
                            }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Canvas(modifier = Modifier.size(18.dp)) {
                            val w = size.width
                            val h = size.height
                            val stroke = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.6f.dp.toPx())
                            val pinPath = Path().apply {
                                moveTo(w * 0.5f, h * 0.85f)
                                cubicTo(w * 0.20f, h * 0.58f, w * 0.18f, h * 0.35f, w * 0.5f, h * 0.18f)
                                cubicTo(w * 0.82f, h * 0.35f, w * 0.80f, h * 0.58f, w * 0.5f, h * 0.85f)
                                close()
                            }
                            drawPath(path = pinPath, color = locationColor, style = stroke)
                            drawCircle(
                                color = locationColor,
                                radius = w * 0.10f,
                                center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.40f)
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = event.location,
                            style = MaterialTheme.typography.bodyLarge,
                            color = SoftWhite,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Description Paragraph
                    Text(
                        text = event.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MutedSilver,
                        lineHeight = 22.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Room mapping matching VenueMapScreen rooms & colors exactly
                    val (roomTitle, roomColor, roomId) = when {
                        event.location.contains("Sala 3", ignoreCase = true) || event.location.contains("Talleres", ignoreCase = true) ->
                            Triple("Sala 3 — Talleres", DigitalOrange, "sala-3")
                        event.location.contains("Sala 2", ignoreCase = true) || event.location.contains("Videoarte", ignoreCase = true) ->
                            Triple("Sala 2 — Videoarte", ElectricViolet, "sala-2")
                        event.location.contains("Patio Central", ignoreCase = true) || event.location.contains("Instalaciones", ignoreCase = true) ->
                            Triple("Patio Central — Instalaciones", AcidLime, "patio-central")
                        else ->
                            Triple("Sala Principal — Conferencias", NeonMagenta, "sala-principal")
                    }

                    // Simplified Location Card with matching room name and color
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(DeepSpace)
                            .border(1.dp, roomColor.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
                            .clickable {
                                viewModel.selectRoomOnMap(roomId)
                                if (onNavigateToMap != null) {
                                    onNavigateToMap()
                                } else {
                                    showMapDialog = true
                                }
                            }
                            .padding(16.dp)
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = "Ubicación",
                                style = MaterialTheme.typography.labelSmall,
                                color = roomColor,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = event.location,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = SoftWhite
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = roomTitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = roomColor,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Ver en el mapa →",
                                style = MaterialTheme.typography.labelLarge,
                                color = CyberCyan,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Tab Selector Row
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    GlassChip(
                        text = "INFORMACIÓN",
                        isSelected = selectedTab == 0,
                        onClick = { selectedTab = 0 }
                    )
                    GlassChip(
                        text = "CRONOGRAMA",
                        isSelected = selectedTab == 1,
                        onClick = { selectedTab = 1 }
                    )
                    GlassChip(
                        text = "ARTISTAS",
                        isSelected = selectedTab == 2,
                        onClick = { selectedTab = 2 }
                    )
                }
            }

            // Tab Content
            when (selectedTab) {
                0 -> {
                    item {
                        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                            Text(
                                text = "ESPECIFICACIONES TÉCNICAS",
                                style = MaterialTheme.typography.labelLarge,
                                color = NeonMagenta
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            SpecCard(title = "Sonido Espacial 3D", value = "AmbiSonic 64 Canales High-Res")
                            SpecCard(title = "Pantalla & Mapeo", value = "FullDome Geodésico 360° + Laser Sync")
                            SpecCard(title = "Interactividad", value = "Captura de Frecuencia Cardíaca & IA Bio-Data")
                        }
                    }
                }

                1 -> {
                    items(event.stages) { stage ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 6.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .glassmorphic(shape = RoundedCornerShape(16.dp))
                                .padding(16.dp)
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = stage.stageName.uppercase(),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = AcidLime
                                    )
                                    Text(
                                        text = stage.timeSlot,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = CyberCyan
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = stage.artistName,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = SoftWhite
                                )

                                Text(
                                    text = stage.genre,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MutedSilver
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "Intensidad de Pulso: ${stage.pulseIntensity}%",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = NeonMagenta
                                    )
                                    AudioPulseVisualizer(
                                        barCount = 6,
                                        activeColor = CyberCyan,
                                        height = 18.dp
                                    )
                                }
                            }
                        }
                    }
                }

                2 -> {
                    items(event.artists) { artist ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 8.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .glassmorphic(shape = RoundedCornerShape(16.dp))
                                .padding(16.dp)
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(48.dp)
                                            .clip(CircleShape)
                                            .background(
                                                brush = Brush.radialGradient(
                                                    listOf(ElectricViolet, DarkCharcoal)
                                                )
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = artist.name.take(1),
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = SoftWhite
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(14.dp))

                                    Column {
                                        Text(
                                            text = artist.name,
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = SoftWhite
                                        )
                                        Text(
                                            text = artist.specialty,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = CyberCyan
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    text = artist.bio,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MutedSilver
                                )
                            }
                        }
                    }
                }
            }
        }

        // Bottom Action Button: "Obtener pase" / "Ver en Mis Pases"
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(MidnightVoid.copy(alpha = 0.95f))
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            NeonButton(
                text = if (event.hasPass) "Ver en Mis Pases" else "Obtener pase",
                onClick = {
                    if (event.hasPass) {
                        onNavigateToSavedTickets?.invoke()
                    } else if (!isLoggedIn) {
                        onNavigateToLogin?.invoke()
                    } else {
                        val ticket = viewModel.purchasePass(event.id)
                        generatedTicket = ticket
                        showTicketModal = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                gradientColors = if (event.hasPass) listOf(AcidLime, CyberCyan) else listOf(NeonMagenta, ElectricViolet)
            )
        }

        // Ticket Generation Modal
        if (showTicketModal && generatedTicket != null) {
            TicketDialog(
                ticket = generatedTicket!!,
                onDismiss = { showTicketModal = false }
            )
        }

        // Venue Map Zoom Modal
        if (showMapDialog) {
            VenueMapZoomDialog(
                onDismiss = { showMapDialog = false }
            )
        }
    }
}

@Composable
fun SpecCard(title: String, value: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(DarkCharcoal.copy(alpha = 0.7f))
            .border(1.dp, SurfaceGlassBorder, RoundedCornerShape(14.dp))
            .padding(14.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = CyberCyan,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                color = SoftWhite,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun TicketDialogContent(
    ticket: DigitalTicket,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    androidx.compose.material3.Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = DeepSpace
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "CYBER PASS GENERADO",
                style = MaterialTheme.typography.titleLarge,
                color = CyberCyan,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = ticket.eventTitle,
                style = MaterialTheme.typography.titleMedium,
                color = SoftWhite
            )
            Text(
                text = ticket.accessZone,
                style = MaterialTheme.typography.labelLarge,
                color = AcidLime
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .size(160.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MidnightVoid)
                    .pulsingGlow(colorPrimary = CyberCyan, colorSecondary = NeonMagenta, shape = RoundedCornerShape(16.dp))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cellSize = size.width / 6f
                    for (row in 0 until 6) {
                        for (col in 0 until 6) {
                            if ((row + col) % 2 == 0) {
                                drawRect(
                                    color = if ((row + col) % 3 == 0) CyberCyan else NeonMagenta,
                                    topLeft = androidx.compose.ui.geometry.Offset(col * cellSize, row * cellSize),
                                    size = androidx.compose.ui.geometry.Size(cellSize * 0.85f, cellSize * 0.85f)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "ID: ${ticket.ticketId}",
                style = MaterialTheme.typography.labelSmall,
                color = MutedSilver
            )

            Spacer(modifier = Modifier.height(20.dp))

            NeonButton(
                text = "ENTENDIDO",
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun TicketDialog(
    ticket: DigitalTicket,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {},
        containerColor = androidx.compose.ui.graphics.Color.Transparent,
        text = {
            TicketDialogContent(ticket = ticket, onDismiss = onDismiss)
        }
    )
}

// ------------------- PREVIEWS -------------------

@Preview(name = "Event Detail Screen Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun EventDetailScreenPreview() {
    EventPulseTheme {
        val viewModel = remember { MainViewModel(EventRepositoryImpl()) }
        EventDetailScreen(
            eventId = "mutek-2026",
            viewModel = viewModel,
            onBackClick = {}
        )
    }
}

@Preview(name = "Spec Card Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun SpecCardPreview() {
    EventPulseTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            SpecCard(title = "Sonido Espacial 3D", value = "AmbiSonic 64 Canales High-Res")
        }
    }
}

@Preview(name = "Ticket Dialog Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun TicketDialogPreview() {
    EventPulseTheme {
        val sampleTicket = DigitalTicket(
            ticketId = "PASS-9982-MUTEK",
            eventId = "mutek-2026",
            eventTitle = "MUTEK CyberPulse 2026",
            date = "28 OCTUBRE 2026",
            location = "Dome 360°, CABA",
            accessZone = "VIP FULLDOME ACCESS",
            qrCodeSeed = "PREVIEW_TOKEN"
        )
        Box(modifier = Modifier.padding(16.dp)) {
            TicketDialogContent(ticket = sampleTicket, onDismiss = {})
        }
    }
}
