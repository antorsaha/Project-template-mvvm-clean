package com.saha.projectsetuptest.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.saha.projectsetuptest.ui.screens.homeScreen.HomeScreen
import com.saha.projectsetuptest.ui.screens.secondScreen.SecondScreen
import org.koin.compose.koinInject

private const val NAV_ANIMATION_DURATION_MS = 300

@Composable
fun AppNavHost() {
    val backStack = rememberNavBackStack(AppRoute.Home)
    val navigator = koinInject<AppNavigator>()

    SideEffect { navigator.bind(backStack) }

    CompositionLocalProvider(LocalAppNavigator provides navigator) {
        NavDisplay(
            backStack = backStack,
            onBack = { navigator.pop() },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            transitionSpec = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(NAV_ANIMATION_DURATION_MS)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { -it },
                    animationSpec = tween(NAV_ANIMATION_DURATION_MS)
                )
            },
            popTransitionSpec = {
                slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(NAV_ANIMATION_DURATION_MS)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(NAV_ANIMATION_DURATION_MS)
                )
            },
            predictivePopTransitionSpec = {
                slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(NAV_ANIMATION_DURATION_MS)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(NAV_ANIMATION_DURATION_MS)
                )
            },
            entryProvider = entryProvider {
                entry<AppRoute.Home> { HomeScreen() }
                entry<AppRoute.Second> { SecondScreen() }
            }
        )
    }
}
