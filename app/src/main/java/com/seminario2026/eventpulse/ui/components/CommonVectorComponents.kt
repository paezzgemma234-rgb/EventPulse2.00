package com.seminario2026.eventpulse.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.seminario2026.eventpulse.model.Category
import com.seminario2026.eventpulse.model.DigitalEvent
import com.seminario2026.eventpulse.ui.theme.AcidLime
import com.seminario2026.eventpulse.ui.theme.CyberCyan
import com.seminario2026.eventpulse.ui.theme.ElectricViolet
import com.seminario2026.eventpulse.ui.theme.MutedSilver
import com.seminario2026.eventpulse.ui.theme.NeonMagenta
import com.seminario2026.eventpulse.ui.theme.SoftWhite

/**
 * Crisp vector heart icon (filled pink in active state, outline in inactive state). Zero emojis!
 */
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

/**
 * Square thumbnail image for events and stage acts matching reference mockups. Zero emojis!
 */
@Composable
fun StageThumbnailImage(
    event: DigitalEvent,
    modifier: Modifier = Modifier
) {
    val gradientColors = when (event.category) {
        Category.ELECTRONIC -> listOf(ElectricViolet, CyberCyan)
        Category.IMMERSIVE -> listOf(NeonMagenta, ElectricViolet)
        Category.GENERATIVE -> listOf(CyberCyan, AcidLime)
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
