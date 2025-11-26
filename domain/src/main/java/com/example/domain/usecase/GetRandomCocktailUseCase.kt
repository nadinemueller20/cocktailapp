package com.example.domain.usecase

import com.example.domain.model.Cocktail
import com.example.domain.repository.CocktailRepository
import javax.inject.Inject

class GetRandomCocktailUseCase @Inject constructor(
    private val repository: CocktailRepository
) {
    suspend operator fun invoke(): Cocktail {
        return repository.getRandomCocktail()
    }
}