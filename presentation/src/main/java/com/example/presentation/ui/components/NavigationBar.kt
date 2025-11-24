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
import androidx.navigation.compose.rememberNavController


@Composable
fun NavigationBar(navController: NavHostController) {
    val currentDestination = navController.currentBackStackEntryAsState().value?.destination

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        tonalElevation = 4.dp
    ) {
        AppDestination.items.forEach { item ->
            val selected = currentDestination?.route == item.route

            NavigationBarItem(
                selected = selected,
                onClick = { /*TODO*/ },
                icon = {
                    when (item) {
                        is AppDestination.Search -> Icon(Icons.Default.Search, contentDescription = item.label)
                        is AppDestination.Home -> Icon(Icons.Default.Home, contentDescription = item.label)
                        is AppDestination.RandomGenerator -> Icon(Icons.Default.Refresh, contentDescription = item.label)
                        else -> {}
                    }
                },
                label = { Text(item.label) },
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

@Preview
@Composable
fun NavigationBarPreview() {
    val navController = rememberNavController()
    NavigationBar(navController = navController)
}