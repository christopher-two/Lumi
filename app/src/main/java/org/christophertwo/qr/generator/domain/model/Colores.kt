package org.christophertwo.qr.generator.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Define los colores de fondo y principal del QR.
 */
@Serializable
data class Colores(
    @SerialName("fondo")
    val fondo: String = "#FFFFFF",

    @SerialName("principal")
    val principal: Principal
)
