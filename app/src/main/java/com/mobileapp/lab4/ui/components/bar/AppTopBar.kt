package com.mobileapp.lab4.ui.components.bar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.mobileapp.lab4.R

import com.mobileapp.lab4.navigation.Screen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    currentRoute: String?,
    drawerState: DrawerState,
    scope: CoroutineScope,
    isTablet: Boolean = false
) {

    val topBarTitle = when (currentRoute) {
        Screen.Home.route -> stringResource(id = R.string.main_screen)
        Screen.Categories.route -> stringResource(id = R.string.categories_screen)
        Screen.About.route -> stringResource(id = R.string.about_screen)
        Screen.Settings.route -> stringResource(id= R.string.setting_screen)
        Screen.Profile.route -> stringResource(id=  R.string.profile_screen)
        else -> {
            when {
                currentRoute?.startsWith("places/") == true -> stringResource(id = R.string.places_screen)
                currentRoute?.startsWith("place/") == true -> stringResource(id = R.string.details_screen)
                else -> stringResource(id = R.string.top_name)
            }
        }
    }

    TopAppBar(
        title = { Text(topBarTitle) },
        navigationIcon = {
            if (!isTablet) {
                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                    Icon(Icons.Default.Menu, stringResource(R.string.menu_name))
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    )
}