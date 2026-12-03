package com.vladyslav.vladyslavrickymortycards.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes: NavKey{

    @Serializable
    data object Splash: Routes()

    @Serializable
    data object OnboardingOne: Routes()

    @Serializable
    data object OnboardingTwo: Routes()

    @Serializable
    data object OnboardingThree: Routes()

    @Serializable
    data class Main(val name: String): Routes()

    @Serializable
    data object Game: Routes()
}