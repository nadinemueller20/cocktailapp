package com.example.presentation.ui.home

import android.R.attr.text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.presentation.ui.demo.DemoReducer
import com.example.presentation.ui.demo.DemoScreenContent
import com.example.presentation.ui.demo.DemoViewModel
import com.example.presentation.ui.theme.CocktailRecipesTheme
import com.example.presentation.ui.utils.rememberFlowWithLifecycle

@Composable
fun HomeScreen(modifier: Modifier = Modifier,
               viewModel: HomeViewModel = hiltViewModel()) {

    HomeScreenContent()

}

@Composable
fun HomeScreenContent(modifier: Modifier = Modifier) {
    Text(
        text = "Hi, this is working perfectly !"
    )
}

@Preview
@Composable
private fun HomeScreenPreview() {
    CocktailRecipesTheme {
        HomeScreenContent()
    }
}