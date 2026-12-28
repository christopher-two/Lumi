package org.christophertwo.qr.scanner.domain.repository

import androidx.camera.core.ImageProxy
import org.christophertwo.qr.scanner.domain.model.BarcodeModel

interface BarcodeScanningRepository {
    /**
     * Procesa una imagen de CameraX para detectar códigos.
     *
     * El repositorio se encarga de cerrar siempre el [imageProxy] cuando termine
     * el procesamiento (con éxito, con error o si la corrutina se cancela).
     */
    suspend fun scanBarcode(imageProxy: ImageProxy): Result<List<BarcodeModel>>

    /**
     * Libera el escáner de ML Kit.
     */
    fun close()
}
