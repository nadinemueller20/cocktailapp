package com.example.presentation.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.presentation.R
import com.example.presentation.ui.theme.CocktailRecipesTheme

@Composable
fun HomeScreen(modifier: Modifier = Modifier,
               viewModel: HomeViewModel = hiltViewModel()) {

    HomeScreenContent(modifier)

}

@Composable
fun HomeScreenContent(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = modifier.padding(24.dp)
    ) {
        Text(
            text = "Welcome to our cocktail recipe's app !",
            style = MaterialTheme.typography.displaySmall,
            modifier = Modifier
        )
        HorizontalDivider()
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "You can either search for a specific cocktail, an ingredient, or use our random cocktail generator and discover what might become your new favourite one...",
                textAlign = TextAlign.Center
            )
            Text(
                text = "Have fun !",
                fontWeight = FontWeight.Bold
            )
        }
        Image(
            painter = painterResource(id = R.drawable.cocktail_stock_image),
            contentDescription = "Cocktail stock image",
            contentScale = ContentScale.Crop,
            alignment = Alignment.BottomCenter,
            modifier = Modifier
                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                .clip(RoundedCornerShape(40.dp))
        )
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    CocktailRecipesTheme {
        HomeScreenContent()
    }
}