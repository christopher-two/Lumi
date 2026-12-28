package org.christophertwo.qr.generator.domain.usecase

import kotlinx.coroutines.flow.Flow
import org.christophertwo.qr.generator.domain.model.QrContentResponse
import org.christophertwo.qr.generator.domain.repository.QrGenerationRepository

class GenerateQrContentUseCase(
    private val repository: QrGenerationRepository
) {
    operator fun invoke(prompt: String): Flow<Result<QrContentResponse>> {
        return repository.generateQrContent(prompt)
    }
}
