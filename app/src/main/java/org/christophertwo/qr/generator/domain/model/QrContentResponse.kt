package org.christophertwo.qr.generator.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Representa la estructura completa del JSON devuelto por la IA.
 */
@Serializable
data class QrContentResponse(
    @SerialName("contenido")
    val contenido: Contenido,

    @SerialName("nivel_de_correccion")
    val nivelDeCorreccion: String = "Q",

    @SerialName("colores")
    val colores: Colores,

    @SerialName("estilo")
    val estilo: String = "cuadrados"
)
