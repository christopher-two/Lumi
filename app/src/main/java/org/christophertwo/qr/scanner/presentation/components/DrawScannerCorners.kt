package org.christophertwo.qr.scanner.presentation.components

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope

internal fun DrawScope.drawScannerCorners(
    topLeft: Offset,
    size: Size,
    cornerLength: Float = 30f,
    cornerWidth: Float = 6f
) {
    val color = Color.White

    drawLine(color, topLeft, Offset(topLeft.x + cornerLength, topLeft.y), cornerWidth)
    drawLine(color, topLeft, Offset(topLeft.x, topLeft.y + cornerLength), cornerWidth)

    val topRight = Offset(topLeft.x + size.width, topLeft.y)
    drawLine(color, topRight, Offset(topRight.x - cornerLength, topRight.y), cornerWidth)
    drawLine(color, topRight, Offset(topRight.x, topRight.y + cornerLength), cornerWidth)

    val bottomLeft = Offset(topLeft.x, topLeft.y + size.height)
    drawLine(color, bottomLeft, Offset(bottomLeft.x + cornerLength, bottomLeft.y), cornerWidth)
    drawLine(color, bottomLeft, Offset(bottomLeft.x, bottomLeft.y - cornerLength), cornerWidth)

    val bottomRight = Offset(topLeft.x + size.width, topLeft.y + size.height)
    drawLine(color, bottomRight, Offset(bottomRight.x - cornerLength, bottomRight.y), cornerWidth)
    drawLine(color, bottomRight, Offset(bottomRight.x, bottomRight.y - cornerLength), cornerWidth)
}
