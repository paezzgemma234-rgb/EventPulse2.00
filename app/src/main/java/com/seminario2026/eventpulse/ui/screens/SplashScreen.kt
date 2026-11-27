package com.seminario2026.eventpulse.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.seminario2026.eventpulse.ui.components.EventPulseLogoSymbol
import com.seminario2026.eventpulse.ui.components.NeonButton
import com.seminario2026.eventpulse.ui.theme.EventPulseTheme
import com.seminario2026.eventpulse.ui.theme.LogoDarkBackground
import com.seminario2026.eventpulse.ui.theme.LogoPink
import com.seminario2026.eventpulse.ui.theme.MutedSilver
import com.seminario2026.eventpulse.ui.theme.NeonMagenta
import com.seminario2026.eventpulse.ui.theme.SoftWhite

/**
 * Fluid organic corner blobs matching Splash reference mockup
 */
@Composable
fun SplashBackgroundDecorations(
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Top-Left Fluid Blob (Magenta / Violet)
        val topLeftPath = Path().apply {
            moveTo(0f, 0f)
            lineTo(w * 0.45f, 0f)
            cubicTo(w * 0.40f, h * 0.12f, w * 0.20f, h * 0.22f, 0f, h * 0.20f)
            close()
        }
        drawPath(
            path = topLeftPath,
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFF19B8), Color(0xFF922BFF)),
                center = androidx.compose.ui.geometry.Offset(0f, 0f),
                radius = w * 0.55f
            )
        )

        // Top-Right Fluid Blob (Cyan & Orange)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF00D9FF), Color(0xFF315BFF)),
                center = androidx.compose.ui.geometry.Offset(w, 0f),
                radius = w * 0.45f
            ),
            radius = w * 0.38f,
            center = androidx.compose.ui.geometry.Offset(w * 0.95f, h * 0.08f)
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFF8A3D), Color(0xFFFF19B8)),
                center = androidx.compose.ui.geometry.Offset(w, h * 0.15f),
                radius = w * 0.30f
            ),
            radius = w * 0.22f,
            center = androidx.compose.ui.geometry.Offset(w, h * 0.16f)
        )

        // Bottom-Left Fluid Blob (Magenta)
        val bottomLeftPath = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.78f)
            cubicTo(w * 0.25f, h * 0.78f, w * 0.35f, h * 0.88f, w * 0.25f, h)
            close()
        }
        drawPath(
            path = bottomLeftPath,
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFF19B8), Color(0xFF922BFF)),
                center = androidx.compose.ui.geometry.Offset(0f, h),
                radius = w * 0.50f
            )
        )

        // Bottom-Right Fluid Blob (Cyan / Blue)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF00D9FF), Color(0xFF315BFF)),
                center = androidx.compose.ui.geometry.Offset(w, h),
                radius = w * 0.50f
            ),
            radius = w * 0.45f,
            center = androidx.compose.ui.geometry.Offset(w * 0.85f, h * 0.92f)
        )
    }
}

@Composable
fun SplashScreen(
    onStartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(LogoDarkBackground),
        contentAlignment = Alignment.Center
    ) {
        // Fluid Background Corner Blobs matching mockup
        SplashBackgroundDecorations(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // Centered Logo & Text Group matching reference mockup
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                EventPulseLogoSymbol(
                    modifier = Modifier.size(130.dp),
                    glowEffect = true
                )

                Spacer(modifier = Modifier.height(28.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Event",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.SansSerif
                        ),
                        color = SoftWhite
                    )
                    Text(
                        text = "Pulse",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.SansSerif
                        ),
                        color = LogoPink
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Festivales de Arte Digital",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    ),
                    color = SoftWhite,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(28.dp))

                Text(
                    text = "Arte  •  Tecnología  •  Experiencias",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 13.sp,
                        letterSpacing = 1.2.sp
                    ),
                    color = MutedSilver,
                    textAlign = TextAlign.Center
                )
            }

            // Bottom Action Area matching reference mockup
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                NeonButton(
                    text = "Comenzar",
                    onClick = onStartClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    gradientColors = listOf(NeonMagenta, Color(0xFF922BFF))
                )
            }
        }
    }
}

// ------------------- PREVIEWS -------------------

@Preview(name = "Splash Screen Preview", showBackground = true, backgroundColor = 0xFF050510)
@Composable
fun SplashScreenPreview() {
    EventPulseTheme {
        SplashScreen(onStartClick = {})
    }
}
