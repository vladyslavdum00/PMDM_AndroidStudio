package com.vladyslav.testnavigation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.vladyslav.testnavigation.ui.screens.FirstScreen
import com.vladyslav.testnavigation.ui.screens.SegondScreen

@Composable
fun Navigation() {
    val backStack = rememberNavBackStack(Routes.First)

    NavDisplay(
        backStack = backStack,
        entryProvider = entryProvider {
            entry<Routes.First> {
                FirstScreen(
                    navigateToSecond = {
                        backStack.add(Routes.Second)
                    }
                )
            }

            entry<Routes.Second>{
                SegondScreen (
                    navigateToFirst = {
                        backStack.removeLastOrNull()
                        backStack.add(Routes.First)
                    }
                )
            }
        }
    )

}