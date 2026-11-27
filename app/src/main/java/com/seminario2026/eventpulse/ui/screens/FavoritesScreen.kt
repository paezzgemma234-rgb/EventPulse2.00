package com.seminario2026.eventpulse.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.seminario2026.eventpulse.ui.components.StageThumbnailImage
import com.seminario2026.eventpulse.ui.components.VectorHeartIcon
import com.seminario2026.eventpulse.ui.theme.EventPulseTheme
import com.seminario2026.eventpulse.ui.theme.MidnightVoid
import com.seminario2026.eventpulse.ui.theme.MutedSilver
import com.seminario2026.eventpulse.ui.theme.SoftWhite

@Composable
fun FavoriteItemRow(
    event: DigitalEvent,
    onEventClick: () -> Unit,
    onFavoriteToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onEventClick() }
            .padding(horizontal = 20.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left Thumbnail Image
            StageThumbnailImage(event = event, modifier = Modifier.size(68.dp))

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = event.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp),
                    fontWeight = FontWeight.Bold,
                    color = SoftWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${event.category.title} • ${event.date}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedSilver,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Pink Vector Heart Icon
            VectorHeartIcon(
                isFavorite = true,
                onClick = onFavoriteToggle
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Subtle Divider Line matching reference mockup
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(MutedSilver.copy(alpha = 0.15f))
        )
    }
}

@Composable
fun FavoritesScreen(
    viewModel: MainViewModel,
    onEventClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val favoriteEventsUiState by viewModel.favoriteEventsUiState.collectAsState()

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MidnightVoid)
    ) {
        val isTabletOrWide = maxWidth >= 600.dp

        Column(modifier = Modifier.fillMaxSize()) {
            // Header Row matching Favorites Mockup Image
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Favoritos",
                    style = MaterialTheme.typography.displayMedium.copy(fontSize = 24.sp),
                    fontWeight = FontWeight.Bold,
                    color = SoftWhite
                )

                // Vector Options Menu Icon "•••"
                Canvas(modifier = Modifier.size(20.dp)) {
                    val w = size.width
                    val h = size.height
                    drawCircle(SoftWhite, radius = 2.dp.toPx(), center = androidx.compose.ui.geometry.Offset(w * 0.2f, h * 0.5f))
                    drawCircle(SoftWhite, radius = 2.dp.toPx(), center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.5f))
                    drawCircle(SoftWhite, radius = 2.dp.toPx(), center = androidx.compose.ui.geometry.Offset(w * 0.8f, h * 0.5f))
                }
            }

            when (val state = favoriteEventsUiState) {
                is UiState.Loading -> CyberLoadingState()
                is UiState.Error -> CyberErrorState(message = state.message, onRetry = state.onRetry)
                is UiState.Empty -> Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    EmptyStateCard(
                        title = "No hay eventos favoritos",
                        subtitle = "Toca el corazón en cualquier festival para guardarlo en tu lista personal."
                    )
                }

                is UiState.Success -> {
                    val favoriteEvents = state.data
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
                            items(items = favoriteEvents, key = { it.id }) { event ->
                                FavoriteItemRow(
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
                            items(items = favoriteEvents, key = { it.id }) { event ->
                                FavoriteItemRow(
                                    event = event,
                                    onEventClick = { onEventClick(event.id) },
                                    onFavoriteToggle = { viewModel.toggleFavorite(event.id) },
                                    modifier = Modifier.animateItem()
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

@Preview(name = "Favorites Screen Preview", showBackground = true, backgroundColor = 0xFF080B18)
@Composable
fun FavoritesScreenPreview() {
    EventPulseTheme {
        val viewModel = remember { MainViewModel(EventRepositoryImpl()) }
        FavoritesScreen(viewModel = viewModel, onEventClick = {})
    }
}
