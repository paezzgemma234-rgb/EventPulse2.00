package com.seminario2026.eventpulse.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun NavHomeIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 22.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 1.8f.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

        val roofPath = Path().apply {
            moveTo(w * 0.15f, h * 0.48f)
            lineTo(w * 0.50f, h * 0.18f)
            lineTo(w * 0.85f, h * 0.48f)
        }
        drawPath(path = roofPath, color = color, style = stroke)

        val housePath = Path().apply {
            moveTo(w * 0.25f, h * 0.42f)
            lineTo(w * 0.25f, h * 0.82f)
            lineTo(w * 0.75f, h * 0.82f)
            lineTo(w * 0.75f, h * 0.42f)
        }
        drawPath(path = housePath, color = color, style = stroke)

        val doorPath = Path().apply {
            moveTo(w * 0.42f, h * 0.82f)
            lineTo(w * 0.42f, h * 0.60f)
            lineTo(w * 0.58f, h * 0.60f)
            lineTo(w * 0.58f, h * 0.82f)
        }
        drawPath(path = doorPath, color = color, style = stroke)
    }
}

@Composable
fun NavCalendarIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 22.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 1.8f.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

        drawRoundRect(
            color = color,
            topLeft = androidx.compose.ui.geometry.Offset(w * 0.15f, h * 0.25f),
            size = androidx.compose.ui.geometry.Size(w * 0.70f, h * 0.60f),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(w * 0.08f, h * 0.08f),
            style = stroke
        )

        drawLine(color, androidx.compose.ui.geometry.Offset(w * 0.35f, h * 0.15f), androidx.compose.ui.geometry.Offset(w * 0.35f, h * 0.30f), strokeWidth = 1.8f.dp.toPx())
        drawLine(color, androidx.compose.ui.geometry.Offset(w * 0.65f, h * 0.15f), androidx.compose.ui.geometry.Offset(w * 0.65f, h * 0.30f), strokeWidth = 1.8f.dp.toPx())
        drawLine(color, androidx.compose.ui.geometry.Offset(w * 0.15f, h * 0.42f), androidx.compose.ui.geometry.Offset(w * 0.85f, h * 0.42f), strokeWidth = 1.5f.dp.toPx())

        drawCircle(color, radius = w * 0.04f, center = androidx.compose.ui.geometry.Offset(w * 0.35f, h * 0.58f))
        drawCircle(color, radius = w * 0.04f, center = androidx.compose.ui.geometry.Offset(w * 0.65f, h * 0.58f))
        drawCircle(color, radius = w * 0.04f, center = androidx.compose.ui.geometry.Offset(w * 0.35f, h * 0.72f))
        drawCircle(color, radius = w * 0.04f, center = androidx.compose.ui.geometry.Offset(w * 0.65f, h * 0.72f))
    }
}

@Composable
fun NavMapIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 22.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 1.8f.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

        val pinPath = Path().apply {
            moveTo(w * 0.5f, h * 0.85f)
            cubicTo(w * 0.20f, h * 0.58f, w * 0.18f, h * 0.35f, w * 0.5f, h * 0.18f)
            cubicTo(w * 0.82f, h * 0.35f, w * 0.80f, h * 0.58f, w * 0.5f, h * 0.85f)
            close()
        }
        drawPath(path = pinPath, color = color, style = stroke)

        drawCircle(
            color = color,
            radius = w * 0.10f,
            center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.40f)
        )
    }
}

@Composable
fun NavFavoritesIcon(
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 22.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.5f, h * 0.82f)
            cubicTo(w * 0.1f, h * 0.55f, w * 0.05f, h * 0.22f, w * 0.28f, h * 0.14f)
            cubicTo(w * 0.42f, h * 0.08f, w * 0.5f, h * 0.25f, w * 0.5f, h * 0.25f)
            cubicTo(w * 0.5f, h * 0.25f, w * 0.58f, h * 0.08f, w * 0.72f, h * 0.14f)
            cubicTo(w * 0.95f, h * 0.22f, w * 0.9f, h * 0.55f, w * 0.5f, h * 0.82f)
            close()
        }
        if (isSelected) {
            drawPath(path = path, color = color)
        } else {
            drawPath(path = path, color = color, style = Stroke(width = 1.8f.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
    }
}

@Composable
fun NavPassesIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 22.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 1.8f.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

        val ticketPath = Path().apply {
            moveTo(w * 0.18f, h * 0.28f)
            lineTo(w * 0.82f, h * 0.28f)
            lineTo(w * 0.82f, h * 0.44f)
            cubicTo(w * 0.72f, h * 0.44f, w * 0.72f, h * 0.56f, w * 0.82f, h * 0.56f)
            lineTo(w * 0.82f, h * 0.72f)
            lineTo(w * 0.18f, h * 0.72f)
            lineTo(w * 0.18f, h * 0.56f)
            cubicTo(w * 0.28f, h * 0.56f, w * 0.28f, h * 0.44f, w * 0.18f, h * 0.44f)
            close()
        }
        drawPath(path = ticketPath, color = color, style = stroke)

        drawLine(
            color = color,
            start = androidx.compose.ui.geometry.Offset(w * 0.48f, h * 0.32f),
            end = androidx.compose.ui.geometry.Offset(w * 0.48f, h * 0.68f),
            strokeWidth = 1.5f.dp.toPx()
        )
    }
}
