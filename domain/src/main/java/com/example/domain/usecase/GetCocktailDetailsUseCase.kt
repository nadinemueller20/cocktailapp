package com.example.domain.usecase

import com.example.domain.model.CocktailDetailed
import com.example.domain.repository.CocktailRepository
import javax.inject.Inject

class GetCocktailDetailsUseCase @Inject constructor(
    private val repository: CocktailRepository
) {
    suspend operator fun invoke(id: String): CocktailDetailed? {
        return repository.getCocktailDetails(id = id)
    }
}