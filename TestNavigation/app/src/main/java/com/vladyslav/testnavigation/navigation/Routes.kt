package com.vladyslav.testnavigation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes: NavKey{
    @Serializable
    data object First: Routes()

    @Serializable
    data object Second: Routes()
}