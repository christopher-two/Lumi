package org.christophertwo.qr.generator.presentation.intent

data class GenerateQrFromPromptIntent(
    val prompt: String
) : QrGeneratorIntent
