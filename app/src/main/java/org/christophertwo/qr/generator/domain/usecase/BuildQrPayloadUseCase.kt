package org.christophertwo.qr.generator.domain.usecase

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonPrimitive
import org.christophertwo.qr.generator.domain.model.QrContentResponse

class BuildQrPayloadUseCase {

    operator fun invoke(response: QrContentResponse): String {
        val data = response.contenido.data
        return when (response.contenido.tipo) {
            "texto_plano" -> data.asDataText()

            "vcard" -> {
                val dataObj = data.asDataObject()
                val nombre = dataObj["nombre"]?.jsonPrimitive?.contentOrNull ?: ""
                val apellido = dataObj["apellido"]?.jsonPrimitive?.contentOrNull ?: ""
                val telefono = dataObj["telefono"]?.jsonPrimitive?.contentOrNull ?: ""
                val email = dataObj["email"]?.jsonPrimitive?.contentOrNull ?: ""
                val organizacion = dataObj["organizacion"]?.jsonPrimitive?.contentOrNull ?: ""
                val url = dataObj["url"]?.jsonPrimitive?.contentOrNull ?: ""

                buildString {
                    append("BEGIN:VCARD\n")
                    append("VERSION:3.0\n")
                    append("N:$apellido;$nombre\n")
                    append("FN:$nombre $apellido\n")
                    if (telefono.isNotEmpty()) append("TEL;TYPE=CELL:$telefono\n")
                    if (email.isNotEmpty()) append("EMAIL:$email\n")
                    if (organizacion.isNotEmpty()) append("ORG:$organizacion\n")
                    if (url.isNotEmpty()) append("URL:$url\n")
                    append("END:VCARD")
                }
            }

            "wifi" -> {
                val dataObj = data.asDataObject()
                val ssid = dataObj["ssid"]?.jsonPrimitive?.content ?: ""
                val password = dataObj["password"]?.jsonPrimitive?.contentOrNull ?: ""
                val security = dataObj["tipo_seguridad"]?.jsonPrimitive?.contentOrNull ?: "WPA"
                "WIFI:T:$security;S:$ssid;P:$password;;"
            }

            "geolocalizacion" -> {
                val dataObj = data.asDataObject()
                val latitud = dataObj["latitud"]?.jsonPrimitive?.content ?: ""
                val longitud = dataObj["longitud"]?.jsonPrimitive?.content ?: ""
                "geo:$latitud,$longitud"
            }

            "evento_calendario" -> {
                val dataObj = data.asDataObject()
                val titulo = dataObj["titulo"]?.jsonPrimitive?.contentOrNull ?: ""
                val ubicacion = dataObj["ubicacion"]?.jsonPrimitive?.contentOrNull ?: ""
                val descripcion = dataObj["descripcion"]?.jsonPrimitive?.contentOrNull ?: ""
                val fechaInicio = dataObj["fecha_inicio"]?.jsonPrimitive?.contentOrNull ?: ""
                val fechaFin = dataObj["fecha_fin"]?.jsonPrimitive?.contentOrNull ?: ""

                buildString {
                    append("BEGIN:VEVENT\n")
                    append("SUMMARY:$titulo\n")
                    if (ubicacion.isNotEmpty()) append("LOCATION:$ubicacion\n")
                    if (descripcion.isNotEmpty()) append("DESCRIPTION:$descripcion\n")
                    if (fechaInicio.isNotEmpty()) append("DTSTART:$fechaInicio\n")
                    if (fechaFin.isNotEmpty()) append("DTEND:$fechaFin\n")
                    append("END:VEVENT")
                }
            }

            "email" -> {
                val dataObj = data.asDataObject()
                val destinatario = dataObj["destinatario"]?.jsonPrimitive?.contentOrNull ?: ""
                val asunto = dataObj["asunto"]?.jsonPrimitive?.contentOrNull ?: ""
                val cuerpo = dataObj["cuerpo"]?.jsonPrimitive?.contentOrNull ?: ""
                "mailto:$destinatario?subject=$asunto&body=$cuerpo"
            }

            "sms" -> {
                val dataObj = data.asDataObject()
                val numero = dataObj["numero"]?.jsonPrimitive?.contentOrNull ?: ""
                val mensaje = dataObj["mensaje"]?.jsonPrimitive?.contentOrNull ?: ""
                "smsto:$numero:$mensaje"
            }

            "json", "markdown", "codigo" -> data.asDataText()

            else -> data.asDataText()
        }
    }

    private fun JsonElement.asDataObject(): JsonObject {
        return when (this) {
            is JsonObject -> this
            is JsonPrimitive -> if (isString) {
                runCatching { Json.parseToJsonElement(content) }
                    .getOrNull() as? JsonObject ?: JsonObject(emptyMap())
            } else {
                JsonObject(emptyMap())
            }

            else -> JsonObject(emptyMap())
        }
    }

    private fun JsonElement.asDataText(): String {
        return when (this) {
            is JsonPrimitive -> content
            else -> toString()
        }
    }
}
