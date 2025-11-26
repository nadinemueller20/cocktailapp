package com.example.domain.repository

import com.example.domain.model.Cocktail
import com.example.domain.model.CocktailDetailed

interface CocktailRepository {
    suspend fun searchCocktailsByName(query: String): List<Cocktail>
    suspend fun searchCocktailsByIngredient(query: String): List<Cocktail>
    suspend fun getCocktailDetails(id: String): CocktailDetailed?
    suspend fun getRandomCocktail(): Cocktail
}