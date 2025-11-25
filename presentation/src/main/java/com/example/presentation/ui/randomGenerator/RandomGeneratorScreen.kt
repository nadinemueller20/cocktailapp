package com.example.presentation.ui.randomGenerator

import android.R.attr.onClick
import android.R.attr.text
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
import androidx.lifecycle.ViewModel
import com.example.presentation.ui.home.HomeScreenContent
import com.example.presentation.ui.home.HomeViewModel
import com.example.presentation.ui.theme.CocktailRecipesTheme
import java.util.random.RandomGenerator

@Composable
fun RandomGeneratorScreen(
    modifier: Modifier = Modifier,
    viewModel: RandomGeneratorViewModel = hiltViewModel()
) {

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
        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            Text(text = state.apiResult)
        }
        Spacer(modifier = Modifier.height(64.dp))
        Button(
            onClick = onButtonClick
        ) {
            Text(text = "Click to get a random cocktail")
        }
    }
}

@Preview
@Composable
private fun RandomGeneratorScreenPreview() {
    CocktailRecipesTheme {}
}