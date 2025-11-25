package com.example.domain.usecase

import com.example.domain.model.Cocktail
import com.example.domain.repository.CocktailRepository
import javax.inject.Inject

class SearchCocktailsUseCase @Inject constructor(
    private val repository: CocktailRepository
) {
    suspend operator fun invoke(query: String): List<Cocktail> {
        if (query.isBlank()) return emptyList()
        return repository.searchCocktails(query)
    }
}