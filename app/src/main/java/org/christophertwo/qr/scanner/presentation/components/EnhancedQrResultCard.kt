package org.christophertwo.qr.scanner.presentation.components

import android.content.ClipData
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.christophertwo.qr.core.common.content.ContentTypeDetector
import org.christophertwo.qr.scanner.presentation.intent.QrScannerIntent
import org.christophertwo.qr.scanner.presentation.intent.ResetScannerIntent
import org.christophertwo.qr.scanner.presentation.state.QrScannerState

@Composable
fun EnhancedQrResultCard(
    state: QrScannerState,
    onIntent: (QrScannerIntent) -> Unit,
    onNavigateToUrl: (String) -> Unit
) {
    val clipboardManager = LocalClipboard.current
    val clipboardScope = rememberCoroutineScope()
    var showCopiedMessage by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth(0.95f)
            .fillMaxHeight(0.8f)
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header con icono de cerrar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Código Detectado",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )

                IconButton(
                    onClick = { onIntent(ResetScannerIntent) },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        painter = painterResource(android.R.drawable.ic_menu_close_clear_cancel),
                        contentDescription = "Cerrar",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Contenido del QR con formato enriquecido
            state.barcodes.forEach { barcode ->
                val content = barcode.rawValue
                val contentType = ContentTypeDetector.detect(content)

                // Chip del tipo de contenido
                AssistChip(
                    onClick = {},
                    label = {
                        Text(
                            text = contentType.displayName,
                            style = MaterialTheme.typography.labelSmall
                        )
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(contentType.iconRes),
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Card del contenido con formato enriquecido
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        SelectionContainer {
                            EnhancedContentDisplay(
                                content = content,
                                contentType = contentType
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Botones de acción basados en el tipo de contenido
                EnhancedContentActionButtons(
                    content = content,
                    contentType = contentType,
                    onCopy = {
                        val clipboardEntry = ClipData.newPlainText("QR Code", content)
                        clipboardScope.launch {
                            clipboardManager.setClipEntry(ClipEntry(clipboardEntry))
                        }
                        showCopiedMessage = true
                    },
                    onNavigateToUrl = { url ->
                        onNavigateToUrl(url)
                        onIntent(ResetScannerIntent)
                    }
                )
            }

            // Mensaje de error si existe
            state.error?.let { error ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = error,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    )
                }
            }
        }
    }

    // Snackbar para mostrar mensaje de copiado
    if (showCopiedMessage) {
        LaunchedEffect(showCopiedMessage) {
            delay(2000)
            showCopiedMessage = false
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.inverseSurface
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Copiado al portapapeles",
                    color = MaterialTheme.colorScheme.inverseOnSurface,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    }
}
