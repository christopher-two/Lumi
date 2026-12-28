package org.christophertwo.qr.generator.presentation

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.christophertwo.qr.generator.presentation.components.AnimatedShimmerTextCustom
import org.christophertwo.qr.generator.presentation.components.CardQr
import org.christophertwo.qr.generator.presentation.components.DataGeneratorMinimal
import org.christophertwo.qr.generator.presentation.components.ModernBackground
import org.christophertwo.qr.generator.presentation.components.OpenScannerButton
import org.christophertwo.qr.generator.presentation.intent.QrGeneratorIntent
import org.christophertwo.qr.generator.presentation.state.QrGeneratorState

@Composable
fun QrGeneratorScreen(
    state: QrGeneratorState,
    snackbarHostState: SnackbarHostState,
    onIntent: (QrGeneratorIntent) -> Unit,
    onOpenScanner: () -> Unit
) {
    val graphicsLayer = rememberGraphicsLayer()

    ModernBackground()
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = colorScheme.background.copy(alpha = 0f),
        contentColor = colorScheme.onBackground,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Spacer(modifier = Modifier.weight(1f))

                // Contenedor del QR y mensajes
                Box(
                    modifier = Modifier.size(300.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Crossfade(
                        targetState = state.isLoading,
                        label = "QrContentCrossfade"
                    ) { isLoading ->
                        when {
                            isLoading -> {
                                CircularProgressIndicator()
                            }

                            state.error != null && state.finalQrString.isBlank() -> {
                                Text(
                                    text = "Error: ${state.error}",
                                    color = colorScheme.error,
                                    textAlign = TextAlign.Center
                                )
                            }

                            state.finalQrString.isNotBlank() -> {
                                CardQr(
                                    finalQrString = state.finalQrString,
                                    response = state.qrResponse,
                                    graphicsLayer = graphicsLayer
                                )
                            }

                            else -> {
                                AnimatedShimmerTextCustom(
                                    text = "¿Que Generamos?",
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontSize = 30.sp,
                                        textAlign = TextAlign.Center
                                    )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Input del usuario
                DataGeneratorMinimal(
                    isLoading = state.isLoading,
                    hasQrCode = state.finalQrString.isNotBlank(),
                    graphicsLayer = graphicsLayer,
                    onIntent = onIntent
                )
            }

            OpenScannerButton(
                onClick = onOpenScanner,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            )
        }
    }
}
