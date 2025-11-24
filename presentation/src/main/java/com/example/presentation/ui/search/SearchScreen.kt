package com.example.presentation.ui.search

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.presentation.ui.home.HomeScreenContent
import com.example.presentation.ui.home.HomeViewModel
import com.example.presentation.ui.theme.CocktailRecipesTheme

@Composable
fun SearchScreen(modifier: Modifier = Modifier,
               viewModel: SearchViewModel = hiltViewModel()) {

    SearchScreenContent()

}

@Composable
fun SearchScreenContent(modifier: Modifier = Modifier) {
}

@Preview
@Composable
private fun SearchScreenPreview() {
    CocktailRecipesTheme {
        SearchScreenContent()
    }
}