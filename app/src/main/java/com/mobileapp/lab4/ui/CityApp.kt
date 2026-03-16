package com.mobileapp.lab4.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.dimensionResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mobileapp.lab4.R
import com.mobileapp.lab4.navigation.AppNavGraph
import com.mobileapp.lab4.ui.components.bar.AppBottomBar
import com.mobileapp.lab4.ui.components.bar.AppTopBar
import com.mobileapp.lab4.ui.components.bar.DrawerContent
import kotlinx.coroutines.launch

@Composable
fun CityApp(
    viewModel: CityViewModel
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val navController = rememberNavController()

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    val scope = rememberCoroutineScope()

    val density = LocalDensity.current
    val windowInfo = LocalWindowInfo.current
    val windowWidthDp = with(density) { windowInfo.containerSize.width.toDp() }
    val isTablet = windowWidthDp >= dimensionResource(R.dimen.tablet_width)

    val navigateTo = { route: String ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    if (isTablet) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet(
                    modifier = Modifier.width(dimensionResource(R.dimen.permanent_drawer_width))
                ) {
                    DrawerContent(
                        currentRoute = currentRoute,
                        onNavigate = navigateTo
                    )
                }
            }
        ) {
            Scaffold(
                topBar = {
                    AppTopBar(
                        currentRoute = currentRoute,
                        drawerState = drawerState,
                        scope = scope,
                        isTablet = true
                    )
                },
                bottomBar = {
                    AppBottomBar(
                        currentRoute = currentRoute,
                        onNavigate = navigateTo
                    )
                }
            ) { scaffoldPadding ->
                AppNavGraph(
                    navController = navController,
                    viewModel = viewModel,
                    modifier = Modifier.padding(scaffoldPadding)
                )
            }
        }
    } else {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet(
                    modifier = Modifier.width(dimensionResource(R.dimen.modal_drawer_width))
                ) {
                    DrawerContent(
                        currentRoute = currentRoute,
                        onNavigate = navigateTo,
                        onItemClick = { scope.launch { drawerState.close() } }
                    )
                }
            }
        ) {
            Scaffold(
                topBar = {
                    AppTopBar(
                        currentRoute = currentRoute,
                        drawerState = drawerState,
                        scope = scope,
                        isTablet = false
                    )
                },
                bottomBar = {
                    AppBottomBar(
                        currentRoute = currentRoute,
                        onNavigate = navigateTo
                    )
                }
            ) { scaffoldPadding ->
                AppNavGraph(
                    navController = navController,
                    viewModel = viewModel,
                    modifier = Modifier.padding(scaffoldPadding)
                )
            }
        }
    }
}