package com.example.presentation.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.presentation.ui.navigation.AppDestination
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.rememberNavController
import com.example.presentation.ui.theme.Blue539DF3
import com.example.presentation.ui.theme.Gray484C52
import com.example.presentation.ui.theme.PoppinsFont


@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val currentDestination = navController.currentBackStackEntryAsState().value?.destination

    NavigationBar(
        containerColor = Color(0xFFFFFFFF),
        contentColor = MaterialTheme.colorScheme.onPrimary,
        tonalElevation = 4.dp
    ) {
        AppDestination.items.forEach { item ->
            val selected = currentDestination?.route == item.route

            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (!selected) {
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                        icon = {
                    val tintColor =
                        when (item) {
                            is AppDestination.Search,
                            is AppDestination.RandomGenerator -> Gray484C52
                            else -> Blue539DF3
                        }
                    when (item) {
                        is AppDestination.Search -> Icon(Icons.Default.Search, contentDescription = item.label, tint = tintColor)
                        is AppDestination.Home -> Icon(Icons.Default.Home, contentDescription = item.label, tint = tintColor)
                        is AppDestination.RandomGenerator -> Icon(Icons.Default.Refresh, contentDescription = item.label, tint = tintColor)
                        else -> {}
                    }
                },
                label = {
                    val textColor =
                        if (item.route == AppDestination.Search.route ||
                            item.route == AppDestination.RandomGenerator.route) {
                            Gray484C52
                        } else {
                            Blue539DF3
                        }

                    Text(text = item.label,
                        color = textColor,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = PoppinsFont
                        )
                    )
                },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.secondary,
                    unselectedIconColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f),
                    selectedTextColor = MaterialTheme.colorScheme.secondary,
                    unselectedTextColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f)
                )
            )
        }
    }
}
/*
@Preview
@Composable
fun BottomNavigationBarPreview() {
    val navController = rememberNavController()
    BottomNavigationBar(navController = navController)
}

 */