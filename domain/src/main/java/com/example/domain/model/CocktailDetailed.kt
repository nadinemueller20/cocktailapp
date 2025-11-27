package com.example.domain.model

data class CocktailDetailed(
    val id: String,
    val name: String,
    val imageUrl: String,

    val instructions: String,
    val isAlcoholic: Boolean,
    val glassType: String,

    val ingredients: Map<String?, String?>
)
