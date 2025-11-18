package com.example.data.repository

import com.example.domain.repository.CocktailRepository

class CocktailRepositoryImpl : CocktailRepository {
    override fun getCocktailData(): String {
        return "CocktailName"
    }

    override suspend fun getAsyncCocktailData(): String {
        return "CocktailName"
    }

}