package com.example.data.api

import com.example.data.model.CocktailResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface TheCocktailApi {
    // Endpoint : https://www.thecocktaildb.com/api/json/v1/1/search.php?s=margarita
    @GET("search.php")
    suspend fun searchCocktailsByName(
        @Query("s") query: String
    ): CocktailResponseDto

    @GET("filter.php")
    suspend fun searchCocktailsByIngredient(
        @Query("i") query: String
    ): CocktailResponseDto

    @GET("lookup.php")
    suspend fun getCocktailDetails(
        @Query("i") id: String
    ): CocktailResponseDto

    @GET("random.php")
    suspend fun getRandomCocktail(): CocktailResponseDto
}