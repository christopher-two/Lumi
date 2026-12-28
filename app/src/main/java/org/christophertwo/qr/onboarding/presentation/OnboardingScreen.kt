package org.christophertwo.qr.onboarding.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.christophertwo.qr.core.ui.components.ButtonPrimary
import org.christophertwo.qr.core.ui.components.backgroundAnimated
import org.christophertwo.qr.onboarding.presentation.components.OnboardingHeader
import org.christophertwo.qr.onboarding.presentation.components.OnboardingPageContent
import org.christophertwo.qr.onboarding.presentation.components.OnboardingPagerIndicator
import org.christophertwo.qr.onboarding.presentation.intent.CompleteOnboardingIntent
import org.christophertwo.qr.onboarding.presentation.intent.OnboardingIntent
import org.christophertwo.qr.onboarding.presentation.model.OnboardingPages
import org.christophertwo.qr.onboarding.presentation.state.OnboardingState

@Composable
internal fun OnboardingScreen(
    state: OnboardingState,
    onIntent: (OnboardingIntent) -> Unit
) {
    val pages = OnboardingPages.items
    val pagerState = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()
    val isLastPage = pagerState.currentPage == pages.lastIndex
    val backgroundBrush = backgroundAnimated(
        colorPrimary = colorScheme.secondaryContainer,
        colorSecondary = colorScheme.background
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = backgroundBrush)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            OnboardingHeader(
                isLastPage = isLastPage,
                isCompleting = state.isCompleting,
                onSkip = { onIntent(CompleteOnboardingIntent) }
            )

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) { pageIndex ->
                OnboardingPageContent(page = pages[pageIndex])
            }

            OnboardingPagerIndicator(
                pageCount = pages.size,
                currentPage = pagerState.currentPage
            )

            state.error?.let { error ->
                Text(
                    text = error,
                    color = colorScheme.error,
                    style = androidx.compose.material3.MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )
            }

            ButtonPrimary(
                text = when {
                    state.isCompleting -> "Guardando..."
                    isLastPage -> "Comenzar"
                    else -> "Siguiente"
                },
                onClick = {
                    if (isLastPage) {
                        onIntent(CompleteOnboardingIntent)
                    } else {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                },
                enabled = !state.isCompleting,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
