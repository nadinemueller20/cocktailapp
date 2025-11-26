package com.example.domain.usecase

import com.example.domain.model.CocktailDetailed
import com.example.domain.repository.CocktailRepository
import javax.inject.Inject

class GetCocktailDetailsUseCase @Inject constructor(
    private val repository: CocktailRepository
) {
    suspend operator fun invoke(id: String): CocktailDetailed? {

        val isValidId = id.isNotBlank() && id.all { char -> char.isDigit() }

        if (!isValidId) {
            return null
        } else {
            return repository.getCocktailDetails(id = id)
        }

    }
}