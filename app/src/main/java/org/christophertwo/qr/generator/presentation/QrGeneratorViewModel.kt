package org.christophertwo.qr.generator.presentation

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.christophertwo.qr.generator.domain.usecase.BuildQrPayloadUseCase
import org.christophertwo.qr.generator.domain.usecase.GenerateQrContentUseCase
import org.christophertwo.qr.generator.domain.usecase.SaveQrImageUseCase
import org.christophertwo.qr.generator.presentation.effect.QrGeneratorEffect
import org.christophertwo.qr.generator.presentation.effect.ShowSnackbarEffect
import org.christophertwo.qr.generator.presentation.intent.DownloadQrIntent
import org.christophertwo.qr.generator.presentation.intent.GenerateQrFromPromptIntent
import org.christophertwo.qr.generator.presentation.intent.QrGeneratorIntent
import org.christophertwo.qr.generator.presentation.state.QrGeneratorState

class QrGeneratorViewModel(
    private val generateQrContentUseCase: GenerateQrContentUseCase,
    private val buildQrPayloadUseCase: BuildQrPayloadUseCase,
    private val saveQrImageUseCase: SaveQrImageUseCase
) : ViewModel() {

    private val logTag = "QrGeneratorViewModel"

    private val _state = MutableStateFlow(QrGeneratorState())
    val state = _state.asStateFlow()

    private val _effect = Channel<QrGeneratorEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: QrGeneratorIntent) {
        when (intent) {
            is GenerateQrFromPromptIntent -> generateQr(intent.prompt)
            is DownloadQrIntent -> downloadQr(intent.bitmap)
        }
    }

    private fun generateQr(prompt: String) {
        _state.update {
            it.copy(
                isLoading = true,
                error = null,
                finalQrString = "",
                qrResponse = null
            )
        }

        generateQrContentUseCase(prompt)
            .onEach { result ->
                Log.d(logTag, "Received result: $result")

                result
                    .onSuccess { response ->
                        val finalString = buildQrPayloadUseCase(response)
                        _state.update {
                            it.copy(
                                isLoading = false,
                                qrResponse = response,
                                finalQrString = finalString,
                                error = null
                            )
                        }
                    }
                    .onFailure { error ->
                        val message = error.message ?: "Ocurrió un error desconocido"
                        _state.update {
                            it.copy(
                                isLoading = false,
                                error = message,
                                finalQrString = "",
                                qrResponse = null
                            )
                        }
                        _effect.send(ShowSnackbarEffect(message))
                    }
            }
            .launchIn(viewModelScope)
    }

    private fun downloadQr(bitmap: Bitmap) {
        viewModelScope.launch {
            val qrResponse = _state.value.qrResponse
            saveQrImageUseCase(
                qrBitmap = bitmap,
                qrResponse = qrResponse
            ).fold(
                onSuccess = {
                    _state.update { it.copy(error = null) }
                    _effect.send(ShowSnackbarEffect("QR guardado exitosamente"))
                },
                onFailure = { throwable ->
                    val message = throwable.message ?: "Error al guardar el QR"
                    _state.update { it.copy(error = message) }
                    _effect.send(ShowSnackbarEffect(message))
                    delay(3000)
                    _state.update {
                        if (it.error == message) it.copy(error = null) else it
                    }
                }
            )
        }
    }
}
