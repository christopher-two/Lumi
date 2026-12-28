package org.christophertwo.qr.scanner.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.christophertwo.qr.core.common.util.ContentOpener
import org.christophertwo.qr.scanner.presentation.effect.OpenContentEffect

@Composable
fun QrScannerRoute(
    viewModel: QrScannerViewModel,
    onClose: () -> Unit = {}
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is OpenContentEffect -> ContentOpener.open(context, effect.target)
            }
        }
    }

    QrScannerScreen(
        state = state,
        onIntent = viewModel::onIntent,
        onClose = onClose
    )
}
