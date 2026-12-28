package org.christophertwo.qr.scanner.presentation

import android.Manifest
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import org.christophertwo.qr.core.common.util.ContentOpener
import org.christophertwo.qr.scanner.presentation.components.CameraErrorCard
import org.christophertwo.qr.scanner.presentation.components.CameraPermissionContent
import org.christophertwo.qr.scanner.presentation.components.CameraPreview
import org.christophertwo.qr.scanner.presentation.components.QrScannerOverlay
import org.christophertwo.qr.scanner.presentation.components.ScannerBackButton
import org.christophertwo.qr.scanner.presentation.components.ScannerHintText
import org.christophertwo.qr.scanner.presentation.components.StateContentQr
import org.christophertwo.qr.scanner.presentation.intent.OpenContentIntent
import org.christophertwo.qr.scanner.presentation.intent.QrScannerIntent
import org.christophertwo.qr.scanner.presentation.intent.ScanBarcodeIntent
import org.christophertwo.qr.scanner.presentation.state.QrScannerState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
internal fun QrScannerScreen(
    state: QrScannerState,
    onIntent: (QrScannerIntent) -> Unit,
    onClose: () -> Unit
) {
    val context = LocalContext.current
    val cameraPermissionState = rememberPermissionState(permission = Manifest.permission.CAMERA)
    var permissionRequested by rememberSaveable { mutableStateOf(false) }
    var cameraError by remember { mutableStateOf<String?>(null) }
    var cameraRetryKey by rememberSaveable { mutableIntStateOf(0) }
    val isCameraGranted = cameraPermissionState.status.isGranted

    LaunchedEffect(Unit) {
        if (!isCameraGranted && !permissionRequested) {
            permissionRequested = true
            cameraPermissionState.launchPermissionRequest()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorScheme.background)
    ) {
        if (isCameraGranted) {
            key(cameraRetryKey) {
                CameraPreview(
                    modifier = Modifier.fillMaxSize(),
                    onImageProxy = { imageProxy ->
                        onIntent(ScanBarcodeIntent(imageProxy))
                    },
                    onError = { error ->
                        cameraError = error.localizedMessage
                            ?: "No se pudo iniciar la cámara."
                    }
                )
            }

            QrScannerOverlay(modifier = Modifier.fillMaxSize())

            ScannerHintText(
                modifier = Modifier.align(Alignment.BottomCenter)
            )

            cameraError?.let { error ->
                CameraErrorCard(
                    error = error,
                    onRetry = {
                        cameraError = null
                        cameraRetryKey++
                    },
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp)
                )
            }
        } else {
            CameraPermissionContent(
                onRequestPermission = {
                    cameraPermissionState.launchPermissionRequest()
                },
                onOpenSettings = {
                    ContentOpener.openAppSettings(context)
                },
                modifier = Modifier.fillMaxSize()
            )
        }

        ScannerBackButton(
            onClick = onClose,
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
        )
    }

    StateContentQr(
        state = state,
        onIntent = onIntent,
        onNavigateToUrl = { target ->
            onIntent(OpenContentIntent(target))
        }
    )
}
