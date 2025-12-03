package com.example.presentation.ui.randomGenerator

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.presentation.ui.theme.CocktailRecipesTheme

@Composable
fun RandomGeneratorScreen(modifier: Modifier = Modifier,
               viewModel: RandomGeneratorViewModel = hiltViewModel()) {

    val state by viewModel.state.collectAsState()

    RandomGeneratorScreenContent(
        state = state,
        onButtonClick = viewModel::onButtonClick,
        modifier = modifier.padding(64.dp)
    )

}

@Composable
fun RandomGeneratorScreenContent(
    state: RandomGeneratorReducer.RandomGeneratorViewState,
    onButtonClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ){
        Button(
            onClick = onButtonClick
        ) {
            Text(text = "Click to get a random cocktail")
        }
        Spacer(modifier = Modifier.height(64.dp))
        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            Text(text = state.apiResult)
            AsyncImage(model = state.imageURL, contentDescription = "")
        }
    }
}

@Preview
@Composable
private fun RandomGeneratorScreenPreview() {
    CocktailRecipesTheme {}
}