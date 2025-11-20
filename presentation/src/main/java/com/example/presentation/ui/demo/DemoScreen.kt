package com.example.presentation.ui.demo


import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.presentation.ui.theme.CocktailRecipesTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import com.example.presentation.ui.utils.rememberFlowWithLifecycle


@Composable
fun DemoScreen(modifier: Modifier = Modifier,
               viewModel: DemoViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val effect = rememberFlowWithLifecycle(viewModel.effect)

    LaunchedEffect(effect) {
        effect.collect { action ->
            when (action) {
                DemoReducer.DemoViewEffect.TestEffect -> {

                }
            }
        }

    }

    DemoScreenContent(modifier = modifier, text = state.text, loading = state.isLoading,
        onTextChange = viewModel::onTextChange, onButtonClick = viewModel::onButtonClick)

}

@Composable
fun DemoScreenContent(modifier: Modifier = Modifier,
                      text: String,
                      onTextChange: (String) -> Unit,
                      loading: Boolean,
                      onButtonClick: () -> Unit
                      ) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.SpaceAround) {
        TextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = text,
            onValueChange = onTextChange
        )
        Button(
            modifier = Modifier
                .fillMaxWidth(),
            onClick = onButtonClick
        ) {
            Text( text = "Click Me!")
        }
    }
    if(loading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}

@Preview
@Composable
private fun DemoScreenPreview() {
    var text by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }

    CocktailRecipesTheme {
        DemoScreenContent(
            text = text,
            onTextChange = { value ->
                text = value
            },
            loading = loading,
            onButtonClick = { loading = !loading  }
        )
    }
}