package org.christophertwo.qr.generator.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * Contenedor para los datos principales del QR, incluyendo su tipo y la data estructurada.
 */
@Serializable
data class Contenido(
    @SerialName("tipo")
    val tipo: String,

    // Se usa JsonElement porque la estructura de 'data' es dinámica.
    @SerialName("data")
    val data: JsonElement
)
