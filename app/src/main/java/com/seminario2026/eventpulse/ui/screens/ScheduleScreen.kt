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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.seminario2026.eventpulse.data.EventRepositoryImpl
import com.seminario2026.eventpulse.model.DigitalEvent
import com.seminario2026.eventpulse.model.StageSchedule
import com.seminario2026.eventpulse.ui.MainViewModel
import com.seminario2026.eventpulse.ui.components.GlassChip
import com.seminario2026.eventpulse.ui.theme.AcidLime
import com.seminario2026.eventpulse.ui.theme.CyberCyan
import com.seminario2026.eventpulse.ui.theme.DeepSpace
import com.seminario2026.eventpulse.ui.theme.ElectricViolet
import com.seminario2026.eventpulse.ui.theme.EventPulseTheme
import com.seminario2026.eventpulse.ui.theme.MidnightVoid
import com.seminario2026.eventpulse.ui.theme.MutedSilver
import com.seminario2026.eventpulse.ui.theme.NeonMagenta
import com.seminario2026.eventpulse.ui.theme.SoftWhite
import com.seminario2026.eventpulse.ui.theme.glassmorphic

data class StageItemWithEvent(
    val stage: StageSchedule,
    val event: DigitalEvent
)

@Composable
fun ScheduleScreen(
    viewModel: MainViewModel,
    onEventClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val events by viewModel.allEvents.collectAsState()
    val selectedScheduleDate by viewModel.selectedScheduleDate.collectAsState()
    var selectedStageFilter by remember { mutableStateOf("TODOS") }

    val allStageItems = events.flatMap { event ->
        event.stages.map { stage -> StageItemWithEvent(stage, event) }
    }

    // 1. Filter by Selected Date/Day
    val dateFilteredItems = if (selectedScheduleDate == "TODAS") {
        allStageItems
    } else {
        allStageItems.filter { it.event.date.equals(selectedScheduleDate, ignoreCase = true) }
    }

    // 2. Dynamic Available Stage Names
    val availableStageNames = listOf("TODOS") + dateFilteredItems.map { it.stage.stageName }.distinct()

    // 3. Filter by Selected Stage
    val stageFilteredItems = if (selectedStageFilter == "TODOS" || !availableStageNames.contains(selectedStageFilter)) {
        dateFilteredItems
    } else {
        dateFilteredItems.filter { it.stage.stageName.equals(selectedStageFilter, ignoreCase = true) }
    }

    // 4. Chronological Sort by Time Slot
    val filteredStageItems = stageFilteredItems.sortedBy { item ->
        val startTimeStr = item.stage.timeSlot.split("-").firstOrNull()?.trim() ?: "00:00"
        val parts = startTimeStr.split(":")
        val hours = parts.firstOrNull()?.toIntOrNull() ?: 0
        val minutes = parts.getOrNull(1)?.toIntOrNull() ?: 0
        hours * 60 + minutes
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MidnightVoid)
    ) {
        val isTabletOrWide = maxWidth >= 600.dp

        Column(modifier = Modifier.fillMaxSize()) {
            // Header Section matching Screen 3 in Reference Mockups
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Text(
                    text = "Cronograma",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    color = SoftWhite
                )
            }

            // Calendar Days Selector Row
            val dayCardsData = listOf(
                Triple("Jue", "23", "Oct"),
                Triple("Vie", "24", "Oct"),
                Triple("Sáb", "25", "Oct"),
                Triple("Dom", "26", "Oct")
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 4.dp, bottom = 6.dp)
            ) {
                item {
                    GlassChip(
                        text = "TODAS",
                        isSelected = selectedScheduleDate == "TODAS",
                        onClick = { viewModel.onScheduleDateSelected("TODAS") },
                        accentColor = NeonMagenta
                    )
                }
                items(items = dayCardsData, key = { it.second }) { (dayName, dayNum, month) ->
                    val fullDateStr = "$dayNum $month"
                    ScheduleDayCard(
                        dayName = dayName,
                        dayNumber = dayNum,
                        month = month,
                        isSelected = selectedScheduleDate.contains(dayNum),
                        onClick = { viewModel.onScheduleDateSelected(fullDateStr) }
                    )
                }
            }

            // Stage Filter Chips Row
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 2.dp, bottom = 6.dp)
            ) {
                items(items = availableStageNames, key = { it }) { stageName ->
                    GlassChip(
                        text = stageName,
                        isSelected = selectedStageFilter == stageName,
                        onClick = { selectedStageFilter = stageName },
                        accentColor = ElectricViolet
                    )
                }
            }

            // Content Feed
            if (filteredStageItems.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    EmptyStateCard(
                        title = "Sin programaciones activas",
                        subtitle = "No hay horarios registrados para el escenario seleccionado."
                    )
                }
            } else {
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
                        items(items = filteredStageItems, key = { "${it.event.id}_${it.stage.id}" }) { item ->
                            StageCard(
                                item = item,
                                onEventClick = onEventClick,
                                onFavoriteToggle = { viewModel.toggleFavorite(item.event.id) },
                                modifier = Modifier.animateItem()
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 120.dp)
                    ) {
                        items(items = filteredStageItems, key = { "${it.event.id}_${it.stage.id}" }) { item ->
                            StageCard(
                                item = item,
                                onEventClick = onEventClick,
                                onFavoriteToggle = { viewModel.toggleFavorite(item.event.id) },
                                modifier = Modifier
                                    .animateItem()
                                    .padding(horizontal = 20.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ScheduleDayCard(
    dayName: String,
    dayNumber: String,
    month: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(20.dp)
    val background = if (isSelected) NeonMagenta else DeepSpace.copy(alpha = 0.8f)
    val borderColor = if (isSelected) NeonMagenta else MutedSilver.copy(alpha = 0.3f)

    Box(
        modifier = modifier
            .width(60.dp)
            .height(80.dp)
            .clip(shape)
            .background(background)
            .border(1.dp, borderColor, shape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = dayName,
                style = MaterialTheme.typography.labelSmall,
                color = if (isSelected) SoftWhite else MutedSilver
            )
            Text(
                text = dayNumber,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                color = SoftWhite
            )
            Text(
                text = month,
                style = MaterialTheme.typography.labelSmall,
                color = if (isSelected) SoftWhite else MutedSilver
            )
        }
    }
}

@Composable
fun VectorHeartIcon(
    isFavorite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .clickable { onClick() }
            .padding(4.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(20.dp)) {
            val path = Path().apply {
                val w = size.width
                val h = size.height
                moveTo(w * 0.5f, h * 0.82f)
                cubicTo(w * 0.1f, h * 0.55f, w * 0.05f, h * 0.22f, w * 0.28f, h * 0.14f)
                cubicTo(w * 0.42f, h * 0.08f, w * 0.5f, h * 0.25f, w * 0.5f, h * 0.25f)
                cubicTo(w * 0.5f, h * 0.25f, w * 0.58f, h * 0.08f, w * 0.72f, h * 0.14f)
                cubicTo(w * 0.95f, h * 0.22f, w * 0.9f, h * 0.55f, w * 0.5f, h * 0.82f)
                close()
            }
            if (isFavorite) {
                drawPath(path = path, color = NeonMagenta)
            } else {
                drawPath(path = path, color = MutedSilver, style = Stroke(width = 1.8f.dp.toPx()))
            }
        }
    }
}

@Composable
fun StageThumbnailImage(
    event: DigitalEvent,
    modifier: Modifier = Modifier
) {
    val gradientColors = when (event.category) {
        com.seminario2026.eventpulse.model.Category.ELECTRONIC -> listOf(ElectricViolet, CyberCyan)
        com.seminario2026.eventpulse.model.Category.IMMERSIVE -> listOf(NeonMagenta, ElectricViolet)
        com.seminario2026.eventpulse.model.Category.GENERATIVE -> listOf(CyberCyan, AcidLime)
        else -> listOf(NeonMagenta, CyberCyan)
    }

    Box(
        modifier = modifier
            .size(56.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Brush.linearGradient(gradientColors))
            .border(1.dp, SoftWhite.copy(alpha = 0.2f), RoundedCornerShape(14.dp)),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(SoftWhite.copy(alpha = 0.6f), Color.Transparent),
                    center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.5f),
                    radius = w * 0.45f
                )
            )
            drawCircle(
                color = SoftWhite.copy(alpha = 0.9f),
                radius = w * 0.12f,
                center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.5f)
            )
        }
    }
}

