package com.mobileapp.lab4.navigation

sealed class Screen(val route: String) {
    data object Categories : Screen("categories")
    data object Settings : Screen("settings")
    data object Profile : Screen("profile")
    data object Home : Screen("home")
    data object About : Screen("about")
    object Places : Screen("places/{categoryId}") {
        fun passCategoryId(categoryId: Int): String = "places/$categoryId"
    }
    object PlaceDetail : Screen("place/{placeId}") {
        fun passPlaceId(placeId: Int): String = "place/$placeId"
    }
}