package org.christophertwo.qr.scanner.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ScannerHintText(
    modifier: Modifier = Modifier
) {
    Text(
        text = "Coloca el código dentro del recuadro",
        color = Color.White,
        style = MaterialTheme.typography.bodyMedium,
        modifier = modifier
            .navigationBarsPadding()
            .padding(bottom = 32.dp)
            .background(
                color = Color.Black.copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 16.dp, vertical = 8.dp)
    )
}
