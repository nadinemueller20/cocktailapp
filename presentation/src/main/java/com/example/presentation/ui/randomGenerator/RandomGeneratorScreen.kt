package com.example.presentation.ui.randomGenerator

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.presentation.ui.theme.CocktailRecipesTheme

@Composable
fun RandomGeneratorScreen(modifier: Modifier = Modifier,
               viewModel: RandomGeneratorViewModel = hiltViewModel()) {

    RandomGeneratorScreenContent()

}

@Composable
fun RandomGeneratorScreenContent(modifier: Modifier = Modifier) {
}

@Preview
@Composable
private fun RandomGeneratorScreenPreview() {
    CocktailRecipesTheme {
        RandomGeneratorScreenContent()
    }
}