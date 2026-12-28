package org.christophertwo.qr.generator.domain.usecase

import android.graphics.Bitmap
import org.christophertwo.qr.generator.domain.model.QrContentResponse
import org.christophertwo.qr.generator.domain.repository.QrImageRepository

class SaveQrImageUseCase(
    private val repository: QrImageRepository
) {
    suspend operator fun invoke(
        qrBitmap: Bitmap,
        qrResponse: QrContentResponse?
    ): Result<Unit> {
        return repository.saveQrImage(qrBitmap, qrResponse)
    }
}
