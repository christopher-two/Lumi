package org.christophertwo.qr.generator.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.core.graphics.toColorInt
import io.github.alexzhirkevich.qrose.options.QrBallShape
import io.github.alexzhirkevich.qrose.options.QrBrush
import io.github.alexzhirkevich.qrose.options.QrFrameShape
import io.github.alexzhirkevich.qrose.options.QrPixelShape
import io.github.alexzhirkevich.qrose.options.brush
import io.github.alexzhirkevich.qrose.options.circle
import io.github.alexzhirkevich.qrose.options.roundCorners
import io.github.alexzhirkevich.qrose.options.solid
import io.github.alexzhirkevich.qrose.options.square
import io.github.alexzhirkevich.qrose.rememberQrCodePainter
import org.christophertwo.qr.generator.domain.model.QrContentResponse

@Composable
fun QrCode(
    content: String,
    response: QrContentResponse?,
    modifier: Modifier = Modifier
) {
    val onSurface = colorScheme.onSurface
    val brush = remember(response) {
        val principal = response?.colores?.principal
        when (principal?.tipo) {
            "gradiente" -> QrBrush.brush {
                Brush.linearGradient(
                    principal.valores.map { it.toColor() }
                )
            }

            else -> QrBrush.solid(
                principal?.valores?.firstOrNull()?.toColor() ?: onSurface
            )
        }
    }

    val pixelShape = remember(response) {
        when (response?.estilo) {
            "redondeado" -> QrPixelShape.roundCorners()
            "puntos" -> QrPixelShape.circle()
            else -> QrPixelShape.square()
        }
    }

    val qrcodePainter: Painter = rememberQrCodePainter(content) {
        shapes {
            ball = QrBallShape.circle()
            darkPixel = pixelShape
            frame = QrFrameShape.roundCorners(.25f)
        }
        colors {
            dark = brush
        }
    }
    Image(
        painter = qrcodePainter,
        contentDescription = "Generated QR Code",
        modifier = modifier
    )
}

/**
 * Función de extensión para convertir un string hexadecimal a un objeto Color de Compose.
 * Incluye manejo de errores por si el formato no es válido.
 */
fun String.toColor(): Color {
    return try {
        Color(this.toColorInt())
    } catch (e: Exception) {
        Color.Black
    }
}
