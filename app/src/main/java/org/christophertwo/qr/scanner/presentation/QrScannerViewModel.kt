package org.christophertwo.qr.scanner.presentation

import android.util.Log
import androidx.camera.core.ImageProxy
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import org.christophertwo.qr.scanner.domain.usecase.ScanBarcodeUseCase
import org.christophertwo.qr.scanner.presentation.effect.OpenContentEffect
import org.christophertwo.qr.scanner.presentation.effect.QrScannerEffect
import org.christophertwo.qr.scanner.presentation.intent.OpenContentIntent
import org.christophertwo.qr.scanner.presentation.intent.QrScannerIntent
import org.christophertwo.qr.scanner.presentation.intent.ResetScannerIntent
import org.christophertwo.qr.scanner.presentation.intent.ScanBarcodeIntent
import org.christophertwo.qr.scanner.presentation.state.QrScannerState

class QrScannerViewModel(
    private val scanBarcodeUseCase: ScanBarcodeUseCase
) : ViewModel() {

    private val logTag = "QrScannerViewModel"
    private val maxConsecutiveFailures = 5

    private val _state = MutableStateFlow(QrScannerState())
    val state = _state.asStateFlow()

    private val _effect = Channel<QrScannerEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    private var scanJob: Job? = null
    private var scanGeneration = 0
    private var consecutiveFailures = 0

    fun onIntent(intent: QrScannerIntent) {
        when (intent) {
            is ScanBarcodeIntent -> processImage(intent.imageProxy)
            ResetScannerIntent -> resetScanner()
            is OpenContentIntent -> {
                viewModelScope.launch {
                    _effect.send(OpenContentEffect(intent.target))
                }
            }
        }
    }

    private fun processImage(imageProxy: ImageProxy) {
        if (!viewModelScope.isActive) {
            imageProxy.close()
            return
        }

        viewModelScope.launch {
            val hasResult = _state.value.barcodes.isNotEmpty() || _state.value.error != null
            if (hasResult || scanJob?.isActive == true) {
                imageProxy.close()
                return@launch
            }

            val generation = scanGeneration
            val job = launch(start = CoroutineStart.UNDISPATCHED) {
                try {
                    val result = scanBarcodeUseCase(imageProxy)
                    if (generation != scanGeneration) return@launch

                    result.fold(
                        onSuccess = { barcodes ->
                            consecutiveFailures = 0
                            if (barcodes.isNotEmpty()) {
                                _state.update { it.copy(barcodes = barcodes, error = null) }
                            }
                        },
                        onFailure = { throwable ->
                            if (throwable !is CancellationException) {
                                Log.e(logTag, "Error al escanear el código", throwable)
                                consecutiveFailures++
                                if (consecutiveFailures >= maxConsecutiveFailures) {
                                    _state.update {
                                        it.copy(
                                            error = "No se pudo leer el código. Inténtalo de nuevo."
                                        )
                                    }
                                }
                            }
                        }
                    )
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    if (generation == scanGeneration) {
                        _state.update {
                            it.copy(
                                error = e.message
                                    ?: "No se pudo leer el código. Inténtalo de nuevo."
                            )
                        }
                    }
                }
            }
            scanJob = job
            job.invokeOnCompletion {
                if (scanJob === job) scanJob = null
            }
        }
    }

    private fun resetScanner() {
        scanGeneration++
        consecutiveFailures = 0
        _state.update { it.copy(barcodes = emptyList(), error = null) }
    }

    override fun onCleared() {
        super.onCleared()
        scanGeneration++
        scanJob?.cancel()
        scanJob = null
        scanBarcodeUseCase.close()
    }
}
