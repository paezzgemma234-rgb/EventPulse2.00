package com.seminario2026.eventpulse.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seminario2026.eventpulse.data.EventRepositoryImpl
import com.seminario2026.eventpulse.model.DigitalTicket
import com.seminario2026.eventpulse.ui.MainViewModel
import com.seminario2026.eventpulse.ui.UiState
import com.seminario2026.eventpulse.ui.components.CyberCard
import com.seminario2026.eventpulse.ui.components.CyberErrorState
import com.seminario2026.eventpulse.ui.components.CyberLoadingState
import com.seminario2026.eventpulse.ui.components.NeonButton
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

@Composable
fun VectorQrCode(
    modifier: Modifier = Modifier,
    qrSize: Dp = 80.dp
) {
    Box(
        modifier = modifier
            .size(qrSize)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .padding(6.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cells = 7
            val cellSize = w / cells
            val darkColor = Color(0xFF090E20)

            fun drawFinder(x: Float, y: Float) {
                drawRect(
                    color = darkColor,
                    topLeft = androidx.compose.ui.geometry.Offset(x, y),
                    size = androidx.compose.ui.geometry.Size(cellSize * 2.2f, cellSize * 2.2f)
                )
                drawRect(
                    color = Color.White,
                    topLeft = androidx.compose.ui.geometry.Offset(x + cellSize * 0.4f, y + cellSize * 0.4f),
                    size = androidx.compose.ui.geometry.Size(cellSize * 1.4f, cellSize * 1.4f)
                )
                drawRect(
                    color = darkColor,
                    topLeft = androidx.compose.ui.geometry.Offset(x + cellSize * 0.7f, y + cellSize * 0.7f),
                    size = androidx.compose.ui.geometry.Size(cellSize * 0.8f, cellSize * 0.8f)
                )
            }

            drawFinder(0f, 0f)
            drawFinder(w - cellSize * 2.2f, 0f)
            drawFinder(0f, h - cellSize * 2.2f)

            val bitGrid = arrayOf(
                booleanArrayOf(false, false, false, true, false, false, false),
                booleanArrayOf(false, true, true, false, true, true, false),
                booleanArrayOf(true, false, false, true, false, false, true),
                booleanArrayOf(false, true, false, true, true, false, true),
                booleanArrayOf(true, true, false, false, false, true, false),
                booleanArrayOf(false, false, true, true, false, true, true),
                booleanArrayOf(false, true, false, true, true, false, false)
            )

            for (r in 0 until cells) {
                for (c in 0 until cells) {
                    if (bitGrid[r][c] && !(r < 3 && c < 3) && !(r < 3 && c > 3) && !(r > 3 && c < 3)) {
                        drawRect(
                            color = darkColor,
                            topLeft = androidx.compose.ui.geometry.Offset(c * cellSize, r * cellSize),
                            size = androidx.compose.ui.geometry.Size(cellSize * 0.85f, cellSize * 0.85f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SavedTicketsScreen(
    viewModel: MainViewModel,
    onEventClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    onBackClick: (() -> Unit)? = null
) {
    val savedTicketsUiState by viewModel.savedTicketsUiState.collectAsState()
    var activeTicketModal by remember { mutableStateOf<DigitalTicket?>(null) }
    var ticketToDelete by remember { mutableStateOf<DigitalTicket?>(null) }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MidnightVoid)
    ) {
        val isTabletOrWide = maxWidth >= 600.dp

        Column(modifier = Modifier.fillMaxSize()) {
            // Header Row matching Mis Pases Mockup Image
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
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
                        text = "Mis Pases",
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

            // Content Feed
            when (val state = savedTicketsUiState) {
                is UiState.Loading -> CyberLoadingState()
                is UiState.Error -> CyberErrorState(message = state.message, onRetry = state.onRetry)
                is UiState.Empty -> Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    EmptyStateCard(
                        title = "No tienes pases activos",
                        subtitle = state.message
                    )
                }

                is UiState.Success -> {
                    val savedTickets = state.data
                    if (isTabletOrWide) {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(bottom = 110.dp)
                        ) {
                            items(items = savedTickets, key = { it.ticketId }) { ticket ->
                                CyberPassCard(
                                    ticket = ticket,
                                    onClick = { activeTicketModal = ticket },
                                    onViewEvent = { onEventClick(ticket.eventId) },
                                    onDeletePass = { ticketToDelete = ticket },
                                    modifier = Modifier.animateItem()
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = 120.dp)
                        ) {
                            items(items = savedTickets, key = { it.ticketId }) { ticket ->
                                CyberPassCard(
                                    ticket = ticket,
                                    onClick = { activeTicketModal = ticket },
                                    onViewEvent = { onEventClick(ticket.eventId) },
                                    onDeletePass = { ticketToDelete = ticket },
                                    modifier = Modifier
                                        .animateItem()
                                        .padding(horizontal = 20.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Ticket Detail Modal
    if (activeTicketModal != null) {
        TicketDialog(
            ticket = activeTicketModal!!,
            onDismiss = { activeTicketModal = null }
        )
    }

    // Confirmation Dialog for Pass Deletion
    if (ticketToDelete != null) {
        AlertDialog(
            onDismissRequest = { ticketToDelete = null },
            containerColor = DeepSpace,
            shape = RoundedCornerShape(24.dp),
            title = {
                Text(
                    text = "¿Querés eliminar este pase?",
                    style = MaterialTheme.typography.titleLarge,
                    color = SoftWhite,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "El pase #${ticketToDelete!!.ticketId} para \"${ticketToDelete!!.eventTitle}\" será eliminado permanentemente de tu dispositivo.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedSilver
                )
            },
            confirmButton = {
                NeonButton(
                    text = "Eliminar",
                    onClick = {
                        val idToDelete = ticketToDelete!!.ticketId
                        ticketToDelete = null
                        viewModel.deleteTicket(idToDelete)
                    },
                    modifier = Modifier.height(40.dp),
                    gradientColors = listOf(NeonMagenta, DigitalOrange)
                )
            },
            dismissButton = {
                Box(
                    modifier = Modifier
                        .height(40.dp)
                        .clip(RoundedCornerShape(50))
                        .background(DarkCharcoal)
                        .border(1.dp, MutedSilver.copy(alpha = 0.4f), RoundedCornerShape(50))
                        .clickable { ticketToDelete = null }
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Cancelar",
                        style = MaterialTheme.typography.labelLarge,
                        color = SoftWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }
}

/**
 * CyberPass Card matching Mis Pases Mockup Image 100%
 */
@Composable
fun CyberPassCard(
    ticket: DigitalTicket,
    onClick: () -> Unit,
    onViewEvent: () -> Unit,
    modifier: Modifier = Modifier,
    onDeletePass: (() -> Unit)? = null
) {
    val cardShape = RoundedCornerShape(24.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .background(Color(0xFF0D1226))
            .border(
                width = 1.5.dp,
                brush = Brush.horizontalGradient(
                    listOf(NeonMagenta, CyberCyan, ElectricViolet)
                ),
                shape = cardShape
            )
            .clickable { onClick() }
            .padding(18.dp)
    ) {
        Column {
            // Header Row Inside Card
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "EVENT",
                        style = MaterialTheme.typography.titleMedium,
                        color = SoftWhite,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "PULSE",
                        style = MaterialTheme.typography.titleMedium,
                        color = ElectricViolet,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(NeonMagenta)
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "ACTIVO",
                            style = MaterialTheme.typography.labelSmall,
                            color = SoftWhite,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (onDeletePass != null) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(DarkCharcoal)
                                .border(1.dp, NeonMagenta.copy(alpha = 0.5f), CircleShape)
                                .clickable { onDeletePass() },
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.size(14.dp)) {
                                val w = size.width
                                val h = size.height
                                drawLine(NeonMagenta, androidx.compose.ui.geometry.Offset(w * 0.2f, h * 0.25f), androidx.compose.ui.geometry.Offset(w * 0.8f, h * 0.25f), strokeWidth = 1.5.dp.toPx())
                                drawLine(NeonMagenta, androidx.compose.ui.geometry.Offset(w * 0.4f, h * 0.15f), androidx.compose.ui.geometry.Offset(w * 0.6f, h * 0.15f), strokeWidth = 1.5.dp.toPx())
                                drawLine(NeonMagenta, androidx.compose.ui.geometry.Offset(w * 0.28f, h * 0.25f), androidx.compose.ui.geometry.Offset(w * 0.32f, h * 0.85f), strokeWidth = 1.5.dp.toPx())
                                drawLine(NeonMagenta, androidx.compose.ui.geometry.Offset(w * 0.72f, h * 0.25f), androidx.compose.ui.geometry.Offset(w * 0.68f, h * 0.85f), strokeWidth = 1.5.dp.toPx())
                                drawLine(NeonMagenta, androidx.compose.ui.geometry.Offset(w * 0.32f, h * 0.85f), androidx.compose.ui.geometry.Offset(w * 0.68f, h * 0.85f), strokeWidth = 1.5.dp.toPx())
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Event Title & Location
            Text(
                text = ticket.eventTitle,
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp),
                fontWeight = FontWeight.Bold,
                color = SoftWhite
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = ticket.location,
                style = MaterialTheme.typography.bodyMedium,
                color = MutedSilver
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Date, Time, Pass ID & QR Code Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    // Date Row with Vector Calendar Icon
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Canvas(modifier = Modifier.size(16.dp)) {
                            val w = size.width
                            val h = size.height
                            val stroke = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.5f.dp.toPx())
                            drawRoundRect(
                                color = SoftWhite,
                                topLeft = androidx.compose.ui.geometry.Offset(0f, h * 0.2f),
                                size = androidx.compose.ui.geometry.Size(w, h * 0.8f),
                                cornerRadius = androidx.compose.ui.geometry.CornerRadius(2.dp.toPx(), 2.dp.toPx()),
                                style = stroke
                            )
                            drawLine(SoftWhite, androidx.compose.ui.geometry.Offset(w * 0.25f, 0f), androidx.compose.ui.geometry.Offset(w * 0.25f, h * 0.3f), strokeWidth = 1.5f.dp.toPx())
                            drawLine(SoftWhite, androidx.compose.ui.geometry.Offset(w * 0.75f, 0f), androidx.compose.ui.geometry.Offset(w * 0.75f, h * 0.3f), strokeWidth = 1.5f.dp.toPx())
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = ticket.date,
                            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                            color = SoftWhite,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Time Row with Vector Clock Icon
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Canvas(modifier = Modifier.size(16.dp)) {
                            val w = size.width
                            val h = size.height
                            val stroke = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.5f.dp.toPx())
                            drawCircle(SoftWhite, radius = w * 0.45f, style = stroke)
                            drawLine(SoftWhite, androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.5f), androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.25f), strokeWidth = 1.5f.dp.toPx())
                            drawLine(SoftWhite, androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.5f), androidx.compose.ui.geometry.Offset(w * 0.72f, h * 0.5f), strokeWidth = 1.5f.dp.toPx())
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "18:00 – 02:00",
                            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                            color = MutedSilver
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "#${ticket.ticketId}",
                        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                        color = CyberCyan,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Real Vector QR Code matching Mis Pases Mockup Image
                VectorQrCode(qrSize = 80.dp)
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Bottom Information Box with "Ver detalle" button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(DeepSpace)
                    .padding(14.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Vector Shield Security Icon
                        Canvas(modifier = Modifier.size(20.dp)) {
                            val w = size.width
                            val h = size.height
                            val stroke = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.8f.dp.toPx())
                            val shieldPath = Path().apply {
                                moveTo(w * 0.5f, h * 0.15f)
                                lineTo(w * 0.85f, h * 0.28f)
                                lineTo(w * 0.85f, h * 0.58f)
                                cubicTo(w * 0.85f, h * 0.82f, w * 0.5f, h * 0.92f, w * 0.5f, h * 0.92f)
                                cubicTo(w * 0.5f, h * 0.92f, w * 0.15f, h * 0.82f, w * 0.15f, h * 0.58f)
                                lineTo(w * 0.15f, h * 0.28f)
                                close()
                            }
                            drawPath(shieldPath, color = ElectricViolet, style = stroke)
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = "Tus pases están guardados\nen tu dispositivo.",
                            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                            color = SoftWhite,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.6f)
                            .height(36.dp)
                            .clip(RoundedCornerShape(50))
                            .background(DarkCharcoal)
                            .border(1.dp, ElectricViolet.copy(alpha = 0.8f), RoundedCornerShape(50))
                            .clickable { onViewEvent() },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Ver detalle",
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                            color = SoftWhite,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyStateCard(title: String, subtitle: String) {
    CyberCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = SoftWhite
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MutedSilver,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

// ------------------- PREVIEWS -------------------

@Preview(name = "Saved Tickets Screen Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun SavedTicketsScreenPreview() {
    EventPulseTheme {
        val viewModel = remember { MainViewModel(EventRepositoryImpl()) }
        SavedTicketsScreen(viewModel = viewModel, onEventClick = {})
    }
}

@Preview(name = "Cyber Pass Card Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun CyberPassCardPreview() {
    EventPulseTheme {
        val sampleTicket = DigitalTicket(
            ticketId = "EP2026-0427",
            eventId = "mutek-2026",
            eventTitle = "MUTEK CyberPulse 2026",
            date = "28 – 30 OCT",
            location = "Centro de Arte Sonoro & Dome 360°, CABA",
            accessZone = "VIP FULLDOME ACCESS",
            qrCodeSeed = "PREVIEW_TOKEN"
        )
        Box(modifier = Modifier.padding(16.dp)) {
            CyberPassCard(ticket = sampleTicket, onClick = {}, onViewEvent = {})
        }
    }
}

@Preview(name = "Empty State Card Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun EmptyStateCardPreview() {
    EventPulseTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            EmptyStateCard(
                title = "No tienes pases activos",
                subtitle = "Explora los festivales e instalaciones para conseguir tu acceso CyberPass."
            )
        }
    }
}
