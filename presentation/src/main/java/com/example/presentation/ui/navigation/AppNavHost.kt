package com.example.presentation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.presentation.ui.home.HomeScreen
import com.example.presentation.ui.randomGenerator.RandomGeneratorScreen
import com.example.presentation.ui.search.SearchScreen
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.presentation.ui.search.SearchViewModel
import com.example.presentation.ui.home.HomeViewModel
import com.example.presentation.ui.randomGenerator.RandomGeneratorViewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.presentation.ui.cocktailPage.CocktailPageScreen
import com.example.presentation.ui.cocktailPage.CocktailPageViewModel
@Composable
fun AppNavHost(navController: NavHostController, modifier: Modifier) {
    NavHost(
        navController = navController,
        startDestination = AppDestination.Home.route
    ) {
        composable(AppDestination.Search.route) { backStackEntry ->
            val viewModel: SearchViewModel = hiltViewModel(backStackEntry)
            SearchScreen(
                modifier = modifier,
                viewModel = viewModel,
                onCocktailClick = { cocktailId ->
                    navController.navigate("${AppDestination.CocktailPage.route}/$cocktailId")
                }
            )
        }
        composable(AppDestination.Home.route) { backStackEntry ->
            val viewModel: HomeViewModel = hiltViewModel(backStackEntry)
            HomeScreen(modifier, viewModel = viewModel)
        }
        composable(AppDestination.RandomGenerator.route) { backStackEntry ->
            val viewModel: RandomGeneratorViewModel = hiltViewModel(backStackEntry)
            RandomGeneratorScreen(
                modifier,
                viewModel = viewModel,
                onCocktailClick = { cocktailId ->
                    navController.navigate("${AppDestination.CocktailPage.route}/$cocktailId")
                }
            )
        }
        composable(
            route = "${AppDestination.CocktailPage.route}/{cocktailId}",
            arguments = listOf(
                navArgument("cocktailId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val viewModel: CocktailPageViewModel = hiltViewModel(backStackEntry)
            val cocktailId = backStackEntry.arguments?.getString("cocktailId") ?: ""
            CocktailPageScreen(
                modifier = modifier,
                viewModel = viewModel,
                cocktailId = cocktailId,
                navController = navController
            )
        }
    }
}