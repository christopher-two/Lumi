package org.christophertwo.qr.generator.domain.repository

import kotlinx.coroutines.flow.Flow
import org.christophertwo.qr.generator.domain.model.QrContentResponse

interface QrGenerationRepository {
    /**
     * Convierte una instrucción en lenguaje natural en un objeto estructurado para generar un QR.
     */
    fun generateQrContent(prompt: String): Flow<Result<QrContentResponse>>
}
