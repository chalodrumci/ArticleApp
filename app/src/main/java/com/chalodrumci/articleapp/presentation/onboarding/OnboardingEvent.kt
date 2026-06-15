package com.chalodrumci.articleapp.presentation.onboarding

sealed class OnboardingEvent {
    object SaveAppEntry : OnboardingEvent()
}