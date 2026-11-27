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
fun VectorMailIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 20.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 1.8f.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

        drawRoundRect(
            color = color,
            topLeft = androidx.compose.ui.geometry.Offset(w * 0.1f, h * 0.22f),
            size = androidx.compose.ui.geometry.Size(w * 0.8f, h * 0.56f),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(w * 0.12f, h * 0.12f),
            style = stroke
        )

        val path = Path().apply {
            moveTo(w * 0.12f, h * 0.26f)
            lineTo(w * 0.5f, h * 0.52f)
            lineTo(w * 0.88f, h * 0.26f)
        }
        drawPath(path = path, color = color, style = stroke)
    }
}

@Composable
fun VectorLockIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 20.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 1.8f.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

        drawRoundRect(
            color = color,
            topLeft = androidx.compose.ui.geometry.Offset(w * 0.2f, h * 0.42f),
            size = androidx.compose.ui.geometry.Size(w * 0.6f, h * 0.48f),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(w * 0.1f, h * 0.1f),
            style = stroke
        )

        val shacklePath = Path().apply {
            moveTo(w * 0.33f, h * 0.42f)
            lineTo(w * 0.33f, h * 0.26f)
            cubicTo(w * 0.33f, h * 0.14f, w * 0.67f, h * 0.14f, w * 0.67f, h * 0.26f)
            lineTo(w * 0.67f, h * 0.42f)
        }
        drawPath(path = shacklePath, color = color, style = stroke)
    }
}

@Composable
fun VectorPersonIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 20.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 1.8f.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

        drawCircle(
            color = color,
            radius = w * 0.2f,
            center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.30f),
            style = stroke
        )

        val bodyPath = Path().apply {
            moveTo(w * 0.18f, h * 0.82f)
            cubicTo(w * 0.22f, h * 0.58f, w * 0.78f, h * 0.58f, w * 0.82f, h * 0.82f)
        }
        drawPath(path = bodyPath, color = color, style = stroke)
    }
}

@Composable
fun VectorEyeIcon(
    isVisible: Boolean,
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 20.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 1.8f.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)

        val eyePath = Path().apply {
            moveTo(w * 0.1f, h * 0.5f)
            cubicTo(w * 0.3f, h * 0.22f, w * 0.7f, h * 0.22f, w * 0.9f, h * 0.5f)
            cubicTo(w * 0.7f, h * 0.78f, w * 0.3f, h * 0.78f, w * 0.1f, h * 0.5f)
            close()
        }
        drawPath(path = eyePath, color = color, style = stroke)

        drawCircle(
            color = color,
            radius = w * 0.14f,
            center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.5f)
        )

        if (!isVisible) {
            drawLine(
                color = color,
                start = androidx.compose.ui.geometry.Offset(w * 0.18f, h * 0.82f),
                end = androidx.compose.ui.geometry.Offset(w * 0.82f, h * 0.18f),
                strokeWidth = 2.dp.toPx()
            )
        }
    }
}

@Composable
fun VectorGoogleIcon(
    modifier: Modifier = Modifier,
    iconSize: Dp = 18.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 2.2f.dp.toPx(), cap = StrokeCap.Round)

        drawLine(
            color = Color(0xFF4285F4),
            start = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.5f),
            end = androidx.compose.ui.geometry.Offset(w * 0.88f, h * 0.5f),
            strokeWidth = 2.2f.dp.toPx()
        )
        drawArc(
            color = Color(0xFFEA4335),
            startAngle = -45f,
            sweepAngle = -120f,
            useCenter = false,
            style = stroke
        )
        drawArc(
            color = Color(0xFFFBBC05),
            startAngle = -165f,
            sweepAngle = -70f,
            useCenter = false,
            style = stroke
        )
        drawArc(
            color = Color(0xFF34A853),
            startAngle = -235f,
            sweepAngle = -80f,
            useCenter = false,
            style = stroke
        )
    }
}

@Composable
fun VectorAppleIcon(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    iconSize: Dp = 18.dp
) {
    Canvas(modifier = modifier.size(iconSize)) {
        val w = size.width
        val h = size.height

        val applePath = Path().apply {
            moveTo(w * 0.5f, h * 0.28f)
            cubicTo(w * 0.38f, h * 0.28f, w * 0.22f, h * 0.38f, w * 0.22f, h * 0.62f)
            cubicTo(w * 0.22f, h * 0.85f, w * 0.40f, h * 0.95f, w * 0.5f, h * 0.95f)
            cubicTo(w * 0.60f, h * 0.95f, w * 0.78f, h * 0.85f, w * 0.78f, h * 0.62f)
            cubicTo(w * 0.78f, h * 0.38f, w * 0.62f, h * 0.28f, w * 0.5f, h * 0.28f)
            close()
        }
        drawPath(path = applePath, color = color)

        val leafPath = Path().apply {
            moveTo(w * 0.52f, h * 0.08f)
            cubicTo(w * 0.62f, h * 0.08f, w * 0.65f, h * 0.20f, w * 0.65f, h * 0.22f)
            cubicTo(w * 0.55f, h * 0.22f, w * 0.52f, h * 0.12f, w * 0.52f, h * 0.08f)
            close()
        }
        drawPath(path = leafPath, color = color)
    }
}
