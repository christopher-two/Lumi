package org.christophertwo.qr.generator.data.repository

import android.graphics.Bitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.christophertwo.qr.generator.data.local.media.QrImageLocalDataSource
import org.christophertwo.qr.generator.domain.model.QrContentResponse
import org.christophertwo.qr.generator.domain.repository.QrImageRepository

class QrImageRepositoryImpl(
    private val localDataSource: QrImageLocalDataSource
) : QrImageRepository {

    override suspend fun saveQrImage(
        qrBitmap: Bitmap,
        qrResponse: QrContentResponse?
    ): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val processedBitmap = localDataSource.createBrandedBitmap(qrBitmap, qrResponse)
            if (localDataSource.saveImageToGallery(processedBitmap)) {
                Result.success(Unit)
            } else {
                Result.failure(IllegalStateException("Error al guardar el QR"))
            }
        } catch (e: Exception) {
            Result.failure(IllegalStateException("Error al guardar: ${e.message}", e))
        }
    }
}
