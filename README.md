# Lumi

<p align="center">
  <img src="onboarding.png" alt="Onboarding de Lumi" width="260"/>
  <img src="generator.png" alt="Generador de códigos QR de Lumi" width="260"/>
  <img src="scanner.png" alt="Escáner de Lumi" width="260"/>
</p>

<p align="center">
  <a href="https://github.com/christopher-two/Lumi/releases/latest">
    <img src="https://img.shields.io/badge/Descargar%20APK-GitHub%20Release-brightgreen?style=for-the-badge&logo=android&logoColor=white" alt="Descargar APK desde GitHub Releases"/>
  </a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/versi%C3%B3n-1.0.0-blue?style=for-the-badge" alt="Versión 1.0.0"/>
  <img src="https://img.shields.io/badge/estado-finalizado%20%2F%20sin%20soporte-black?style=for-the-badge" alt="Proyecto finalizado sin soporte"/>
  <img src="https://img.shields.io/badge/licencia-MIT-green?style=for-the-badge" alt="Licencia MIT"/>
  <img src="https://img.shields.io/badge/Android-12%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android 12 o superior"/>
</p>

> [!IMPORTANT]
> **Proyecto finalizado — versión 1.0.0.** Lumi está completamente terminado. Este repositorio **no recibirá más actualizaciones, correcciones, mantenimiento ni soporte**. Se distribuye tal cual, como versión final y estable.

## Tabla de contenido

