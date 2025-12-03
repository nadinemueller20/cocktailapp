package com.example.presentation.ui.home

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.presentation.ui.theme.CocktailRecipesTheme

@Composable
fun HomeScreen(modifier: Modifier = Modifier,
               viewModel: HomeViewModel = hiltViewModel()) {

    HomeScreenContent(modifier)

}

@Composable
fun HomeScreenContent(modifier: Modifier = Modifier) {
    Text(
        text = "Hi, this is working perfectly !",
        modifier = modifier
    )
}

@Preview
@Composable
private fun HomeScreenPreview() {
    CocktailRecipesTheme {
        HomeScreenContent()
    }
}