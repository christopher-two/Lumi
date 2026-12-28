package org.christophertwo.qr.scanner.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun QrScannerOverlay(
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val scanAreaSize = minOf(250.dp.toPx(), size.width * 0.8f, size.height * 0.5f)
        val scanAreaLeft = (size.width - scanAreaSize) / 2
        val scanAreaTop = (size.height - scanAreaSize) / 2

        val dimColor = Color.Black.copy(alpha = 0.5f)
        drawRect(
            color = dimColor,
            topLeft = Offset(0f, 0f),
            size = Size(size.width, scanAreaTop)
        )
        drawRect(
            color = dimColor,
            topLeft = Offset(0f, scanAreaTop + scanAreaSize),
            size = Size(size.width, size.height - (scanAreaTop + scanAreaSize))
        )
        drawRect(
            color = dimColor,
            topLeft = Offset(0f, scanAreaTop),
            size = Size(scanAreaLeft, scanAreaSize)
        )
        drawRect(
            color = dimColor,
            topLeft = Offset(scanAreaLeft + scanAreaSize, scanAreaTop),
            size = Size(size.width - (scanAreaLeft + scanAreaSize), scanAreaSize)
        )

        drawRect(
            color = Color.White,
            topLeft = Offset(scanAreaLeft - 2, scanAreaTop - 2),
            size = Size(scanAreaSize + 4, scanAreaSize + 4),
            style = Stroke(width = 3f)
        )

        drawScannerCorners(
            topLeft = Offset(scanAreaLeft, scanAreaTop),
            size = Size(scanAreaSize, scanAreaSize)
        )
    }
}
