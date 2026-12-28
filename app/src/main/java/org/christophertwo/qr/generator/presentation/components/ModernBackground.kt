package org.christophertwo.qr.generator.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp

@Composable
fun ModernBackground() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        colorScheme.surfaceContainer.copy(alpha = 0.3f),
                        colorScheme.background.copy(alpha = 0.8f)
                    ),
                    radius = 1000f
                )
            )
            .blur(50.dp)
    ) {
        DiamondShape(
            color = colorScheme.primary.copy(alpha = 0.15f),
            size = 280.dp,
            offset = Offset(440f, 1600f),
            rotation = 45f
        )

        CircularShape(
            color = colorScheme.tertiary.copy(alpha = 0.08f),
            size = 320.dp,
            offset = Offset(200f, -100f)
        )

        DiamondShape(
            color = colorScheme.secondary.copy(alpha = 0.12f),
            size = 200.dp,
            offset = Offset(100f, 400f),
            rotation = 30f
        )

        RoundedRectShape(
            color = colorScheme.primary.copy(alpha = 0.06f),
            size = DpSize(240.dp, 180.dp),
            offset = Offset(-80f, 300f),
            rotation = 15f
        )

        CircularShape(
            color = colorScheme.primaryContainer.copy(alpha = 0.1f),
            size = 120.dp,
            offset = Offset(180f, 200f)
        )
    }
}
