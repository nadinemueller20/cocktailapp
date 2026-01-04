package com.example.presentation.ui.randomGenerator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.domain.model.Cocktail
import com.example.presentation.ui.theme.CocktailRecipesTheme

@Composable
fun RandomGeneratorScreen(modifier: Modifier = Modifier,
                          viewModel: RandomGeneratorViewModel = hiltViewModel(),
                          onCocktailClick: (String) -> Unit
) {

    val state by viewModel.state.collectAsState()

    RandomGeneratorScreenContent(
        state = state,
        onButtonClick = viewModel::onButtonClick,
        onCocktailClick = onCocktailClick,
        modifier = modifier.padding(32.dp)
    )

}

@Composable
fun RandomGeneratorScreenContent(
    state: RandomGeneratorReducer.RandomGeneratorViewState,
    onButtonClick: () -> Unit,
    onCocktailClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ){
        Header()
        GeneratorMainContent(
            state = state,
            onButtonClick = onButtonClick,
            onCocktailClick = onCocktailClick,
            modifier = Modifier.padding(start = 24.dp, end = 24.dp, top = 52.dp, bottom = 40.dp)
        )
    }
}

@Composable
fun Header(
    modifier: Modifier = Modifier
) {
    Text(
        text = "Random cocktail generator",
        style = MaterialTheme.typography.headlineLarge,
        modifier = modifier.padding(bottom = 20.dp)
    )
    HorizontalDivider()
}

@Composable
fun GeneratorMainContent(
    state: RandomGeneratorReducer.RandomGeneratorViewState,
    onButtonClick: () -> Unit,
    onCocktailClick: (String) -> Unit,

    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.weight(1F)
        ) {
            var isImageReady by remember { mutableStateOf(false) }

            // Reset isImageReady every time a new search is launched
            LaunchedEffect(state.isLoading) {
                if (state.isLoading) {
                    isImageReady = false
                }
            }

            // Loading view
            if (state.isLoading || (state.apiResult != null && !isImageReady)) {
                CircularProgressIndicator()
            }

            // Error view
            if (state.error != null) {
                Text(text = state.error)
            }

            // Cocktail view
            if (state.apiResult != null) {

                CocktailCard(
                    cocktail = state.apiResult,
                    onCocktailClick = onCocktailClick,
                    onImageLoaded = { isImageReady = true },
                    modifier = Modifier.alpha(if (isImageReady) 1f else 0f)
                )
            }
        }

        GetRandomCocktailButton(onButtonClick = onButtonClick)
    }
}

@Composable
fun CocktailCard(
    cocktail: Cocktail,
    onCocktailClick: (String) -> Unit,
    onImageLoaded: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(shape = RoundedCornerShape(40.dp))
            .background(color = MaterialTheme.colorScheme.surfaceVariant)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = cocktail.name,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            AsyncImage(
                model = cocktail.imageUrl,
                contentDescription = cocktail.name,
                onSuccess = { onImageLoaded() },
                onError = { onImageLoaded() },
                modifier = Modifier
                    .clip(RoundedCornerShape(40.dp))
                    .clickable { onCocktailClick(cocktail.id) }
            )
        }
    }
}

@Composable
fun GetRandomCocktailButton(
    onButtonClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onButtonClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary
        ),
        modifier = Modifier
            .padding(start = 32.dp, end = 32.dp)
    ) {
        Text(
            text = "Click here to get a random cocktail !",
            textAlign = TextAlign.Center
        )
    }
}

@Preview
@Composable
private fun RandomGeneratorScreenPreview() {
    CocktailRecipesTheme {}
}