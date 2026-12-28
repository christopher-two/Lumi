package org.christophertwo.qr.scanner.presentation.intent

import androidx.camera.core.ImageProxy

data class ScanBarcodeIntent(
    val imageProxy: ImageProxy
) : QrScannerIntent
