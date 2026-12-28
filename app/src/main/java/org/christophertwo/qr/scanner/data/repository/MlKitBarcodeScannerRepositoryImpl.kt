package org.christophertwo.qr.scanner.data.repository

import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.barcode.BarcodeScanner
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage
import kotlinx.coroutines.suspendCancellableCoroutine
import org.christophertwo.qr.scanner.domain.model.BarcodeModel
import org.christophertwo.qr.scanner.domain.repository.BarcodeScanningRepository
import kotlin.coroutines.resume

class MlKitBarcodeScannerRepositoryImpl : BarcodeScanningRepository {

    private val options = BarcodeScannerOptions.Builder()
        .setBarcodeFormats(Barcode.FORMAT_ALL_FORMATS)
        .build()

    private var scanner: BarcodeScanner? = null

    @OptIn(ExperimentalGetImage::class)
    override suspend fun scanBarcode(imageProxy: ImageProxy): Result<List<BarcodeModel>> {
        val mediaImage = imageProxy.image
        if (mediaImage == null) {
            imageProxy.close()
            return Result.failure(IllegalStateException("No se pudo obtener la imagen de la cámara."))
        }

        val inputImage = InputImage.fromMediaImage(
            mediaImage,
            imageProxy.imageInfo.rotationDegrees
        )
        val barcodeScanner = scanner ?: BarcodeScanning.getClient(options).also { scanner = it }

        return suspendCancellableCoroutine { continuation ->
            try {
                barcodeScanner.process(inputImage)
                    .addOnCompleteListener { task ->
                        val result = try {
                            if (task.isSuccessful) {
                                val barcodes = task.result ?: emptyList()
                                val models = barcodes.mapNotNull { barcode ->
                                    val rawValue = barcode.rawValue?.takeIf { it.isNotBlank() }
                                        ?: return@mapNotNull null
                                    BarcodeModel(
                                        rawValue = rawValue,
                                        format = barcode.format.toString(),
                                        type = barcode.valueType.toString()
                                    )
                                }
                                Result.success(models)
                            } else {
                                Result.failure(
                                    task.exception
                                        ?: IllegalStateException(
                                            "No se pudo procesar la imagen de la cámara."
                                        )
                                )
                            }
                        } catch (e: Exception) {
                            Result.failure(e)
                        }

                        // El ImageProxy debe cerrarse siempre después de que ML Kit termine.
                        imageProxy.close()
                        if (continuation.isActive) {
                            continuation.resume(result)
                        }
                    }
            } catch (e: Exception) {
                imageProxy.close()
                if (continuation.isActive) {
                    continuation.resume(Result.failure(e))
                }
            }
        }
    }

    override fun close() {
        scanner?.close()
        scanner = null
    }
}
