package org.christophertwo.qr.scanner.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.christophertwo.qr.scanner.presentation.intent.QrScannerIntent
import org.christophertwo.qr.scanner.presentation.intent.ResetScannerIntent
import org.christophertwo.qr.scanner.presentation.state.QrScannerState

@Composable
fun StateContentQr(
    state: QrScannerState,
    onIntent: (QrScannerIntent) -> Unit,
    onNavigateToUrl: (String) -> Unit = {}
) {
    if (state.barcodes.isNotEmpty() || state.error != null) {
        Dialog(
            onDismissRequest = {
                onIntent(ResetScannerIntent)
            },
            properties = DialogProperties(
                dismissOnBackPress = true,
                dismissOnClickOutside = true
            ),
            content = {
                EnhancedQrResultCard(
                    state = state,
                    onIntent = onIntent,
                    onNavigateToUrl = onNavigateToUrl
                )
            }
        )
    }
}
