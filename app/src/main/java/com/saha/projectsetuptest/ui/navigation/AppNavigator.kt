package com.saha.projectsetuptest.ui.navigation

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

class AppNavigator {
    private var backStack: NavBackStack<NavKey>? = null

    fun bind(backStack: NavBackStack<NavKey>) {
        this.backStack = backStack
    }

    fun navigate(route: AppRoute) {
        backStack?.add(route)
    }

    fun pop() {
        val stack = backStack ?: return
        if (stack.size > 1) {
            stack.removeLastOrNull()
        }
    }
}

val LocalAppNavigator = staticCompositionLocalOf<AppNavigator> {
    error("AppNavigator not provided")
}
