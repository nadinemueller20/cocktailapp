package com.example.presentation.ui.navigation

sealed class AppDestination(val route: String, val label: String) {
    object Search : AppDestination("search", "Search")
    object Home : AppDestination("home", "Home")
    object RandomGenerator : AppDestination("randomGenerator", "RandomGenerator")
    object CocktailPage : AppDestination("cocktailPage", "CocktailPage")

    companion object {
        val items = listOf(Search, Home, RandomGenerator)
    }
}