package com.example.data.repository

import com.example.domain.repository.CocktailRepository
import javax.inject.Inject

class CocktailRepositoryImpl @Inject constructor() : CocktailRepository {
    override fun getCocktailData(): String {
        return "CocktailName"
    }

    override suspend fun getAsyncCocktailData(): String {
        return "CocktailName"
    }

}