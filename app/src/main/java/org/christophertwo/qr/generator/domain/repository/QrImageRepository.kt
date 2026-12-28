package org.christophertwo.qr.generator.domain.repository

import android.graphics.Bitmap
import org.christophertwo.qr.generator.domain.model.QrContentResponse

interface QrImageRepository {
    /**
     * Aplica el branding al bitmap del QR y lo guarda en la galería del dispositivo.
     */
    suspend fun saveQrImage(
        qrBitmap: Bitmap,
        qrResponse: QrContentResponse?
    ): Result<Unit>
}
