package org.christophertwo.qr.scanner.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.christophertwo.qr.R
import org.christophertwo.qr.core.common.content.EnhancedContentType

@Composable
fun EnhancedContentActionButtons(
    content: String,
    contentType: EnhancedContentType,
    onCopy: () -> Unit,
    onNavigateToUrl: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(
            onClick = onCopy,
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                painter = painterResource(R.drawable.content_copy_24dp_e3e3e3_fill0_wght400_grad0_opsz24),
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Copiar")
        }

        when (contentType) {
            EnhancedContentType.URL -> {
                ActionIconButton(
                    onClick = { onNavigateToUrl(content) },
                    painter = painterResource(R.drawable.call_made_24dp_e3e3e3_fill0_wght400_grad0_opsz24),
                    text = "Abrir",
                    modifier = Modifier.weight(1f)
                )
            }

            EnhancedContentType.EMAIL -> {
                ActionIconButton(
                    onClick = { onNavigateToUrl(content) },
                    painter = painterResource(R.drawable.outline_mail_24),
                    text = "Enviar",
                    modifier = Modifier.weight(1f)
                )
            }

            EnhancedContentType.PHONE -> {
                val dialTarget = when {
                    content.startsWith("tel:", ignoreCase = true) -> content
                    content.startsWith("phone:", ignoreCase = true) -> "tel:${content.substringAfter("phone:")}"
                    else -> "tel:$content"
                }
                ActionIconButton(
                    onClick = { onNavigateToUrl(dialTarget) },
                    painter = painterResource(R.drawable.outline_phone_enabled_24),
                    text = "Llamar",
                    modifier = Modifier.weight(1f)
                )
            }

            EnhancedContentType.SMS -> {
                ActionIconButton(
                    onClick = { onNavigateToUrl(content) },
                    painter = painterResource(R.drawable.outline_sms_24),
                    text = "Enviar",
                    modifier = Modifier.weight(1f)
                )
            }

            EnhancedContentType.LOCATION -> {
                ActionIconButton(
                    onClick = { onNavigateToUrl(content) },
                    painter = painterResource(R.drawable.outline_location_on_24),
                    text = "Ver mapa",
                    modifier = Modifier.weight(1f)
                )
            }

            else -> {
                // Para otros tipos, solo mostrar el botón copiar
            }
        }
    }
}
