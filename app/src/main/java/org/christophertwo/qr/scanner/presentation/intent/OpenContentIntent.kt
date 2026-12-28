package org.christophertwo.qr.scanner.presentation.intent

data class OpenContentIntent(
    val target: String
) : QrScannerIntent