- [Descripción](#descripción)
- [Estado del proyecto y soporte](#estado-del-proyecto-y-soporte)
- [Características](#características)
- [Tecnologías utilizadas](#tecnologías-utilizadas)
- [Arquitectura](#arquitectura)
- [Requisitos del sistema](#requisitos-del-sistema)
- [Descarga e instalación](#descarga-e-instalación)
- [Compilación local](#compilación-local)
- [Configuración de Gemini](#configuración-de-gemini)
- [Cómo funciona](#cómo-funciona)
- [Permisos de la aplicación](#permisos-de-la-aplicación)
- [Privacidad y tratamiento de datos](#privacidad-y-tratamiento-de-datos)
- [Seguridad](#seguridad)
- [Pruebas](#pruebas)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Historial de versiones](#historial-de-versiones)
- [Licencia](#licencia)
- [Licencias de terceros y marcas registradas](#licencias-de-terceros-y-marcas-registradas)
- [Descargo de responsabilidad](#descargo-de-responsabilidad)
- [Autor y contacto](#autor-y-contacto)

## Descripción

**Lumi** es una aplicación Android para escanear y generar códigos QR y de barras. Está construida con Kotlin y Jetpack Compose, sigue una arquitectura limpia por features con patrón MVI y utiliza la API de Gemini para convertir instrucciones en lenguaje natural en códigos QR personalizados con colores y estilos definidos por el usuario.

La aplicación no requiere cuentas ni inicio de sesión: la primera vez muestra un onboarding local que, una vez completado o saltado, no vuelve a aparecer. No utiliza Firebase, bases de datos remotas ni servicios de autenticación.

## Estado del proyecto y soporte

- **Versión final:** `1.0.0`
- **Estado:** completado y finalizado
- **Soporte:** ninguno; no se publicarán nuevas versiones ni parches
- **Mantenimiento:** inactivo
- **Contribuciones:** no se aceptan contribuciones ni solicitudes de cambios
- **Issues / Pull Requests:** no se atenderán

El código y el APK se ofrecen como referencia y para uso personal. Si necesitas modificarlo, puedes hacer un fork bajo los términos de la licencia MIT.

## Características

- **Onboarding inicial:** tres pasos introductorios que solo se muestran la primera vez. El estado se guarda localmente con DataStore.
- **Escáner de códigos:** escaneo en tiempo real con CameraX y ML Kit de códigos QR y de barras (`FORMAT_ALL_FORMATS`).
- **Resultados enriquecidos:** detección del tipo de contenido (URL, correo, teléfono, SMS, WiFi, contacto vCard, ubicación, JSON, Markdown, código o texto plano), visualización adaptada, copia al portapapeles y acciones para abrir enlaces, correos, teléfono, SMS o mapas.
- **Generador de códigos QR con IA:** describe el código que quieres en lenguaje natural y Gemini devuelve un esquema estructurado con contenido, colores, nivel de corrección y estilo.
- **Personalización visual:** soporte de colores sólidos o degradados y estilos de módulos cuadrados, redondeados o circulares mediante `qrose`.
- **Temas dinámicos:** esquemas de color generados con Material Kolor.
- **Descarga de códigos QR:** guarda el QR generado, con marca «Generado por Lumi», en la galería del dispositivo mediante MediaStore.
- **Interfaz moderna:** 100 % Jetpack Compose con Material 3.
- **Arquitectura mantenible:** Clean Architecture por features, MVI en presentación, inyección de dependencias con Koin y separación de interfaces de repositorio en `domain` e implementaciones en `data`.

## Tecnologías utilizadas

### Core

- **Kotlin 2.5.0**
- **Jetpack Compose** (Compose BOM `2026.12.00`) y **Material 3**
- **Kotlin Coroutines 1.11.0**
- **Kotlin Serialization 1.13.0**
- **Navigation Compose 2.10.2**
- **Lifecycle Runtime KTX 2.11.1**
- **Activity Compose 1.13.1**
- **DataStore Preferences 1.3.0**

### Inyección de dependencias

- **Koin 4.2.2** (`koin-android` y `koin-androidx-compose`)

### Inteligencia artificial

- **Google AI Client SDK para Android** (`com.google.ai.client.generativeai:generativeai:0.9.0`)
- Modelo por defecto: **`gemini-3.5-flash-lite`** (configurable en `gradle.properties`)

### Machine Learning y cámara

- **ML Kit Barcode Scanning 17.3.0**
- **CameraX 1.7.0** (`camera-core`, `camera-camera2`, `camera-lifecycle`, `camera-view`)
- **Accompanist Permissions 0.37.3**

### Interfaz y utilidades

- **Material Kolor 5.0.1**
- **qrose 1.3.1**

### Build

- **Android Gradle Plugin 9.5.3**
- **Gradle 9.9.4**
- **Compile SDK 37.1**, **Target SDK 37**, **Min SDK 31**
- **Java 17**

## Arquitectura

El proyecto está dividido por features. Cada feature contiene sus propias capas `data`, `domain` y `presentation`, y la capa de presentación sigue MVI (estado inmutable, intents y efectos one-shot).

```
app/src/main/java/org/christophertwo/qr/
├── core/                 # Utilidades, tema y componentes compartidos
├── onboarding/           # Feature de onboarding inicial
│   ├── data/             # Implementación con DataStore
│   ├── domain/           # Repositorio y casos de uso
│   └── presentation/     # Route, Screen, ViewModel, state, intent, effect y componentes
├── generator/            # Feature de generación de códigos QR
│   ├── data/             # Fuente remota Gemini, repositorios y guardado local
│   ├── domain/           # Modelos, repositorios y casos de uso
│   └── presentation/     # Route, Screen, ViewModel, state, intent, effect y componentes
├── scanner/              # Feature de escaneo
│   ├── data/             # Implementación con ML Kit
│   ├── domain/           # Modelos, repositorio y caso de uso
│   └── presentation/     # Route, Screen, ViewModel, state, intent, effect y componentes
├── di/                   # Módulos de Koin
└── presentation/         # Navegación de la aplicación
```

Principios aplicados:

- Los **ViewModels** dependen únicamente de casos de uso, nunca directamente de repositorios.
- Las **interfaces de repositorio** viven en `domain`; sus implementaciones viven en `data`.
- Cada archivo contiene una única clase, interfaz, objeto, estado, intent, efecto o componente.
- Los componentes de UI se organizan en carpetas `components` dentro de cada feature.
- La lógica de presentación no accede a Android/MediaStore directamente: el guardado de imágenes y la llamada a Gemini están aislados en la capa `data`.
- La navegación y la inyección de dependencias funcionan como composición de las features.

## Requisitos del sistema

### Para usar la app

- Android 12 (API 31) o superior
- Cámara trasera para escanear códigos
- Conexión a Internet para la generación con Gemini
- Espacio libre suficiente para guardar imágenes (solo si descargas QR)

### Para compilar

- Android Studio actualizado o Android SDK Platform 37.1 y Build Tools compatibles
- JDK 17 o superior
- Gradle Wrapper incluido en el repositorio (`./gradlew`)
- Una API key de Gemini para habilitar la generación con IA

## Descarga e instalación

La versión final está publicada en **GitHub Releases**:

- **Última versión:** [v1.0.0](https://github.com/christopher-two/Lumi/releases/tag/v1.0.0)
- **APK:** [`Lumi-v1.0.0.apk`](https://github.com/christopher-two/Lumi/releases/download/v1.0.0/Lumi-v1.0.0.apk)

Pasos de instalación:

1. Descarga el archivo `Lumi-v1.0.0.apk` desde la sección [Releases](https://github.com/christopher-two/Lumi/releases).
2. En el dispositivo Android, habilita la instalación de aplicaciones desde fuentes desconocidas para el navegador o gestor de archivos.
3. Abre el APK y confirma la instalación.
4. Concede el permiso de cámara cuando el escáner lo solicite.

> [!NOTE]
> El APK publicado en Releases se compiló con una API key de ejemplo (`TU_API_KEY_DE_GEMINI`), no con una clave real. Sirve para probar la interfaz, el onboarding y el escáner, pero **la generación con IA no funcionará** hasta que compiles tu propia versión: clona el repositorio, coloca tu API key real en `local.properties` (`gemini.key`) y vuelve a compilar. La clave **no se puede ingresar desde la interfaz de la app** (ver [Configuración de Gemini](#configuración-de-gemini)).

## Compilación local

1. Clona el repositorio:

   ```bash
   git clone https://github.com/christopher-two/Lumi.git
   cd Lumi
   ```

2. Crea o edita `local.properties` en la raíz del proyecto (este archivo está ignorado por Git y no se sube al repositorio):

   ```properties
   sdk.dir=/ruta/a/tu/Android/Sdk
   gemini.key=TU_API_KEY_DE_GEMINI
   ```

3. Compila la app:

   ```bash
   ./gradlew assembleDebug
   ```

   Para generar una build de release:

   ```bash
   ./gradlew assembleRelease
   ```

   Los APK se generan en `app/build/outputs/apk/debug/` y `app/build/outputs/apk/release/`.

4. Instala en un dispositivo conectado por ADB:

   ```bash
   ./gradlew installDebug
   ```

También puedes abrir el proyecto en Android Studio y ejecutarlo desde el botón **Run**.

## Configuración de Gemini

### API key

Obtén una API key en [Google AI Studio](https://aistudio.google.com/apikey) y colócala en `local.properties`:

```properties
gemini.key=TU_API_KEY_DE_GEMINI
```

`app/build.gradle.kts` la inyecta en `BuildConfig.GEMINI_API_KEY`. El archivo `local.properties` está en `.gitignore`, por lo que no debe subirse al repositorio.

La API key se configura únicamente en tiempo de compilación; la app no incluye una pantalla de ajustes para ingresarla en tiempo de ejecución. Cada persona que quiera usar la generación con IA debe compilar su propia versión con su clave.

Si la clave está vacía, la app muestra un error indicando que no se configuró la API key.

### Modelo de Gemini

El modelo por defecto se define en `gradle.properties`:

```properties
GEMINI_MODEL=gemini-3.5-flash-lite
```

Puedes cambiarlo editando `gradle.properties` o sobrescribiéndolo al compilar:

```bash
./gradlew assembleDebug -PGEMINI_MODEL=gemini-2.5-flash
```

El valor se inyecta en `BuildConfig.GEMINI_MODEL` y se usa al crear el modelo de generación.

## Cómo funciona

### Onboarding

Al abrir la app por primera vez se muestra un onboarding de tres pasos. Al pulsar **Siguiente** se avanza entre páginas y **Comenzar** (o **Saltar**) marca el onboarding como completado en DataStore. En aperturas posteriores se entra directamente al generador.

### Generación de códigos QR con IA

1. Escribe una descripción en lenguaje natural, por ejemplo:
   - `Un QR para mi sitio web https://ejemplo.com con puntos azules`
   - `Genera un QR con mi email contacto@ejemplo.com en color verde`
   - `Crea un código QR para mi red WiFi MiRed con contraseña 12345678`
2. La app envía la solicitud al modelo de Gemini configurado.
3. Gemini responde con un JSON estructurado que contiene el tipo de contenido, los datos, el nivel de corrección, los colores y el estilo.
4. La app valida y transforma ese JSON en el contenido final del código QR.
5. `qrose` dibuja el QR con los colores y la forma indicados.

Tipos de contenido soportados: `texto_plano`, `vcard`, `wifi`, `geolocalizacion`, `evento_calendario`, `json`, `markdown`, `codigo`, `email` y `sms`.

### Escaneo

1. Pulsa el botón del escáner en la esquina superior derecha del generador.
2. Concede el permiso de cámara (si se deniega, se muestra una pantalla para volver a solicitar el permiso o abrir los ajustes del sistema).
3. Apunta la cámara al código; el marco central es una guía visual.
4. ML Kit analiza los frames de CameraX en segundo plano y detecta códigos QR y de barras.
5. Al detectar un código, se muestra una tarjeta con el contenido detectado, acciones según el tipo de contenido y opciones para copiar o abrir el resultado.

### Descarga del QR

Cuando hay un QR generado, el botón de descarga captura el área renderizada como bitmap, añade un fondo y el texto «Generado por Lumi», y guarda una imagen PNG en `Pictures/LumiQR` mediante MediaStore.

## Permisos de la aplicación

| Permiso | Uso |
|---|---|
| `CAMERA` | Vista previa y análisis de códigos QR y de barras con CameraX/ML Kit |
| `INTERNET` | Comunicación con la API de Gemini para generar códigos QR |
| `ACCESS_NETWORK_STATE` | Consulta del estado de conectividad del dispositivo |
| `ACCESS_WIFI_STATE` | Declarado por la configuración de red de la app |
| `FLASHLIGHT` | Declarado para funciones de cámara/linterna del dispositivo |
| `READ_MEDIA_IMAGES` | Acceso a imágenes en dispositivos Android modernos |
| `READ_EXTERNAL_STORAGE` / `WRITE_EXTERNAL_STORAGE` | Compatibilidad limitada a Android 12 y anteriores (`maxSdkVersion=32`) |

La app solicita el permiso de cámara en tiempo de ejecución cuando abres el escáner.

## Privacidad y tratamiento de datos

- **Sin cuentas ni autenticación:** Lumi no solicita registro, correo, teléfono ni inicio de sesión.
- **Sin Firebase ni backend propio:** No hay Firebase Authentication, Firestore, bases de datos remotas ni servidores propios de Lumi.
- **Sin analítica, publicidad ni rastreo:** La app no integra SDKs de analítica, publicidad o perfilado.
- **Datos locales:** El único estado persistente de la app es el indicador de onboarding completado, almacenado localmente con DataStore.
- **Cámara:** Los frames se procesan localmente con ML Kit en el dispositivo; las imágenes de la cámara no se envían a servidores de Lumi.
- **Generación con IA:** El texto que escribes en el generador se envía directamente a la API de Gemini de Google para obtener la respuesta. Ese procesamiento está sujeto a los términos y la política de privacidad de Google.
- **Imágenes generadas:** Solo se guardan en tu galería cuando pulsas el botón de descarga.
- **API key:** La clave de Gemini se introduce localmente en `local.properties` al compilar y no forma parte del repositorio.

## Seguridad

- No subas `local.properties`, keystores ni API keys reales al repositorio.
- La API key se compila dentro de `BuildConfig.GEMINI_API_KEY`, por lo que puede ser extraída de un APK distribuido. Para distribuir una build pública, usa una clave restringida, con cuotas controladas y bajo tu responsabilidad.
- Si compartes el APK, hazlo desde la sección de Releases y verifica su origen.
- Al ser un proyecto finalizado, no se publicarán parches de seguridad. Revisa las dependencias y la configuración antes de reutilizar el código.

## Pruebas

El proyecto incluye tareas estándar de Gradle para comprobar la compilación y ejecutar las pruebas:

```bash
./gradlew testDebugUnitTest
./gradlew compileDebugAndroidTestKotlin
./gradlew assembleDebug
./gradlew assembleRelease
```

En la versión `1.0.0` estas tareas finalizan correctamente.

## Estructura del proyecto

```
.
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/org/christophertwo/qr/
│       │   │   ├── core/
│       │   │   ├── generator/
│       │   │   ├── onboarding/
│       │   │   ├── scanner/
│       │   │   ├── di/
│       │   │   ├── presentation/navigation/
│       │   │   ├── MainActivity.kt
│       │   │   └── MainApplication.kt
│       │   └── res/
│       ├── test/
│       └── androidTest/
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── local.properties              # Ignorado por Git; configuración local
├── LICENSE
├── README.md
├── onboarding.png
├── generator.png
└── scanner.png
```

> Nota: `google-services.json` no es necesario y no se incluye en el repositorio; la app no usa Firebase.

## Historial de versiones

### v1.0.0 — Versión final (28 de diciembre de 2026)

- Primera y última versión estable de Lumi.
- Onboarding local de tres pasos con persistencia en DataStore.
- Eliminación completa del inicio de sesión y de Firebase Authentication/sesión.
- Migración de Firebase AI a Google AI Client SDK para Android, con API key directa de Gemini.
- Modelo de Gemini configurable mediante `GEMINI_MODEL`; valor por defecto `gemini-3.5-flash-lite`.
- Escáner con CameraX y ML Kit corregido: cierre seguro de `ImageProxy`, procesamiento secuencial, manejo de errores y permisos, acciones sobre resultados y navegación desde el generador.
- Refactorización completa a Clean Architecture por features con MVI en presentación.
- Limpieza de dependencias, recursos y archivos sin uso.
- Actualización de Gradle, Android Gradle Plugin, Kotlin y dependencias principales.
- Documentación completa, capturas actualizadas y publicación del APK en GitHub Releases.
- **Fin del soporte:** no habrá versiones posteriores.

## Licencia

Este proyecto está licenciado bajo la **Licencia MIT**. Consulta el archivo [LICENSE](LICENSE) para el texto completo.

```
MIT License

Copyright (c) 2024 Christopher

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

## Licencias de terceros y marcas registradas

- Lumi utiliza bibliotecas y SDKs de terceros (AndroidX, Jetpack Compose, Kotlin, Coroutines, Koin, CameraX, ML Kit, Google AI Client SDK, Material Kolor, qrose, DataStore, entre otras). Cada componente conserva su propia licencia y avisos de copyright; consulta los repositorios y términos oficiales de cada proyecto.
- **Android**, **Google**, **Gemini**, **ML Kit** y **Google AI Studio** son marcas registradas de Google LLC.
- **Kotlin** es una marca de JetBrains s.r.o.
- El resto de marcas y nombres comerciales pertenecen a sus respectivos propietarios.
- Lumi es un proyecto independiente y no está afiliado, patrocinado ni respaldado por Google, JetBrains ni ninguna de las empresas propietarias de las tecnologías utilizadas.

## Descargo de responsabilidad

El software se proporciona **«tal cual»**, sin garantías de ningún tipo, expresas o implícitas, incluyendo, entre otras, garantías de comerciabilidad, idoneidad para un fin particular y no infracción. Los autores no serán responsables de reclamaciones, daños u otras responsabilidades derivadas del uso del software o de la API de Gemini.

El usuario es responsable del uso que haga de la aplicación, de los códigos QR que escanee o genere, del contenido que envíe a la API de Gemini y del cumplimiento de los términos de servicio y políticas de privacidad de los servicios de terceros que utilice.

## Autor y contacto

**Christopher Two**

- GitHub: [@christopher-two](https://github.com/christopher-two)
- Repositorio: [christopher-two/Lumi](https://github.com/christopher-two/Lumi)

---

<p align="center">Hecho con Kotlin y Jetpack Compose · Versión final 1.0.0</p>
