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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seminario2026.eventpulse.ui.MainViewModel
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
import com.seminario2026.eventpulse.ui.theme.glassmorphic

data class RoomData(
    val id: String,
    val title: String,
    val subtitle: String,
    val color: Color,
    val description: String
)

val availableRooms = listOf(
    RoomData("sala-3", "Sala 3", "Talleres", DigitalOrange, "Espacio dedicado a talleres y experiencias interactivas."),
    RoomData("sala-2", "Sala 2", "Videoarte", ElectricViolet, "Galería de proyecciones digitales y videoarte inmersivo."),
    RoomData("sala-principal", "Sala Principal", "Conferencias", NeonMagenta, "Auditorio principal para conferencias y shows en vivo."),
    RoomData("patio-central", "Patio Central", "Instalaciones", AcidLime, "Área abierta con esculturas cibernéticas e instalaciones al aire libre.")
)

@Composable
fun MapPinBadge(
    title: String,
    subtitle: String,
    pinColor: Color,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = if (isSelected) NeonMagenta else pinColor.copy(alpha = 0.7f)
    val backgroundColor = if (isSelected) DarkCharcoal else DarkCharcoal.copy(alpha = 0.9f)

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .glassmorphic(shape = RoundedCornerShape(16.dp), backgroundColor = backgroundColor)
            .border(if (isSelected) 2.dp else 1.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Canvas(modifier = Modifier.size(22.dp)) {
                val w = size.width
                val h = size.height
                val pinPath = Path().apply {
                    moveTo(w * 0.5f, h * 0.9f)
                    cubicTo(w * 0.15f, h * 0.6f, w * 0.10f, h * 0.35f, w * 0.5f, h * 0.15f)
                    cubicTo(w * 0.90f, h * 0.35f, w * 0.85f, h * 0.6f, w * 0.5f, h * 0.9f)
                    close()
                }
                drawPath(pinPath, color = pinColor)
                drawCircle(Color.White, radius = w * 0.12f, center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.4f))
            }

            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 13.sp),
                    fontWeight = FontWeight.Bold,
                    color = SoftWhite
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    color = MutedSilver
                )
            }
        }
    }
}

@Composable
fun VenueMapScreen(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel? = null,
    onBackClick: (() -> Unit)? = null
) {
    val selectedRoomId by viewModel?.selectedRoomId?.collectAsState() ?: remember { mutableStateOf(null) }
    var activeDetailRoom by remember { mutableStateOf<RoomData?>(null) }

    val activeRoom = availableRooms.find { it.id == selectedRoomId } ?: activeDetailRoom

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MidnightVoid)
    ) {
        if (activeRoom != null) {
            // Detailed View for Selected Room matching Right Screen in Mockup
            VenueRoomDetailView(
                room = activeRoom,
                onBack = {
                    activeDetailRoom = null
                    viewModel?.selectRoomOnMap(null)
                }
            )
        } else {
            // Main Map View matching Left Screen in Mockup
            VenueMapMainView(
                selectedRoomId = selectedRoomId,
                onRoomClick = { room ->
                    activeDetailRoom = room
                    viewModel?.selectRoomOnMap(room.id)
                },
                onBackClick = onBackClick
            )
        }
    }
}

