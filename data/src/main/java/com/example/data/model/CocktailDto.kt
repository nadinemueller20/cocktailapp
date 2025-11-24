package com.example.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// The envelope that contains the list
@Serializable
data class CocktailResponseDto(
    @SerialName("drinks")
    val drinks: List<CocktailDto>?
)

// Brute object Cocktail
@Serializable
data class CocktailDto(
    @SerialName("idDrink") val id: String,
    @SerialName("strDrink") val name: String,
    @SerialName("strInstructions") val instructions: String?,
    @SerialName("strDrinkThumb") val imageUrl: String?
)