package com.example.presentation.ui.randomGenerator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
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
        modifier = modifier.padding(start = 56.dp, end = 56.dp, top = 120.dp, bottom = 120.dp)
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
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Box(
            modifier = Modifier.weight(1F)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator()
            } else if (state.error != null) {
                Text(text = state.error)
            } else if (state.apiResult != null) {
                var isImageReady by remember { mutableStateOf(false) }

                CocktailCard(
                    cocktail = state.apiResult,
                    onCocktailClick = onCocktailClick,
                    onImageLoaded = { isImageReady = true },
                    modifier = Modifier.alpha(if (isImageReady) 1f else 0f)
                )
            }
        }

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
                text = "Click to get a random cocktail !",
                textAlign = TextAlign.Center
            )
        }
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
                    .clickable{ onCocktailClick(cocktail.id) }
            )
        }
    }
}

@Preview
@Composable
private fun RandomGeneratorScreenPreview() {
    CocktailRecipesTheme {}
}