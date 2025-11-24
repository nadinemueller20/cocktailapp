package com.example.domain.usecase

import com.example.domain.model.Cocktail
import com.example.domain.repository.CocktailRepository

class SearchCocktailsUseCase(
    private val repository: CocktailRepository
) {
    suspend operator fun invoke(query: String): List<Cocktail> {
        if (query.isBlank()) return emptyList()
        return repository.searchCocktails(query)
    }
}