package com.example.presentation.ui.cocktailPage

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.presentation.ui.home.HomeScreenContent
import com.example.presentation.ui.home.HomeViewModel
import com.example.presentation.ui.theme.CocktailRecipesTheme

@Composable
fun CocktailPageScreen(modifier: Modifier = Modifier,
               viewModel: CocktailPageViewModel = hiltViewModel()) {

    CocktailPageScreenContent()

}

@Composable
fun CocktailPageScreenContent(modifier: Modifier = Modifier) {

}

@Preview
@Composable
private fun CocktailPageScreenPreview() {
    CocktailRecipesTheme {
        CocktailPageScreenContent()
    }
}