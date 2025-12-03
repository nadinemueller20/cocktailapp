package com.example.data.repository

import com.example.data.api.TheCocktailApi
import com.example.domain.model.Cocktail
import com.example.domain.repository.CocktailRepository
import javax.inject.Inject
import kotlin.collections.emptyList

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

    override suspend fun getCocktailDetails(id: String): Cocktail? {
        return try {
            // Call to network
            val response = api.getCocktailDetails(id)

            // Mapping
            val drinkDto = response.drinks?.firstOrNull()
                ?: return null

            val rawIngredientsList = mapOf(
                drinkDto.ingredient1 to drinkDto.measure1,
                drinkDto.ingredient2 to drinkDto.measure2,
                drinkDto.ingredient3 to drinkDto.measure3,
                drinkDto.ingredient4 to drinkDto.measure4,
                drinkDto.ingredient5 to drinkDto.measure5,
                drinkDto.ingredient6 to drinkDto.measure6,
                drinkDto.ingredient7 to drinkDto.measure7,
                drinkDto.ingredient8 to drinkDto.measure8,
                drinkDto.ingredient9 to drinkDto.measure9,
                drinkDto.ingredient10 to drinkDto.measure10,
                drinkDto.ingredient11 to drinkDto.measure11,
                drinkDto.ingredient12 to drinkDto.measure12,
                drinkDto.ingredient13 to drinkDto.measure13,
                drinkDto.ingredient14 to drinkDto.measure14,
                drinkDto.ingredient15 to drinkDto.measure15
            )

            val ingredientsList = rawIngredientsList
                .filterKeys { !it.isNullOrBlank() }
                .mapKeys { it.key!! }
                .mapValues { it.value ?: "" }

            Cocktail(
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