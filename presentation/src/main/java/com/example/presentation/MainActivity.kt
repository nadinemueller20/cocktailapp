package com.example.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.presentation.ui.theme.CocktailRecipesTheme
import com.google.firebase.Firebase
import dagger.hilt.android.AndroidEntryPoint
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.analytics
import com.google.firebase.appdistribution.InterruptionLevel
import com.google.firebase.appdistribution.appDistribution

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private lateinit var firebaseAnalytics: FirebaseAnalytics

    override fun onCreate(savedInstanceState: Bundle?) {

        firebaseAnalytics = Firebase.analytics

        super.onCreate(savedInstanceState)
        Firebase.appDistribution.showFeedbackNotification(
            R.string.additionalFormText,
            InterruptionLevel.HIGH)
        enableEdgeToEdge()
        setContent {
            CocktailRecipesTheme {
                MainScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenPreview() {
    CocktailRecipesTheme {
        MainScreen()
    }
}