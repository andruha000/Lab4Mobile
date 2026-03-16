package com.mobileapp.lab4.ui.components.bar

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.mobileapp.lab4.R
import com.mobileapp.lab4.navigation.Screen

@Composable
fun DrawerContent(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
    onItemClick: (() -> Unit)? = null,
) {
    val selectedItem = getSelectedDrawerItem(currentRoute)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = dimensionResource(R.dimen.padding_medium))
    ) {
        DrawerHeader()

        HorizontalDivider(modifier = Modifier.padding(vertical = dimensionResource(R.dimen.padding_medium)))

        NavigationDrawerItem(
            label = { Text(stringResource(id = R.string.main_screen)) },
            selected = selectedItem == "home",
            onClick = {
                onItemClick?.invoke()
                onNavigate(Screen.Home.route)
            },
            icon = { Icon(Icons.Default.Home, contentDescription = null) }
        )

        NavigationDrawerItem(
            label = { Text(stringResource(id = R.string.categories_screen)) },
            selected = selectedItem == "categories",
            onClick = {
                onItemClick?.invoke()
                onNavigate(Screen.Categories.route)
            },
            icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) }
        )

        NavigationDrawerItem(
            label = { Text(stringResource(id = R.string.about_screen)) },
            selected = selectedItem == "about",
            onClick = {
                onItemClick?.invoke()
                onNavigate(Screen.About.route)
            },
            icon = { Icon(Icons.Default.Info, contentDescription = null) }
        )

        NavigationDrawerItem(
            label = { Text(stringResource(id = R.string.setting_screen)) },
            selected = selectedItem == "settings",
            onClick = {
                onItemClick?.invoke()
                onNavigate(Screen.Settings.route)
            },
            icon = { Icon(Icons.Default.Settings, contentDescription = null) }
        )
    }
}

fun getSelectedDrawerItem(route: String?): String {
    return when {
        route == Screen.Home.route -> "home"
        route == Screen.Categories.route -> "categories"
        route == Screen.About.route -> "about"
        route == Screen.Settings.route -> "settings"
        route?.startsWith("places/") == true -> "categories"
        route?.startsWith("place/") == true -> "categories"
        else -> "home"
    }
}

@Composable
private fun DrawerHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.padding_medium))
    ) {
        Column {
            Text(
                text = stringResource(id = R.string.top_name),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(id = R.string.menu_name),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}