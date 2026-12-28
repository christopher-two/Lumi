package org.christophertwo.qr.scanner.presentation.state

import androidx.compose.runtime.Immutable
import org.christophertwo.qr.scanner.domain.model.BarcodeModel

@Immutable
data class QrScannerState(
    val barcodes: List<BarcodeModel> = emptyList(),
    val error: String? = null
)
