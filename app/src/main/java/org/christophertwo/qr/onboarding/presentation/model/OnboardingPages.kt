package org.christophertwo.qr.onboarding.presentation.model

import org.christophertwo.qr.R

object OnboardingPages {
    val items = listOf(
        OnboardingPage(
            title = "Escanea al instante",
            description = "Apunta tu cámara a cualquier código QR o de barras y obtén el resultado en segundos.",
            iconRes = R.drawable.outline_qr_code_scanner_24
        ),
        OnboardingPage(
            title = "Crea con inteligencia artificial",
            description = "Describe el código QR que imaginas y Lumi lo diseñará con los colores y el estilo que pidas.",
            iconRes = R.drawable.baseline_create_24
        ),
        OnboardingPage(
            title = "Guarda y comparte",
            description = "Descarga tus códigos QR directamente en tu galería para compartirlos donde quieras.",
            iconRes = R.drawable.baseline_download_24
        )
    )
}
