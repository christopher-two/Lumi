package org.christophertwo.qr.generator.data.remote

import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.Schema
import com.google.ai.client.generativeai.type.generationConfig
import org.christophertwo.qr.BuildConfig

class GeminiQrRemoteDataSource {

    private val modelName = BuildConfig.GEMINI_MODEL

    private val jsonSchema = Schema.obj(
        name = "QrContentResponse",
        description = "Respuesta estructurada para generar un código QR",
        Schema.obj(
            name = "contenido",
            description = "Contenido del código QR",
            Schema.enum(
                name = "tipo",
                description = "Formato del contenido",
                values = listOf(
                    "texto_plano",
                    "vcard",
                    "wifi",
                    "geolocalizacion",
                    "evento_calendario",
                    "json",
                    "markdown",
                    "codigo",
                    "email",
                    "sms"
                )
            ),
            Schema.str(
                name = "data",
                description = "Datos del contenido. Para texto_plano, json, markdown y codigo es el contenido como texto. Para vcard, wifi, geolocalizacion, evento_calendario, email y sms es un objeto JSON serializado como string."
            )
        ),
        Schema.enum(
            name = "nivel_de_correccion",
            description = "Tolerancia a errores del código QR",
            values = listOf("L", "M", "Q", "H")
        ),
        Schema.obj(
            name = "colores",
            description = "Colores del código QR",
            Schema.str(
                name = "fondo",
                description = "Color de fondo en formato hexadecimal, por ejemplo #FFFFFF"
            ),
            Schema.obj(
                name = "principal",
                description = "Color principal del código QR",
                Schema.enum(
                    name = "tipo",
                    description = "Tipo de color principal",
                    values = listOf("solido", "gradiente")
                ),
                Schema.arr(
                    name = "valores",
                    description = "Colores en formato hexadecimal del color principal",
                    items = Schema.str(
                        name = "color",
                        description = "Color en formato hexadecimal, por ejemplo #000000"
                    )
                )
            )
        ),
        Schema.enum(
            name = "estilo",
            description = "Forma de los módulos del código QR",
            values = listOf("cuadrados", "redondeado", "puntos")
        )
    )

    private val model by lazy {
        GenerativeModel(
            modelName = modelName,
            apiKey = BuildConfig.GEMINI_API_KEY,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = jsonSchema
            }
        )
    }

    suspend fun generateResponse(userRequest: String): Result<String> {
        if (BuildConfig.GEMINI_API_KEY.isBlank()) {
            return Result.failure(Exception("No se configuró la API key de Gemini (gemini.key)."))
        }

        return try {
            val fullPrompt = buildPrompt(userRequest)
            val response = model.generateContent(fullPrompt)
            val rawText = response.text
            if (rawText.isNullOrBlank()) {
                Result.failure(Exception("La respuesta de la IA estaba vacía."))
            } else {
                Result.success(rawText)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun buildPrompt(userRequest: String): String {
        return """
Eres un asistente experto en análisis de contenido y diseño de códigos QR. Tu tarea es analizar la solicitud de un usuario y convertirla en un objeto JSON válido que una aplicación usará para generar el código QR.

### REGLAS ESTRICTAS:
1. **SOLO JSON:** Tu respuesta DEBE ser únicamente el objeto JSON. No incluyas explicaciones, saludos, ni texto adicional.
2. **INFERENCIA INTELIGENTE:** Analiza el texto del usuario para inferir todos los valores. Si el usuario no especifica un parámetro, utiliza los valores por defecto.
3. **ESTRUCTURA FIJA:** El JSON debe seguir siempre la estructura definida.

### ESTRUCTURA JSON REQUERIDA:

{
  "contenido": {
    "tipo": "string",
    "data": "string"
  },
  "nivel_de_correccion": "string",
  "colores": {
    "fondo": "string",
    "principal": {
      "tipo": "string",
      "valores": []
    }
  },
  "estilo": "string"
}

### CAMPOS:

* `contenido.tipo`: Formato del contenido. Valores posibles: "texto_plano", "vcard", "wifi", "geolocalizacion", "evento_calendario", "json", "markdown", "codigo", "email", "sms". Por defecto: "texto_plano".
* `contenido.data`: Datos del contenido. Siempre es un string. Para "texto_plano", "json", "markdown" y "codigo" contiene el contenido directamente. Para "vcard", "wifi", "geolocalizacion", "evento_calendario", "email" y "sms" contiene un objeto JSON serializado como string.
* `nivel_de_correccion`: Tolerancia a errores. Valores: "L", "M", "Q", "H". Por defecto: "Q".
* `colores.fondo`: Color de fondo en hexadecimal. Por defecto: "#FFFFFF".
* `colores.principal.tipo`: "solido" o "gradiente". Por defecto: "solido".
* `colores.principal.valores`: Array de colores en hexadecimal. Por defecto: ["#000000"].
* `estilo`: Forma de los módulos. Valores: "cuadrados", "redondeado", "puntos". Por defecto: "cuadrados".

### ESTRUCTURAS PARA `contenido.data` (como string JSON cuando es objeto):

* **texto_plano**: data es un string con el texto.
* **vcard**: data es un string JSON con campos: nombre, apellido, telefono, email, organizacion, url.
* **wifi**: data es un string JSON con campos: ssid, password, tipo_seguridad (WPA/WEP/nopass).
* **geolocalizacion**: data es un string JSON con campos: latitud, longitud.
* **evento_calendario**: data es un string JSON con campos: titulo, ubicacion, descripcion, fecha_inicio, fecha_fin.
* **json**: data es un string con el JSON válido.
* **markdown**: data es un string con formato Markdown.
* **codigo**: data es un string JSON con campos: lenguaje, codigo.
* **email**: data es un string JSON con campos: destinatario, asunto, cuerpo.
* **sms**: data es un string JSON con campos: numero, mensaje.

### SOLICITUD DEL USUARIO:
$userRequest
        """.trimIndent()
    }
}
