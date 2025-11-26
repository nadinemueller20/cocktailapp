package com.example.presentation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.presentation.ui.cocktailPage.CocktailPageScreen
import com.example.presentation.ui.home.HomeScreen
import com.example.presentation.ui.randomGenerator.RandomGeneratorScreen
import com.example.presentation.ui.search.SearchScreen

@Composable
fun AppNavHost(navController: NavHostController, modifier: Modifier) {
    NavHost(
        navController = navController,
        startDestination = AppDestination.Home.route
    ) {
        composable(AppDestination.Search.route) { SearchScreen() }
        composable(AppDestination.Home.route) { HomeScreen() }
        composable(AppDestination.RandomGenerator.route) { RandomGeneratorScreen() }
        composable(AppDestination.CocktailPage.route) { CocktailPageScreen() }
    }
}