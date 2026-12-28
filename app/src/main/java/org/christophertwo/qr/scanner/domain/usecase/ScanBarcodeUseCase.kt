package org.christophertwo.qr.scanner.domain.usecase

import androidx.camera.core.ImageProxy
import org.christophertwo.qr.scanner.domain.model.BarcodeModel
import org.christophertwo.qr.scanner.domain.repository.BarcodeScanningRepository

class ScanBarcodeUseCase(
    private val repository: BarcodeScanningRepository
) {
    suspend operator fun invoke(imageProxy: ImageProxy): Result<List<BarcodeModel>> {
        return repository.scanBarcode(imageProxy)
    }

    fun close() {
        repository.close()
    }
}
