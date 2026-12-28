package org.christophertwo.qr.generator.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.serialization.json.Json
import org.christophertwo.qr.generator.data.remote.GeminiQrRemoteDataSource
import org.christophertwo.qr.generator.domain.model.QrContentResponse
import org.christophertwo.qr.generator.domain.repository.QrGenerationRepository

class QrGenerationRepositoryImpl(
    private val remoteDataSource: GeminiQrRemoteDataSource,
    private val json: Json
) : QrGenerationRepository {

    override fun generateQrContent(prompt: String): Flow<Result<QrContentResponse>> = flow {
        remoteDataSource.generateResponse(prompt).fold(
            onSuccess = { rawText ->
                val result = try {
                    Result.success(json.decodeFromString<QrContentResponse>(rawText))
                } catch (e: Exception) {
                    Result.failure<QrContentResponse>(e)
                }
                emit(result)
            },
            onFailure = { error ->
                emit(Result.failure(error))
            }
        )
    }.flowOn(Dispatchers.IO)
}
