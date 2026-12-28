package org.christophertwo.qr.generator.presentation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.christophertwo.qr.generator.presentation.effect.ShowSnackbarEffect

@Composable
fun QrGeneratorRoute(
    viewModel: QrGeneratorViewModel,
    onOpenScanner: () -> Unit = {}
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ShowSnackbarEffect -> snackbarHostState.showSnackbar(effect.message)
            }
        }
    }

    QrGeneratorScreen(
        state = state,
        snackbarHostState = snackbarHostState,
        onIntent = viewModel::onIntent,
        onOpenScanner = onOpenScanner
    )
}
