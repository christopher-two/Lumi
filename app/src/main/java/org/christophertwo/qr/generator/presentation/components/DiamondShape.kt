package org.christophertwo.qr.generator.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@Composable
fun DiamondShape(
    color: Color,
    size: Dp,
    offset: Offset = Offset(0f, 0f),
    rotation: Float = 45f,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .offset {
                IntOffset(offset.x.roundToInt(), offset.y.roundToInt())
            }
            .rotate(rotation)
            .background(
                color = color,
                shape = RoundedCornerShape(size / 8)
            )
            .blur(8.dp)
    )
}
