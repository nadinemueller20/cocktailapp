package com.example.data.api

import com.example.data.model.CocktailResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface TheCocktailApi {
    // Endpoint : https://www.thecocktaildb.com/api/json/v1/1/search.php?s=margarita
    @GET("search.php")
    suspend fun searchCocktails(
        @Query("s") query: String
    ): CocktailResponseDto

    @GET("random.php")
    suspend fun getRandomCocktail(): CocktailResponseDto
}