@Composable
fun StageCard(
    item: StageItemWithEvent,
    onEventClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    onFavoriteToggle: (() -> Unit)? = null
) {
    val stage = item.stage
    val event = item.event

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .glassmorphic(shape = RoundedCornerShape(20.dp))
            .clickable { onEventClick(event.id) }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StageThumbnailImage(event = event)

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stage.timeSlot,
                        style = MaterialTheme.typography.labelMedium,
                        color = MutedSilver,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        softWrap = false
                    )

                    if (onFavoriteToggle != null) {
                        VectorHeartIcon(
                            isFavorite = event.isFavorite,
                            onClick = onFavoriteToggle
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = stage.artistName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = SoftWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "${stage.stageName} • ${event.category.title}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedSilver,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

// ------------------- PREVIEWS -------------------

@Preview(name = "Schedule Screen Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun ScheduleScreenPreview() {
    EventPulseTheme {
        val viewModel = remember { MainViewModel(EventRepositoryImpl()) }
        ScheduleScreen(viewModel = viewModel, onEventClick = {})
    }
}

@Preview(name = "Stage Card Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun StageCardPreview() {
    EventPulseTheme {
        val sampleEvent = EventRepositoryImpl().getEventById("mutek-2026")
        if (sampleEvent != null && sampleEvent.stages.isNotEmpty()) {
            Box(modifier = Modifier.padding(16.dp)) {
                StageCard(
                    item = StageItemWithEvent(sampleEvent.stages[0], sampleEvent),
                    onEventClick = {}
                )
            }
        }
    }
}

@Preview(name = "Schedule Empty State Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun ScheduleEmptyStatePreview() {
    EventPulseTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            EmptyStateCard(
                title = "Sin programaciones activas",
                subtitle = "No hay horarios registrados para el escenario seleccionado."
            )
        }
    }
}
