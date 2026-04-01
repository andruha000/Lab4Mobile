package com.mobileapp.lab4.navigation

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.mobileapp.lab4.manager.ThemeManager
import com.mobileapp.lab4.ui.screen.*
import com.mobileapp.lab4.ui.CityViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: CityViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) { HomeScreen() }

        composable(Screen.About.route) { AboutScreen() }

        composable(Screen.Profile.route) { ProfileScreen() }

        composable(Screen.Categories.route) {
            CategoryScreen(
                onCategoryClick = { categoryId ->
                    navController.navigate(Screen.Places.passCategoryId(categoryId))
                },
                viewModel = viewModel
            )
        }

        composable(
            Screen.Places.route,
            arguments = listOf(navArgument("categoryId") { type = NavType.IntType })
        )

        { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getInt("categoryId")?: return@composable
            PlaceScreen(
                categoryId = categoryId,
                onPlaceClick = { placeId ->
                    navController.navigate(Screen.PlaceDetail.passPlaceId(placeId))
                },
                viewModel = viewModel
            )
        }

        composable(
            Screen.PlaceDetail.route,
            arguments = listOf(navArgument("placeId") { type = NavType.IntType }))

        { backStackEntry ->
            val placeId = backStackEntry.arguments?.getInt("placeId")?: return@composable
            PlaceDetailScreen(
                placeId = placeId,
                viewModel = viewModel
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                onThemeModeChanged = { mode -> ThemeManager.setThemeMode(mode) },
                currentThemeMode = ThemeManager.currentThemeMode
            )
        }
    }
}