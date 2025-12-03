package com.example.presentation.ui.search

import androidx.compose.foundation.clickable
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.presentation.ui.theme.CocktailRecipesTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    viewModel: SearchViewModel = hiltViewModel(),
    onCocktailClick: (String) -> Unit
) {

    val state by viewModel.state.collectAsState()

    SearchScreenContent(
        state = state,
        onTextChange = viewModel::onTextChange,
        onButtonClick = viewModel::onButtonClick,
        onCocktailClick = onCocktailClick,
        modifier = modifier
    )

}

@Composable
fun SearchScreenContent(
    state: SearchReducer.SearchViewState,
    onTextChange: (String) -> Unit,
    onButtonClick: () -> Unit,
    onCocktailClick: (String) -> Unit,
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
            label = { Text("Name or Ingredient") },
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
        } else if (state.apiResult != null){
            if (!state.apiResult.isEmpty()) {
                Text(
                    text = "By Name :",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
                state.apiResult.byName.forEach { cocktail ->
                    Text(
                        text = cocktail.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onCocktailClick(cocktail.id) }
                    )
                }
                HorizontalDivider()
                Text(
                    text = "By Ingredients :",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
                state.apiResult.byIngredient.forEach { cocktail ->
                    Text(
                        text = cocktail.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onCocktailClick(cocktail.id) }
                    )
                }
            } else {
                Text(text = "No cocktail found.")
            }
        }

        if (state.error != null) {
            Text(text = state.error)
        }
    }
}

@Preview
@Composable
private fun SearchScreenPreview() {
    CocktailRecipesTheme {
        SearchScreenContent(
            state = SearchReducer.SearchViewState.initial(),
            onTextChange = {  },
            onButtonClick = {  },
            onCocktailClick = { }
        )
    }
}