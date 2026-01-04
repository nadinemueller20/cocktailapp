package com.example.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.presentation.ui.navigation.AppDestination


@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val currentDestination = navController.currentBackStackEntryAsState().value?.destination

    NavigationBar(
        modifier = Modifier
            .background(color = MaterialTheme.colorScheme.surfaceContainer)
            .padding(top = 12.dp)
    ) {
        AppDestination.items.forEach { item ->
            val selected = currentDestination?.route == item.route

            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (!selected) {
                        val currentRoute = currentDestination?.route

                        if (item is AppDestination.Search &&
                            currentRoute?.startsWith(AppDestination.CocktailPage.route) == true
                        ) {
                            navController.popBackStack()
                        } else {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                },
                icon = {
                    if (selected) {
                        // Active item: White icon on purple circular background
                        val iconVector = when (item) {
                            is AppDestination.Search -> Icons.Default.Search
                            is AppDestination.Home -> Icons.Default.Home
                            is AppDestination.RandomGenerator -> Icons.Default.Refresh
                            else -> Icons.Default.Home
                        }
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = iconVector,
                                contentDescription = item.label,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    } else {
                        // Inactive items: Black icons
                        when (item) {
                            is AppDestination.Search -> Icon(
                                Icons.Default.Search,
                                contentDescription = item.label,
                                tint = Color.Gray
                            )
                            is AppDestination.Home -> Icon(
                                Icons.Default.Home,
                                contentDescription = item.label,
                                tint = Color.Gray
                            )
                            is AppDestination.RandomGenerator -> Icon(
                                Icons.Default.Refresh,
                                contentDescription = item.label,
                                tint = Color.Gray
                            )
                            else -> {}
                        }
                    }
                },
                label = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val textColor = if (selected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            Color.Gray
                        }

                        val displayLabel = when (item) {
                            is AppDestination.RandomGenerator -> "Random"
                            else -> item.label
                        }

                        Text(
                            text = displayLabel,
                            color = textColor
                        )
                    }
                },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Transparent,
                    unselectedIconColor = Color.Transparent,
                    selectedTextColor = Color.Transparent,
                    unselectedTextColor = Color.Transparent,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

@Preview
@Composable
fun BottomNavigationBarPreview() {
    val navController = rememberNavController()
    BottomNavigationBar(navController = navController)
}