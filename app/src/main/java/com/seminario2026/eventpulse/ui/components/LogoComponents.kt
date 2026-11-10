package com.seminario2026.eventpulse.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seminario2026.eventpulse.ui.theme.EventPulseTheme
import com.seminario2026.eventpulse.ui.theme.LogoCyan
import com.seminario2026.eventpulse.ui.theme.LogoDarkBackground
import com.seminario2026.eventpulse.ui.theme.LogoElectricBlue
import com.seminario2026.eventpulse.ui.theme.LogoPink
import com.seminario2026.eventpulse.ui.theme.LogoViolet
import com.seminario2026.eventpulse.ui.theme.SoftWhite

/**
 * Gradient brush for official EventPulse logo (Pink -> Violet -> Electric Blue -> Cyan)
 */
val LogoGradientColors = listOf(LogoPink, LogoViolet, LogoElectricBlue, LogoCyan)

/**
 * EventPulse Symbol: Geometric 'E' with integrated ECG heartbeat pulse line.
 */
@Composable
fun EventPulseLogoSymbol(
    modifier: Modifier = Modifier,
    glowEffect: Boolean = false
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val strokeWidthPx = w * 0.095f

        val brush = Brush.horizontalGradient(
            colors = LogoGradientColors,
            startX = 0f,
            endX = w
        )

        val strokeStyle = Stroke(
            width = strokeWidthPx,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )

        // Top Arm & Spine of 'E'
        val topPath = Path().apply {
            moveTo(w * 0.85f, h * 0.18f)
            lineTo(w * 0.46f, h * 0.18f)
            cubicTo(
                w * 0.34f, h * 0.18f,
                w * 0.32f, h * 0.28f,
                w * 0.32f, h * 0.42f
            )
        }

        // Bottom Arm & Spine of 'E'
        val bottomPath = Path().apply {
            moveTo(w * 0.32f, h * 0.58f)
            cubicTo(
                w * 0.32f, h * 0.72f,
                w * 0.34f, h * 0.82f,
                w * 0.46f, h * 0.82f
            )
            lineTo(w * 0.85f, h * 0.82f)
        }

        // Middle Heartbeat / ECG Pulse Line (sharp peak and valley for distinct frequency view)
        val pulsePath = Path().apply {
            moveTo(w * 0.12f, h * 0.50f)
            lineTo(w * 0.32f, h * 0.50f)
            lineTo(w * 0.46f, h * 0.20f)
            lineTo(w * 0.60f, h * 0.78f)
            lineTo(w * 0.68f, h * 0.50f)
            lineTo(w * 0.85f, h * 0.50f)
        }

        if (glowEffect) {
            val glowStyle = Stroke(
                width = strokeWidthPx * 1.8f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
            drawPath(path = topPath, brush = brush, alpha = 0.3f, style = glowStyle)
            drawPath(path = bottomPath, brush = brush, alpha = 0.3f, style = glowStyle)
        }

        // Draw 'E' arms
        drawPath(path = topPath, brush = brush, style = strokeStyle)
        drawPath(path = bottomPath, brush = brush, style = strokeStyle)

        // Draw distinct highlighted Heartbeat ECG Frequency line
        val pulseGlowStyle = Stroke(
            width = strokeWidthPx * 1.6f,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )
        drawPath(
            path = pulsePath,
            brush = Brush.horizontalGradient(listOf(LogoPink, LogoCyan)),
            alpha = 0.55f,
            style = pulseGlowStyle
        )
        drawPath(path = pulsePath, brush = brush, style = strokeStyle)
    }
}

/**
 * VERSION A: LOGO PRINCIPAL
 * Symbol on left + "Event" (white) + "Pulse" (gradient) on right.
 */
@Composable
fun EventPulseLogoHeader(
    modifier: Modifier = Modifier,
    symbolSize: Dp = 38.dp,
    fontSize: Float = 22f
) {
    val pulseTextBrush = Brush.horizontalGradient(colors = LogoGradientColors)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        EventPulseLogoSymbol(
            modifier = Modifier.size(symbolSize)
        )

        Spacer(modifier = Modifier.width(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Event",
                style = TextStyle(
                    fontSize = fontSize.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.SansSerif,
                    color = SoftWhite
                )
            )
            Text(
                text = "Pulse",
                style = TextStyle(
                    fontSize = fontSize.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.SansSerif,
                    brush = pulseTextBrush
                )
            )
        }
    }
}

/**
 * VERSION B: ICONO DE ANDROID / App Icon Card
 * Squircle background (#050510) with gradient border & symbol centered taking ~70% space.
 */
@Composable
fun EventPulseAppIconCard(
    modifier: Modifier = Modifier,
    size: Dp = 160.dp,
    glowEffect: Boolean = true
) {
    val cornerRadius = size * 0.26f
    val shape = RoundedCornerShape(cornerRadius)
    val borderBrush = Brush.sweepGradient(colors = LogoGradientColors)

    Box(
        modifier = modifier
            .size(size)
            .clip(shape)
            .background(LogoDarkBackground)
            .border(
                width = size * 0.018f,
                brush = borderBrush,
                shape = shape
            ),
        contentAlignment = Alignment.Center
    ) {
        EventPulseLogoSymbol(
            modifier = Modifier.size(size * 0.70f),
            glowEffect = glowEffect
        )
    }
}

// ------------------- PREVIEWS -------------------

@Preview(name = "Official Main Logo Preview", showBackground = true, backgroundColor = 0xFF050510)
@Composable
fun OfficialMainLogoPreview() {
    EventPulseTheme {
        Column(
            modifier = Modifier
                .background(LogoDarkBackground)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "VERSION A: LOGO PRINCIPAL",
                style = MaterialTheme.typography.labelSmall,
                color = LogoCyan
            )

            EventPulseLogoHeader(symbolSize = 44.dp, fontSize = 26f)

            Spacer(modifier = Modifier.size(10.dp))

            Text(
                text = "VERSION B: ICONO DE ANDROID",
                style = MaterialTheme.typography.labelSmall,
                color = LogoPink
            )

            EventPulseAppIconCard(size = 180.dp)
        }
    }
}
