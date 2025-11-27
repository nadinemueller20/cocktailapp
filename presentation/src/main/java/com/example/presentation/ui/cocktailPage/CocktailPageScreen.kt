package com.example.presentation.ui.cocktailPage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.domain.model.CocktailDetailed
import com.example.presentation.ui.theme.CocktailRecipesTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight

@Composable
fun CocktailPageScreen(
    modifier: Modifier = Modifier,
    viewModel: CocktailPageViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsState()
    val cocktailId = "12560"

    androidx.compose.runtime.LaunchedEffect(key1 = cocktailId) {
        viewModel.fetchCocktailDetails(cocktailId)
    }

    CocktailPageContent(
        state = state,
        modifier = modifier
    )

}

@Composable
fun CocktailPageContent(
    state: CocktailPageReducer.CocktailPageViewState,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        when {
            state.isLoading -> {
                LoadingView()
            }

            state.errorMessage != null -> {
                ErrorView(message = state.errorMessage)
            }

            state.apiResult != null -> {
                var isImageReady by remember { mutableStateOf(false) }

                CocktailDetailsView(
                    cocktail = state.apiResult,
                    onImageLoaded = { isImageReady = true },
                    modifier = Modifier.alpha(if (isImageReady) 1f else 0f)
                )

                if (!isImageReady) {
                    LoadingView()
                }
            }
        }
    }
}

@Composable
fun LoadingView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorView(message: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.error
        )
    }
}

@Composable
fun CocktailDetailsView(cocktail: CocktailDetailed, onImageLoaded: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        CocktailHeader(name = cocktail.name, imageUrl = cocktail.imageUrl, onImageLoaded = onImageLoaded)

        HorizontalDivider()

        IngredientsSection(ingredients = cocktail.ingredients)

        HorizontalDivider()

        InstructionsSection(instructions = cocktail.instructions)
    }
}

@Composable
fun CocktailHeader(name: String, imageUrl: String, onImageLoaded: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = name, style = MaterialTheme.typography.displaySmall)
        AsyncImage(model = imageUrl, contentDescription = name, onSuccess = { onImageLoaded() }, onError = { onImageLoaded() })
    }
}

@Composable
fun IngredientsSection(ingredients: Map<String?, String?>, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Ingredients :",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        ingredients.forEach { (ingredient, measure) ->
            if (ingredient != null) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(start = 24.dp)) {
                    Text("• ", style = MaterialTheme.typography.bodyLarge)
                    Text(
                        text = ingredient,
                        style = MaterialTheme.typography.bodyLarge,
                    )
                    if (measure != null) {
                        Text(
                            text = " (${measure})",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InstructionsSection(instructions: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Instructions :",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = instructions,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview
@Composable
private fun CocktailPageScreenPreview() {
    CocktailRecipesTheme {}
}