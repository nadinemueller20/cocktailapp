package com.example.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// The envelope that contains the list
@Serializable
data class CocktailResponseDto(
    @Serializable(with = CocktailListSerializer::class)
    @SerialName("drinks") val drinks: List<CocktailDto>?
)

// Brute object Cocktail
@Serializable
data class CocktailDto(
    // Base information
    @SerialName("idDrink") val id: String,
    @SerialName("strDrink") val name: String,
    @SerialName("strDrinkThumb") val imageUrl: String?,

    // Detail information
    @SerialName("strInstructions") val instructions: String? = null,
    @SerialName("strAlcoholic") val alcoholic: String? = null,
    @SerialName("strGlass") val glassType: String? = null,

    // Ingredients
    @SerialName("strIngredient1") val ingredient1: String? = null,
    @SerialName("strIngredient2") val ingredient2: String? = null,
    @SerialName("strIngredient3") val ingredient3: String? = null,
    @SerialName("strIngredient4") val ingredient4: String? = null,
    @SerialName("strIngredient5") val ingredient5: String? = null,
    @SerialName("strIngredient6") val ingredient6: String? = null,
    @SerialName("strIngredient7") val ingredient7: String? = null,
    @SerialName("strIngredient8") val ingredient8: String? = null,
    @SerialName("strIngredient9") val ingredient9: String? = null,
    @SerialName("strIngredient10") val ingredient10: String? = null,
    @SerialName("strIngredient11") val ingredient11: String? = null,
    @SerialName("strIngredient12") val ingredient12: String? = null,
    @SerialName("strIngredient13") val ingredient13: String? = null,
    @SerialName("strIngredient14") val ingredient14: String? = null,
    @SerialName("strIngredient15") val ingredient15: String? = null
)