package com.example.domain.model

data class CocktailSearchResult(
    val byName: List<Cocktail>,
    val byIngredient: List<Cocktail>
) {
    fun isEmpty() = byName.isEmpty() && byIngredient.isEmpty()
}