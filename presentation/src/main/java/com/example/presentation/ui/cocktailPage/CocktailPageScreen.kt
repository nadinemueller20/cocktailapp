package com.example.presentation.ui.cocktailPage

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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
fun CocktailPageScreen(
    modifier: Modifier = Modifier,
    viewModel: CocktailPageViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsState()

    CocktailPageScreenContent(
        state = state,
        onTextChange = viewModel::onTextChange,
        onButtonClick = viewModel::onButtonClick,
        modifier = modifier
    )

}

@Composable
fun CocktailPageScreenContent(
    state: CocktailPageReducer.CocktailPageViewState,
    onTextChange: (String) -> Unit,
    onButtonClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(64.dp)
            .verticalScroll(rememberScrollState())
    ) {
        OutlinedTextField(
            value = state.text,
            onValueChange = onTextChange,
            label = { Text("Cocktail ID") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onButtonClick,
            enabled = !state.isLoading // Disables button during loading
        ) {
            if (state.isLoading) {
                Text("Searching...")
            } else {
                Text("Start search")
            }
        }

        Spacer (modifier = Modifier.height(32.dp))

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
private fun CocktailPageScreenPreview() {
    CocktailRecipesTheme {}
}