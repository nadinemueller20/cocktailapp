package com.example.presentation.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.presentation.ui.theme.CocktailRecipesTheme

@Composable
fun HomeScreen(modifier: Modifier = Modifier,
               viewModel: HomeViewModel = hiltViewModel()) {

    HomeScreenContent(onButtonClick = viewModel::onButtonClick)

}

@Composable
fun HomeScreenContent(modifier: Modifier = Modifier, onButtonClick: () -> Unit) {
    Column(modifier = modifier.fillMaxSize().padding(32.dp)) {
        Button(
            modifier = Modifier,
            onClick = onButtonClick
        ) {
            Text( text = "Click Me!")
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    CocktailRecipesTheme {

    }
}