package com.example.domain.repository

import com.example.domain.model.Cocktail

interface CocktailRepository {
    suspend fun searchCocktails(query: String): List<Cocktail>
    suspend fun getRandomCocktail(): Cocktail
}