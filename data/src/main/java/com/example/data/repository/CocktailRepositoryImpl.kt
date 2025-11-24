package com.example.data.repository

import com.example.data.api.TheCocktailApi
import com.example.domain.model.Cocktail
import com.example.domain.repository.CocktailRepository
import javax.inject.Inject
import kotlin.collections.emptyList

class CocktailRepositoryImpl @Inject constructor(
    private val api: TheCocktailApi
) : CocktailRepository {

    override suspend fun searchCocktails(query: String): List<Cocktail> {
        return try {
            // Call to network
            val response = api.searchCocktails(query)

            // Mapping
            response.drinks?.map { dto ->
                Cocktail(
                    id = dto.id,
                    name = dto.name,
                    imageUrl = dto.imageUrl ?: ""
                )
            } ?: emptyList()

        } catch (e: Exception) {
            // In case of an error, we send it back to the viewModel
            throw e
        }
    }

}