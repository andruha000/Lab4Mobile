package com.mobileapp.lab4.ui.components.bar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.mobileapp.lab4.R
import com.mobileapp.lab4.navigation.Screen

@Composable
fun AppBottomBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    val selectedItem = getSelectedBottomBarItem(currentRoute)

    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text(stringResource(id = R.string.main_screen)) },
            selected = selectedItem == "home",
            onClick = { onNavigate(Screen.Home.route) }
        )

        NavigationBarItem(
            icon = { Icon(Icons.Default.Info, null) },
            label = { Text(stringResource(id = R.string.about_screen)) },
            selected = selectedItem == "about",
            onClick = { onNavigate(Screen.About.route) }
        )

        NavigationBarItem(
            icon = { Icon(Icons.Default.Face, null) },
            label = { Text(stringResource(id = R.string.profile_screen)) },
            selected = selectedItem == "profile",
            onClick = { onNavigate(Screen.Profile.route) }
        )
    }
}

fun getSelectedBottomBarItem(route: String?): String {
    return when {
        route == Screen.Home.route -> "home"
        route == Screen.About.route -> "about"
        route == Screen.Profile.route -> "profile"
        route == Screen.Categories.route -> "home"
        route?.startsWith("places/") == true -> "home"
        route?.startsWith("place/") == true -> "home"
        else -> "home"
    }
}