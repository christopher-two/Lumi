package org.christophertwo.qr.generator.data.local.media

import android.content.ContentValues
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import androidx.core.graphics.createBitmap
import androidx.core.graphics.toColorInt
import org.christophertwo.qr.generator.domain.model.QrContentResponse
import java.io.OutputStream
import kotlin.math.pow

class QrImageLocalDataSource(
    private val context: Context
) {

    fun createBrandedBitmap(
        qrBitmap: Bitmap,
        qrResponse: QrContentResponse?
    ): Bitmap {
        val qrWidth = qrBitmap.width
        val qrHeight = qrBitmap.height

        val padding = 40
        val textHeight = 40

        val finalWidth = qrWidth + (padding * 2)
        val finalHeight = qrHeight + (padding * 2) + textHeight

        val finalBitmap = createBitmap(finalWidth, finalHeight)
        val canvas = Canvas(finalBitmap)

        val backgroundColor = determineBestBackgroundColor(qrResponse)
        val textColor = determineTextColor(backgroundColor)

        canvas.drawColor(backgroundColor)
        canvas.drawBitmap(qrBitmap, padding.toFloat(), padding.toFloat(), null)

        val textPaint = Paint().apply {
            color = textColor
            textSize = 20f
            isAntiAlias = true
            textAlign = Paint.Align.CENTER
            typeface = android.graphics.Typeface.create(
                android.graphics.Typeface.DEFAULT,
                android.graphics.Typeface.NORMAL
            )
        }

        val textX = finalWidth / 2f
        val textY = qrHeight + (padding * 2) + (textHeight / 2f) + 15f

        canvas.drawText("Generado por Lumi", textX, textY, textPaint)

        return finalBitmap
    }

    fun saveImageToGallery(bitmap: Bitmap): Boolean {
        val filename = "QR_${System.currentTimeMillis()}.png"
        var fos: OutputStream? = null

        return try {
            val resolver = context.contentResolver
            val contentValues = ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME, filename)
                put(MediaStore.MediaColumns.MIME_TYPE, "image/png")
                put(
                    MediaStore.MediaColumns.RELATIVE_PATH,
                    Environment.DIRECTORY_PICTURES + "/LumiQR"
                )
            }

            val imageUri =
                resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
            if (imageUri == null) {
                Log.e("QrImageLocalDataSource", "Error saving image: no se pudo crear el archivo")
                return false
            }

            fos = resolver.openOutputStream(imageUri)
            if (fos == null) {
                Log.e("QrImageLocalDataSource", "Error saving image: no se pudo abrir el archivo")
                return false
            }

            fos.use {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, it)
            }
            true
        } catch (e: Exception) {
            Log.e("QrImageLocalDataSource", "Error saving image: ${e.message}", e)
            false
        } finally {
            fos?.close()
        }
    }

    private fun determineBestBackgroundColor(qrResponse: QrContentResponse?): Int {
        if (qrResponse == null) {
            return Color.WHITE
        }

        try {
            val principalColor = qrResponse.colores.principal.valores.firstOrNull()

            if (principalColor != null) {
                val qrColor = principalColor.toColorInt()

                val contrastWithWhite = calculateContrast(qrColor, Color.WHITE)
                val contrastWithBlack = calculateContrast(qrColor, Color.BLACK)

                return if (contrastWithWhite > contrastWithBlack) {
                    Color.WHITE
                } else {
                    Color.BLACK
                }
            }
        } catch (e: Exception) {
            Log.e("QrImageLocalDataSource", "Error al determinar color de fondo: ${e.message}")
        }

        return Color.WHITE
    }

    private fun determineTextColor(backgroundColor: Int): Int {
        return if (backgroundColor == Color.WHITE) {
            "#666666".toColorInt()
        } else {
            "#CCCCCC".toColorInt()
        }
    }

    private fun calculateContrast(color1: Int, color2: Int): Double {
        val lum1 = calculateLuminance(color1)
        val lum2 = calculateLuminance(color2)

        val lighter = maxOf(lum1, lum2)
        val darker = minOf(lum1, lum2)

        return (lighter + 0.05) / (darker + 0.05)
    }

    private fun calculateLuminance(color: Int): Double {
        val r = Color.red(color) / 255.0
        val g = Color.green(color) / 255.0
        val b = Color.blue(color) / 255.0

        val rLinear = if (r <= 0.03928) r / 12.92 else ((r + 0.055) / 1.055).pow(2.4)
        val gLinear = if (g <= 0.03928) g / 12.92 else ((g + 0.055) / 1.055).pow(2.4)
        val bLinear = if (b <= 0.03928) b / 12.92 else ((b + 0.055) / 1.055).pow(2.4)

        return 0.2126 * rLinear + 0.7152 * gLinear + 0.0722 * bLinear
    }
}
