package org.christophertwo.qr.generator.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Define el color principal, que puede ser un color sólido o un gradiente.
 */
@Serializable
data class Principal(
    @SerialName("tipo")
    val tipo: String = "solido",

    @SerialName("valores")
    val valores: List<String> = listOf("#000000")
)
