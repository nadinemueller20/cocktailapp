package com.example.domain.repository

interface CocktailRepository {
    fun getCocktailData(): String
    suspend fun getAsyncCocktailData(): String
}