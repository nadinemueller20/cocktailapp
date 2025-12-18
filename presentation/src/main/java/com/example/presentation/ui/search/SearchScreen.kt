package com.example.presentation.ui.search

import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.draw.clip
import coil.compose.AsyncImage
import com.example.domain.model.Cocktail
import androidx.compose.foundation.lazy.itemsIndexed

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
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 16.dp, start = 16.dp, end = 16.dp)
    ) {
        // Search bar
        item {
            SearchBar(
                state = state,
                onTextChange = onTextChange,
                onButtonClick = onButtonClick
            )
            Spacer (modifier = Modifier.height(32.dp))
        }

        // Loading, error, and empty results
        item {
            if (state.isLoading) {
                CircularProgressIndicator()
            } else if (state.apiResult != null){
                if (state.apiResult.isEmpty()) {
                    Text(text = "No cocktail found.")
                }
            }
            if (state.error != null) {
                Text(text = state.error)
            }
        }

        // Search results (By Name)
        state.apiResult?.byName?.let { cocktailsByName ->
            if (cocktailsByName.isNotEmpty()) {
                item {
                    Text(
                        text = "By Name :",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                itemsIndexed(
                    items = cocktailsByName,
                    key = { index, cocktail -> "name-${cocktail.id}-$index" }
                ) { _, cocktail ->
                    CocktailCard(
                        cocktail = cocktail,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onCocktailClick(cocktail.id) }
                    )
                }
            }
        }

        // Divider
        item {
            if (state.apiResult?.byName?.isNotEmpty() == true && state.apiResult?.byIngredient?.isNotEmpty() == true) {
                HorizontalDivider(modifier = Modifier.padding(top = 8.dp, bottom = 16.dp))
            }
        }

        // Search results (By Ingredient)
        state.apiResult?.byIngredient?.let { cocktailsByIngredient ->
            if (cocktailsByIngredient.isNotEmpty()) {
                item {
                    Text(
                        text = "By Ingredients :",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                itemsIndexed(
                    items = cocktailsByIngredient,
                    key = { index, cocktail -> "ingredient-${cocktail.id}-$index" }
                ) { _, cocktail ->
                    CocktailCard(
                        cocktail = cocktail,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onCocktailClick(cocktail.id) }
                    )
                }
            }
        }

    }
}

@Composable
fun SearchBar(
    state: SearchReducer.SearchViewState,
    onTextChange: (String) -> Unit,
    onButtonClick: () -> Unit,
) {
    OutlinedTextField(
        value = state.text,
        onValueChange = onTextChange,
        label = { Text("Name or Ingredient") },
        singleLine = true,
        shape = RoundedCornerShape(32.dp),

        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search
        ),

        keyboardActions = KeyboardActions(
            onSearch = { onButtonClick() }
        ),

        trailingIcon = {
            IconButton(
                onClick = onButtonClick,
                enabled = !state.isLoading
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search"
                )
            }
        },

        modifier = Modifier
            .fillMaxWidth()
    )
}

@Composable
fun CocktailCard(
    cocktail: Cocktail,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(34.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = modifier
            .padding(8.dp)
    ) {
        Row(
            verticalAlignment = CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp)
        ) {
            AsyncImage(
                model = cocktail.imageUrl,
                contentDescription = cocktail.name,
                modifier = Modifier.width(64.dp).clip(RoundedCornerShape(40.dp))
            )
            Text(text = cocktail.name, Modifier.weight(1F))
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