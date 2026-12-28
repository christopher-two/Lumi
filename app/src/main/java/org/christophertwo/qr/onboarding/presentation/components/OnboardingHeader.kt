package org.christophertwo.qr.onboarding.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.christophertwo.qr.R

@Composable
fun OnboardingHeader(
    isLastPage: Boolean,
    isCompleting: Boolean,
    onSkip: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_logo_two),
            contentDescription = "Lumi",
            tint = colorScheme.onBackground,
            modifier = Modifier.size(40.dp)
        )
        if (!isLastPage) {
            TextButton(
                onClick = onSkip,
                enabled = !isCompleting
            ) {
                Text(
                    text = "Saltar",
                    color = colorScheme.onBackground
                )
            }
        } else {
            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}
