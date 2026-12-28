package org.christophertwo.qr.scanner.presentation.components

import android.util.Log
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import java.util.concurrent.Executors

/**
 * Muestra la vista previa de la cámara y entrega cada frame a [onImageProxy]
 * mediante CameraX + ImageAnalysis.
 *
 * Los frames se entregan cumpliendo la estrategia KEEP_ONLY_LATEST, por lo que
 * quien reciba el [ImageProxy] debe cerrarlo cuando termine de procesarlo.
 */
@Composable
fun CameraPreview(
    modifier: Modifier = Modifier,
    cameraSelector: CameraSelector = CameraSelector.DEFAULT_BACK_CAMERA,
    onImageProxy: (ImageProxy) -> Unit,
    onError: (Throwable) -> Unit = {}
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentOnImageProxy by rememberUpdatedState(onImageProxy)
    val currentOnError by rememberUpdatedState(onError)

    val previewView = remember(context) {
        PreviewView(context).apply {
            scaleType = PreviewView.ScaleType.FILL_CENTER
            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
        }
    }

    DisposableEffect(lifecycleOwner, cameraSelector, previewView) {
        var isActive = true
        var cameraProvider: ProcessCameraProvider? = null
        var imageAnalysis: ImageAnalysis? = null
        val cameraExecutor = Executors.newSingleThreadExecutor()

        val future = ProcessCameraProvider.getInstance(context)
        future.addListener(
            {
                if (!isActive) return@addListener

                try {
                    val provider = future.get()
                    cameraProvider = provider

                    val preview = Preview.Builder()
                        .build()
                        .also { it.surfaceProvider = previewView.surfaceProvider }

                    val analysis = ImageAnalysis.Builder()
                        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                        .build()
                        .also { analyzerUseCase ->
                            analyzerUseCase.setAnalyzer(cameraExecutor) { imageProxy ->
                                if (!isActive) {
                                    imageProxy.close()
                                    return@setAnalyzer
                                }
                                try {
                                    currentOnImageProxy(imageProxy)
                                } catch (e: Exception) {
                                    Log.e("CameraPreview", "Error al procesar el frame", e)
                                    imageProxy.close()
                                }
                            }
                        }
                    imageAnalysis = analysis

                    provider.unbindAll()
                    provider.bindToLifecycle(
                        lifecycleOwner,
                        cameraSelector,
                        preview,
                        analysis
                    )
                } catch (e: Exception) {
                    Log.e("CameraPreview", "Error al iniciar la cámara", e)
                    if (isActive) currentOnError(e)
                }
            },
            ContextCompat.getMainExecutor(context)
        )

        onDispose {
            isActive = false
            try {
                imageAnalysis?.clearAnalyzer()
                cameraProvider?.unbindAll()
            } catch (e: Exception) {
                Log.w("CameraPreview", "Error al liberar la cámara", e)
            }
            cameraExecutor.shutdown()
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { previewView }
    )
}
