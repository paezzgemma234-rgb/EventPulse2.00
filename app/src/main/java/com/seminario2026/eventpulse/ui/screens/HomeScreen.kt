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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seminario2026.eventpulse.data.EventRepositoryImpl
import com.seminario2026.eventpulse.model.DigitalEvent
import com.seminario2026.eventpulse.ui.MainViewModel
import com.seminario2026.eventpulse.ui.UiState
import com.seminario2026.eventpulse.ui.components.CyberErrorState
import com.seminario2026.eventpulse.ui.components.CyberLoadingState
import com.seminario2026.eventpulse.ui.components.CyberSearchBar
import com.seminario2026.eventpulse.ui.components.EventPulseLogoHeader
import com.seminario2026.eventpulse.ui.components.GlassChip
import com.seminario2026.eventpulse.ui.components.StageThumbnailImage
import com.seminario2026.eventpulse.ui.components.VectorHeartIcon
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

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onEventClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    onNavigateToProfile: (() -> Unit)? = null
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val homeUiState by viewModel.homeUiState.collectAsState()
    val featuredEvents by viewModel.featuredEvents.collectAsState()
    var showFilterModal by remember { mutableStateOf(false) }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MidnightVoid)
    ) {
        val isTabletOrWide = maxWidth >= 600.dp

        Column(modifier = Modifier.fillMaxSize()) {
            // Header Section matching Home Mockup Image 100%
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    EventPulseLogoHeader(symbolSize = 32.dp, fontSize = 22f)

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Vector Search Button 🔍
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .clickable { showFilterModal = true },
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.size(20.dp)) {
                                val w = size.width
                                val h = size.height
                                val stroke = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.dp.toPx())
                                drawCircle(
                                    color = SoftWhite,
                                    radius = w * 0.32f,
                                    center = androidx.compose.ui.geometry.Offset(w * 0.4f, h * 0.4f),
                                    style = stroke
                                )
                                drawLine(
                                    color = SoftWhite,
                                    start = androidx.compose.ui.geometry.Offset(w * 0.62f, h * 0.62f),
                                    end = androidx.compose.ui.geometry.Offset(w * 0.88f, h * 0.88f),
                                    strokeWidth = 2.dp.toPx()
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        // Circular User Profile Button (Replaces Notification Bell)
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(DarkCharcoal)
                                .border(1.5.dp, NeonMagenta, CircleShape)
                                .clickable { onNavigateToProfile?.invoke() },
                            contentAlignment = Alignment.Center
                        ) {
                            com.seminario2026.eventpulse.ui.components.VectorPersonIcon(
                                iconSize = 20.dp,
                                color = SoftWhite
                            )
                        }
                    }
                }

                if (searchQuery.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    CyberSearchBar(
                        query = searchQuery,
                        onQueryChange = { viewModel.onSearchQueryChanged(it) }
                    )
                }
            }

            // Content Feed
            when (val state = homeUiState) {
                is UiState.Loading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        CyberLoadingState()
                    }
                }

                is UiState.Error -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        CyberErrorState(
                            message = state.message,
                            onRetry = state.onRetry
                        )
                    }
                }

                is UiState.Empty -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        EmptyStateCard(
                            title = "Sin experiencias encontradas",
                            subtitle = state.message
                        )
                    }
                }

                is UiState.Success -> {
                    val events = state.data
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
                            items(items = events, key = { it.id }) { event ->
                                EventFeedCard(
                                    event = event,
                                    onEventClick = { onEventClick(event.id) },
                                    onFavoriteToggle = { viewModel.toggleFavorite(event.id) },
                                    modifier = Modifier.animateItem()
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = 120.dp)
                        ) {
                            // 1. Hero Main Festival Banner matching reference mockup 1 & 2
                            item {
                                Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                                    HeroFestivalBanner(
                                        title = "Festival de\nArte Digital 2025",
                                        subtitle = "Tecnología, creatividad\ny nuevas formas de ver el arte.",
                                        dateAndVenue = "12 - 15 de Junio • Centro de Convenciones",
                                        onClick = {
                                            if (events.isNotEmpty()) onEventClick(events[0].id)
                                        }
                                    )
                                }
                            }

                            // 2. Section "Categorías" Header + Chips
                            item {
                                Column(modifier = Modifier.padding(top = 14.dp, bottom = 6.dp)) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 20.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Categorías",
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = SoftWhite
                                        )

                                        Text(
                                            text = "Ver todas →",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = CyberCyan,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.clickable { showFilterModal = true }
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(10.dp))

                                    LazyRow(
                                        contentPadding = PaddingValues(horizontal = 20.dp),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        items(items = viewModel.categories, key = { it.id }) { category ->
                                            val chipColor = when (category.id) {
                                                "immersive" -> DigitalOrange
                                                "electronic" -> CyberCyan
                                                "generative" -> AcidLime
                                                "av_live" -> ElectricViolet
                                                else -> NeonMagenta
                                            }
                                            GlassChip(
                                                text = category.title,
                                                isSelected = selectedCategory.id == category.id,
                                                onClick = { viewModel.onCategorySelected(category) },
                                                accentColor = chipColor
                                            )
                                        }
                                    }
                                }
                            }

                            // 3. Section "Próximos eventos" Header
                            item {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 20.dp, vertical = 10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Próximos eventos",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = SoftWhite
                                    )

                                    Text(
                                        text = "Ver todos",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = CyberCyan,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.clickable { }
                                    )
                                }
                            }

                            // 4. Feed List
                            items(items = events, key = { it.id }) { event ->
                                EventFeedCard(
                                    event = event,
                                    onEventClick = { onEventClick(event.id) },
                                    onFavoriteToggle = { viewModel.toggleFavorite(event.id) },
                                    modifier = Modifier
                                        .animateItem()
                                        .padding(horizontal = 20.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showFilterModal) {
        FilterModalDialog(
            viewModel = viewModel,
            onDismiss = { showFilterModal = false }
        )
    }
}

/**
 * Main Hero Festival Banner matching Home Mockup Image 100%
 */
@Composable
fun HeroFestivalBanner(
    title: String,
    subtitle: String,
    dateAndVenue: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(20.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(shape)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(DeepSpace, ElectricViolet.copy(alpha = 0.85f), Color(0xFF16082F))
                )
            )
            .clickable { onClick() }
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.displayMedium.copy(fontSize = 22.sp, lineHeight = 26.sp),
                    fontWeight = FontWeight.Bold,
                    color = SoftWhite
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 12.sp, lineHeight = 16.sp),
                    color = MutedSilver
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Canvas(modifier = Modifier.size(16.dp)) {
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

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = dateAndVenue,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    color = SoftWhite,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

/**
 * Event Feed Card matching Home Mockup Image 100%
 */
@Composable
fun EventFeedCard(
    event: DigitalEvent,
    onEventClick: () -> Unit,
    onFavoriteToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cardShape = RoundedCornerShape(20.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(cardShape)
            .glassmorphic(shape = cardShape, backgroundColor = DarkCharcoal.copy(alpha = 0.8f))
            .clickable { onEventClick() }
            .padding(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left Thumbnail Image
            StageThumbnailImage(event = event, modifier = Modifier.size(72.dp))

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = event.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = SoftWhite,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    VectorHeartIcon(
                        isFavorite = event.isFavorite,
                        onClick = onFavoriteToggle
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "${event.category.title}  |  ${if (event.isLive) "EN VIVO" else "IA"}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedSilver,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = event.date,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSilver,
                    maxLines = 1
                )
            }
        }
    }
}

// ------------------- PREVIEWS -------------------

@Preview(name = "Home Screen Phone Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun HomeScreenPreview() {
    EventPulseTheme {
        val viewModel = androidx.compose.runtime.remember { MainViewModel(EventRepositoryImpl()) }
        HomeScreen(
            viewModel = viewModel,
            onEventClick = {}
        )
    }
}

@Preview(name = "Hero Festival Banner Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun HeroFestivalBannerPreview() {
    EventPulseTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            HeroFestivalBanner(
                title = "Festival de\nArte Digital 2025",
                subtitle = "Tecnología, creatividad\ny nuevas formas de ver el arte.",
                dateAndVenue = "12 - 15 de Junio • Centro de Convenciones",
                onClick = {}
            )
        }
    }
}

@Preview(name = "Event Feed Card Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun EventFeedCardPreview() {
    EventPulseTheme {
        val sampleEvent = EventRepositoryImpl().getEventById("mutek-2026")
        if (sampleEvent != null) {
            Box(modifier = Modifier.padding(16.dp)) {
                EventFeedCard(event = sampleEvent, onEventClick = {}, onFavoriteToggle = {})
            }
        }
    }
}
