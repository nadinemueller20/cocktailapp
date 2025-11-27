package com.example.domain.repository

import com.example.domain.model.Cocktail

interface CocktailRepository {
    suspend fun searchCocktailsByName(query: String): List<Cocktail>
    suspend fun searchCocktailsByIngredient(query: String): List<Cocktail>
    suspend fun getCocktailDetails(id: String): Cocktail?
    suspend fun getRandomCocktail(): Cocktail
}