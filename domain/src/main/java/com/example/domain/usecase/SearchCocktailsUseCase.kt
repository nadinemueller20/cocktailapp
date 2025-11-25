package com.example.domain.usecase

import com.example.domain.model.CocktailSearchResult
import com.example.domain.repository.CocktailRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject

class SearchCocktailsUseCase @Inject constructor(
    private val repository: CocktailRepository
) {
    suspend operator fun invoke(query: String): CocktailSearchResult = coroutineScope {
        if (query.isBlank()) {
            return@coroutineScope CocktailSearchResult(emptyList(), emptyList())
        }

        val nameJob = async { repository.searchCocktailsByName(query) }
        val ingredientJob = async { repository.searchCocktailsByIngredient(query) }

        return@coroutineScope CocktailSearchResult(
            byName = nameJob.await(),
            byIngredient = ingredientJob.await()
        )
    }
}