@Composable
fun VenueMapMainView(
    selectedRoomId: String?,
    onRoomClick: (RoomData) -> Unit,
    onBackClick: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp)
            .padding(bottom = 110.dp)
    ) {
        // Header Row matching Left Mockup Image
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .clickable { onBackClick?.invoke() },
                    contentAlignment = Alignment.Center
                ) {
                    FilterBackIcon(color = SoftWhite)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Sede",
                    style = MaterialTheme.typography.displayMedium.copy(fontSize = 24.sp),
                    fontWeight = FontWeight.Bold,
                    color = SoftWhite
                )
            }

            // Options Menu Vector Icon "•••"
            Canvas(modifier = Modifier.size(20.dp)) {
                val w = size.width
                val h = size.height
                drawCircle(SoftWhite, radius = 2.dp.toPx(), center = androidx.compose.ui.geometry.Offset(w * 0.2f, h * 0.5f))
                drawCircle(SoftWhite, radius = 2.dp.toPx(), center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.5f))
                drawCircle(SoftWhite, radius = 2.dp.toPx(), center = androidx.compose.ui.geometry.Offset(w * 0.8f, h * 0.5f))
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Hacé clic en una sede o espacio del mapa para ver más detalles.",
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
            color = MutedSilver,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Dark Blueprint Map Canvas matching Left Mockup Image
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFF091024))
                .border(1.dp, CyberCyan.copy(alpha = 0.3f), RoundedCornerShape(24.dp))
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val gridColor = Color(0xFF13203D)
                val stroke = Stroke(width = 2.dp.toPx())

                // Grid lines
                val cols = 5
                val rows = 6
                for (i in 1 until cols) {
                    drawLine(gridColor, androidx.compose.ui.geometry.Offset(w * i / cols, 0f), androidx.compose.ui.geometry.Offset(w * i / cols, h))
                }
                for (i in 1 until rows) {
                    drawLine(gridColor, androidx.compose.ui.geometry.Offset(0f, h * i / rows), androidx.compose.ui.geometry.Offset(w, h * i / rows))
                }

                // Geometric Room Connector Lines & Blocks matching Mockup
                drawRect(DigitalOrange.copy(alpha = 0.3f), androidx.compose.ui.geometry.Offset(w * 0.15f, h * 0.25f), androidx.compose.ui.geometry.Size(w * 0.25f, h * 0.15f), style = stroke)
                drawRect(ElectricViolet.copy(alpha = 0.3f), androidx.compose.ui.geometry.Offset(w * 0.52f, h * 0.25f), androidx.compose.ui.geometry.Size(w * 0.25f, h * 0.15f), style = stroke)
                drawRect(NeonMagenta.copy(alpha = 0.3f), androidx.compose.ui.geometry.Offset(w * 0.15f, h * 0.52f), androidx.compose.ui.geometry.Size(w * 0.28f, h * 0.18f), style = stroke)
                drawRect(AcidLime.copy(alpha = 0.3f), androidx.compose.ui.geometry.Offset(w * 0.50f, h * 0.52f), androidx.compose.ui.geometry.Size(w * 0.32f, h * 0.18f), style = stroke)
            }

            // 1. Orange Pin: Sala 3 — Talleres
            MapPinBadge(
                title = "Sala 3",
                subtitle = "Talleres",
                pinColor = DigitalOrange,
                isSelected = selectedRoomId == "sala-3",
                onClick = { onRoomClick(availableRooms[0]) },
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 24.dp, top = 24.dp)
            )

            // 2. Purple Pin: Sala 2 — Videoarte
            MapPinBadge(
                title = "Sala 2",
                subtitle = "Videoarte",
                pinColor = ElectricViolet,
                isSelected = selectedRoomId == "sala-2",
                onClick = { onRoomClick(availableRooms[1]) },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(end = 20.dp, top = 60.dp)
            )

            // 3. Pink Pin: Sala Principal — Conferencias
            MapPinBadge(
                title = "Sala Principal",
                subtitle = "Conferencias",
                pinColor = NeonMagenta,
                isSelected = selectedRoomId == "sala-principal",
                onClick = { onRoomClick(availableRooms[2]) },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 16.dp, top = 20.dp)
            )

            // 4. Green Pin: Patio Central — Instalaciones
            MapPinBadge(
                title = "Patio Central",
                subtitle = "Instalaciones",
                pinColor = AcidLime,
                isSelected = selectedRoomId == "patio-central",
                onClick = { onRoomClick(availableRooms[3]) },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 24.dp, bottom = 28.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Bottom Venue Info Card matching Left Mockup Image
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(DeepSpace)
                .border(1.dp, MutedSilver.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(ElectricViolet, CyberCyan)
                            )
                        )
                        .border(1.dp, SoftWhite.copy(alpha = 0.3f), RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height
                        drawRect(
                            color = SoftWhite.copy(alpha = 0.8f),
                            topLeft = androidx.compose.ui.geometry.Offset(w * 0.2f, h * 0.2f),
                            size = androidx.compose.ui.geometry.Size(w * 0.6f, h * 0.6f),
                            style = Stroke(width = 1.8f.dp.toPx())
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Centro de Convenciones",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = SoftWhite
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Av. del Arte 123, Ciudad",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedSilver
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Leyenda de Zonas matching Left Mockup Image
        Text(
            text = "Leyenda de Zonas",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = CyberCyan
        )

        Spacer(modifier = Modifier.height(10.dp))

        val legendItems = listOf(
            Pair(NeonMagenta, "Escenario"),
            Pair(CyberCyan, "Espacios AV & Dome"),
            Pair(ElectricViolet, "Exposiciones & VR"),
            Pair(DigitalOrange, "Áreas de Descanso"),
            Pair(AcidLime, "Accesos y Salidas"),
            Pair(SoftWhite, "Sanitarios & Baños")
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            legendItems.chunked(2).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    row.forEach { (color, name) ->
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(color)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = name,
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedSilver
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Detailed Room View matching Right Screen in Mockup Image
 */
@Composable
fun VenueRoomDetailView(
    room: RoomData,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp)
            .padding(bottom = 110.dp)
    ) {
        // Header Row matching Right Mockup Image
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .clickable { onBack() },
                contentAlignment = Alignment.Center
            ) {
                FilterBackIcon(color = SoftWhite)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "${room.title} - ${room.subtitle}",
                style = MaterialTheme.typography.displayMedium.copy(fontSize = 22.sp),
                fontWeight = FontWeight.Bold,
                color = SoftWhite
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Room Header Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(DeepSpace)
                .border(1.dp, room.color.copy(alpha = 0.8f), RoundedCornerShape(20.dp))
                .padding(18.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Canvas(modifier = Modifier.size(36.dp)) {
                    val w = size.width
                    val h = size.height
                    val pinPath = Path().apply {
                        moveTo(w * 0.5f, h * 0.9f)
                        cubicTo(w * 0.15f, h * 0.6f, w * 0.10f, h * 0.35f, w * 0.5f, h * 0.15f)
                        cubicTo(w * 0.90f, h * 0.35f, w * 0.85f, h * 0.6f, w * 0.5f, h * 0.9f)
                        close()
                    }
                    drawPath(pinPath, color = room.color)
                    drawCircle(Color.White, radius = w * 0.12f, center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.4f))
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column {
                    Text(
                        text = room.title,
                        style = MaterialTheme.typography.titleLarge.copy(fontSize = 22.sp),
                        fontWeight = FontWeight.Bold,
                        color = SoftWhite
                    )
                    Text(
                        text = room.subtitle,
                        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 15.sp),
                        color = MutedSilver
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = room.description,
            style = MaterialTheme.typography.bodyLarge,
            color = MutedSilver,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Detailed Internal Room Blueprint Canvas matching Right Mockup
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFF091024))
                .border(1.5.dp, CyberCyan.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                .padding(16.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val stroke = Stroke(width = 2.dp.toPx())

                // Room Outer Boundary
                drawRoundRect(
                    color = room.color,
                    topLeft = androidx.compose.ui.geometry.Offset(w * 0.05f, h * 0.05f),
                    size = androidx.compose.ui.geometry.Size(w * 0.72f, h * 0.78f),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(12.dp.toPx(), 12.dp.toPx()),
                    style = stroke
                )

                // Internal Zones (Taller 1, Taller 2, Escenario Principal, Zona Creativa, Zona de Descanso)
                drawRoundRect(room.color.copy(alpha = 0.2f), androidx.compose.ui.geometry.Offset(w * 0.08f, h * 0.08f), androidx.compose.ui.geometry.Size(w * 0.32f, h * 0.22f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(8.dp.toPx(), 8.dp.toPx()), style = stroke)
                drawRoundRect(room.color.copy(alpha = 0.2f), androidx.compose.ui.geometry.Offset(w * 0.42f, h * 0.08f), androidx.compose.ui.geometry.Size(w * 0.32f, h * 0.22f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(8.dp.toPx(), 8.dp.toPx()), style = stroke)

                drawRoundRect(room.color.copy(alpha = 0.25f), androidx.compose.ui.geometry.Offset(w * 0.08f, h * 0.33f), androidx.compose.ui.geometry.Size(w * 0.32f, h * 0.32f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(8.dp.toPx(), 8.dp.toPx()), style = stroke)
                drawRoundRect(room.color.copy(alpha = 0.25f), androidx.compose.ui.geometry.Offset(w * 0.42f, h * 0.33f), androidx.compose.ui.geometry.Size(w * 0.32f, h * 0.32f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(8.dp.toPx(), 8.dp.toPx()), style = stroke)

                drawRoundRect(AcidLime.copy(alpha = 0.2f), androidx.compose.ui.geometry.Offset(w * 0.08f, h * 0.68f), androidx.compose.ui.geometry.Size(w * 0.66f, h * 0.12f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(8.dp.toPx(), 8.dp.toPx()), style = stroke)

                // Right Bathrooms Column
                drawRoundRect(CyberCyan.copy(alpha = 0.3f), androidx.compose.ui.geometry.Offset(w * 0.80f, h * 0.15f), androidx.compose.ui.geometry.Size(w * 0.15f, h * 0.25f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(8.dp.toPx(), 8.dp.toPx()), style = stroke)
                drawRoundRect(CyberCyan.copy(alpha = 0.3f), androidx.compose.ui.geometry.Offset(w * 0.80f, h * 0.43f), androidx.compose.ui.geometry.Size(w * 0.15f, h * 0.25f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(8.dp.toPx(), 8.dp.toPx()), style = stroke)
            }

            // Labels for Internal Zones
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(0.72f)
                        .height(80.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Taller 1", style = MaterialTheme.typography.bodySmall, color = SoftWhite, fontWeight = FontWeight.Bold)
                    Text(text = "Taller 2", style = MaterialTheme.typography.bodySmall, color = SoftWhite, fontWeight = FontWeight.Bold)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth(0.72f)
                        .height(100.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Escenario\nPrincipal", style = MaterialTheme.typography.bodySmall, color = SoftWhite, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    Text(text = "Zona\nCreativa", style = MaterialTheme.typography.bodySmall, color = SoftWhite, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.72f)
                        .height(40.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "Zona de Descanso", style = MaterialTheme.typography.bodySmall, color = SoftWhite, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.72f)
                        .clip(RoundedCornerShape(50))
                        .background(NeonMagenta)
                        .padding(vertical = 4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "Acceso / Salida", style = MaterialTheme.typography.labelSmall, color = SoftWhite, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Leyenda de Zonas positioned above Servicios disponibles matching Right Mockup Image
        Text(
            text = "Leyenda de Zonas",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = CyberCyan
        )

        Spacer(modifier = Modifier.height(10.dp))

        val legendItems = listOf(
            Pair(NeonMagenta, "Escenario"),
            Pair(CyberCyan, "Espacios AV & Dome"),
            Pair(ElectricViolet, "Exposiciones & VR"),
            Pair(DigitalOrange, "Áreas de Descanso"),
            Pair(AcidLime, "Accesos y Salidas"),
            Pair(SoftWhite, "Sanitarios & Baños")
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            legendItems.chunked(2).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    row.forEach { (color, name) ->
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(color)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = name,
                                style = MaterialTheme.typography.bodySmall,
                                color = MutedSilver
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Bottom Services Grid matching Right Mockup Image
        Text(
            text = "Servicios disponibles",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = CyberCyan
        )

        Spacer(modifier = Modifier.height(12.dp))

        val serviceItems = listOf(
            Pair("Escenario", NeonMagenta),
            Pair("Baños", CyberCyan),
            Pair("Accesos", ElectricViolet),
            Pair("Descanso", AcidLime),
            Pair("Talleres", DigitalOrange),
            Pair("Información", SoftWhite)
        )

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            serviceItems.chunked(3).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    row.forEach { (name, color) ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(DeepSpace)
                                .border(1.dp, color.copy(alpha = 0.4f), RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = name,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SoftWhite,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// ------------------- PREVIEWS -------------------

@Preview(name = "Venue Map Screen Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun VenueMapScreenPreview() {
    EventPulseTheme {
        VenueMapScreen()
    }
}
