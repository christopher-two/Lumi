package org.christophertwo.qr.core.common.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.widget.Toast

object ContentOpener {
    fun open(context: Context, target: String) {
        val trimmed = target.trim()
        val normalizedTarget = when {
            trimmed.startsWith("phone:", ignoreCase = true) -> "tel:${trimmed.substring(6)}"
            else -> trimmed
        }
        val uriString = when {
            normalizedTarget.startsWith("http://", ignoreCase = true) ||
                normalizedTarget.startsWith("https://", ignoreCase = true) ||
                normalizedTarget.startsWith("tel:", ignoreCase = true) ||
                normalizedTarget.startsWith("sms:", ignoreCase = true) ||
                normalizedTarget.startsWith("smsto:", ignoreCase = true) ||
                normalizedTarget.startsWith("mailto:", ignoreCase = true) ||
                normalizedTarget.startsWith("geo:", ignoreCase = true) -> normalizedTarget

            normalizedTarget.startsWith("www.", ignoreCase = true) -> "https://$normalizedTarget"
            !normalizedTarget.contains(":") && normalizedTarget.contains(".") -> "https://$normalizedTarget"
            else -> normalizedTarget
        }

        val uri = Uri.parse(uriString)
        val intent = when {
            normalizedTarget.startsWith("mailto:", ignoreCase = true) ||
                normalizedTarget.startsWith("sms:", ignoreCase = true) ||
                normalizedTarget.startsWith("smsto:", ignoreCase = true) ->
                Intent(Intent.ACTION_SENDTO, uri)

            normalizedTarget.startsWith("tel:", ignoreCase = true) ->
                Intent(Intent.ACTION_DIAL, uri)

            else -> Intent(Intent.ACTION_VIEW, uri)
        }

        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                context,
                "No hay una aplicación disponible para abrir este contenido",
                Toast.LENGTH_SHORT
            ).show()
        } catch (e: Exception) {
            Toast.makeText(
                context,
                "No se pudo abrir el contenido",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun openAppSettings(context: Context) {
        try {
            val intent = Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.fromParts("package", context.packageName, null)
            )
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "No se pudieron abrir los ajustes", Toast.LENGTH_SHORT).show()
        }
    }
}
