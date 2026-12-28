package org.christophertwo.qr.generator.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import org.christophertwo.qr.generator.domain.model.QrContentResponse

@Composable
fun CardQr(
    finalQrString: String,
    response: QrContentResponse?,
    graphicsLayer: androidx.compose.ui.graphics.layer.GraphicsLayer
) {
    // Determinar el mejor color de fondo basándose en el color del QR
    val backgroundColor = remember(response) {
        determineBestBackgroundForScreen(response)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(24.dp)
            )
            .padding(20.dp)
            .drawWithCache {
                onDrawWithContent {
                    graphicsLayer.record {
                        this@onDrawWithContent.drawContent()
                    }
                    drawLayer(graphicsLayer)
                }
            },
        contentAlignment = Alignment.Center
    ) {
        QrCode(
            content = finalQrString,
            response = response,
            modifier = Modifier.fillMaxSize()
        )
    }
}

/**
 * Determina el mejor color de fondo para la pantalla basándose en el color principal del QR
 */
private fun determineBestBackgroundForScreen(qrResponse: QrContentResponse?): Color {
    if (qrResponse == null) {
        return Color.White.copy(alpha = 0.9f)
    }

    try {
        val principalColor = qrResponse.colores.principal.valores.firstOrNull()

        if (principalColor != null) {
            val qrColor = principalColor.toColorInt()
            val luminance = calculateLuminanceForScreen(qrColor)

            return if (luminance > 0.5) {
                Color.Black.copy(alpha = 0.85f)
            } else {
                Color.White.copy(alpha = 0.9f)
            }
        }
    } catch (e: Exception) {
        android.util.Log.e("CardQr", "Error al determinar color de fondo: ${e.message}")
    }

    return Color.White.copy(alpha = 0.9f)
}

/**
 * Calcula la luminancia de un color (versión simplificada para Compose)
 */
private fun calculateLuminanceForScreen(color: Int): Double {
    val r = android.graphics.Color.red(color) / 255.0
    val g = android.graphics.Color.green(color) / 255.0
    val b = android.graphics.Color.blue(color) / 255.0

    val rLinear = if (r <= 0.03928) r / 12.92 else Math.pow((r + 0.055) / 1.055, 2.4)
    val gLinear = if (g <= 0.03928) g / 12.92 else Math.pow((g + 0.055) / 1.055, 2.4)
    val bLinear = if (b <= 0.03928) b / 12.92 else Math.pow((b + 0.055) / 1.055, 2.4)

    return 0.2126 * rLinear + 0.7152 * gLinear + 0.0722 * bLinear
}
