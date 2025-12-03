package com.example.domain.usecase

import com.example.domain.model.Cocktail
import com.example.domain.repository.CocktailRepository
import javax.inject.Inject

class GetCocktailDetailsUseCase @Inject constructor(
    private val repository: CocktailRepository
) {
    suspend operator fun invoke(id: String): Cocktail? {

        val isValidId = id.isNotBlank() && id.all { char -> char.isDigit() }

        if (isValidId) {
            return repository.getCocktailDetails(id = id)
        }
        return null

    }
}