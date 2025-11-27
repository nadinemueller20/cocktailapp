package com.example.domain.model

data class Cocktail(
    val id: String,
    val name: String,
    val imageUrl: String = "",

    val instructions: String = "",
    val isAlcoholic: Boolean = true,
    val glassType: String = "",

    val ingredients: Map<String, String> = emptyMap()
)
