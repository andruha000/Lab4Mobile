package com.mobileapp.lab4.manager

import androidx.compose.runtime.*

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

object ThemeManager {
    var currentThemeMode by mutableStateOf(ThemeMode.SYSTEM)
        private set

    fun setThemeMode(mode: ThemeMode) {
        currentThemeMode = mode
    }

    fun isDarkTheme(systemIsDark: Boolean): Boolean {
        return when (currentThemeMode) {
            ThemeMode.SYSTEM -> systemIsDark
            ThemeMode.LIGHT -> false
            ThemeMode.DARK -> true
        }
    }
}