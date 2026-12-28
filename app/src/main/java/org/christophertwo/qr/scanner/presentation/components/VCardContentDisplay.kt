package org.christophertwo.qr.scanner.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.christophertwo.qr.core.common.content.ContentParser

@Composable
fun VCardContentDisplay(content: String) {
    val vCardData = ContentParser.parseVCard(content)
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        vCardData.forEach { (label, value) ->
            if (value.isNotBlank()) {
                Row {
                    Text(
                        text = "$label: ",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = value,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
