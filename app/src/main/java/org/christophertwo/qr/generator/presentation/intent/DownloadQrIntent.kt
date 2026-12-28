package org.christophertwo.qr.generator.presentation.intent

import android.graphics.Bitmap

data class DownloadQrIntent(
    val bitmap: Bitmap
) : QrGeneratorIntent
