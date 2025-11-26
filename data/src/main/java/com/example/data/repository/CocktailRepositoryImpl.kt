package com.example.data.repository

import com.example.data.api.TheCocktailApi
import com.example.domain.model.Cocktail
import com.example.domain.model.CocktailDetailed
import com.example.domain.repository.CocktailRepository
import javax.inject.Inject
import kotlin.collections.emptyList
import kotlin.collections.listOfNotNull

class CocktailRepositoryImpl @Inject constructor(
    private val api: TheCocktailApi
) : CocktailRepository {

    override suspend fun searchCocktailsByName(query: String): List<Cocktail> {
        return try {
            // Call to network
            val response = api.searchCocktailsByName(query)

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

    override suspend fun searchCocktailsByIngredient(query: String): List<Cocktail> {
        return try {
            // Call to network
            val response = api.searchCocktailsByIngredient(query)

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

    override suspend fun getCocktailDetails(id: String): CocktailDetailed? {
        return try {
            // Call to network
            val response = api.getCocktailDetails(id)

            // Mapping
            val drinkDto = response.drinks?.firstOrNull()
                ?: return null

            val ingredientsList = listOfNotNull(
                drinkDto.ingredient1,
                drinkDto.ingredient2,
                drinkDto.ingredient3,
                drinkDto.ingredient4,
                drinkDto.ingredient5,
                drinkDto.ingredient6,
                drinkDto.ingredient7,
                drinkDto.ingredient8,
                drinkDto.ingredient9,
                drinkDto.ingredient10,
                drinkDto.ingredient11,
                drinkDto.ingredient12,
                drinkDto.ingredient13,
                drinkDto.ingredient14,
                drinkDto.ingredient15
            ).filter { it.isNotBlank() }

            CocktailDetailed(
                id = drinkDto.id,
                name = drinkDto.name,
                imageUrl = drinkDto.imageUrl ?: "",
                instructions = drinkDto.instructions ?: "",
                isAlcoholic = drinkDto.alcoholic == "Alcoholic",
                glassType = drinkDto.glassType ?: "",
                ingredients = ingredientsList
            )

        } catch (e: Exception) {
            throw e
        }
    }

    override suspend fun getRandomCocktail(): Cocktail {
        return try {
            // Call to network
            val response = api.getRandomCocktail()

            // Mapping
            val drinkDto = response.drinks?.firstOrNull()
                ?: throw IllegalStateException("Received empty or null response for random cocktail.")

            Cocktail(
                id = drinkDto.id,
                name = drinkDto.name,
                imageUrl = drinkDto.imageUrl ?: ""
            )

        } catch (e: Exception) {
            // In case of an error, we send it back to the viewModel
            throw e
        }
    }

}