package org.christophertwo.qr.generator.presentation.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight

@Composable
fun AnimatedShimmerTextCustom(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.headlineMedium,
    shimmerColors: List<Color> = listOf(
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
    ),
    animationDuration: Int = 2500,
    shimmerWidth: Float = 300f
) {
    val infiniteTransition = rememberInfiniteTransition()

    val shimmerTranslateAnim by infiniteTransition.animateFloat(
        initialValue = -shimmerWidth,
        targetValue = 1000f + shimmerWidth,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = animationDuration,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        )
    )

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset(shimmerTranslateAnim - shimmerWidth, 0f),
        end = Offset(shimmerTranslateAnim, 0f)
    )

    Text(
        text = text,
        modifier = modifier,
        style = style.copy(
            brush = brush,
            fontWeight = FontWeight.Bold
        )
    )
}
