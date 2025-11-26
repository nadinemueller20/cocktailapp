package com.example.presentation.ui.search

import androidx.lifecycle.viewModelScope
import com.example.domain.usecase.SearchCocktailsUseCase
import com.example.presentation.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val useCase: SearchCocktailsUseCase,
    reducer: SearchReducer
) : BaseViewModel<
        SearchReducer.SearchViewState,
        SearchReducer.SearchViewEvent,
        SearchReducer.SearchViewEffect>
    (initialState = SearchReducer.SearchViewState.initial(),
    reducer = reducer
){

    fun onTextChange(text: String) {
        sendEvent(
            event = SearchReducer.SearchViewEvent.UpdateText(text = text)
        )
    }

    fun onButtonClick() {
        val query = state.value.text

        viewModelScope.launch {
            // 1. Loading
            sendEvent(event = SearchReducer.SearchViewEvent.UpdateLoading(isLoading = true))

            try {
                // 2. API Call
                val searchResults = useCase(query)

                // 3. Formating results
                val sb = StringBuilder()

                if (!searchResults.isEmpty()) {
                    if (searchResults.byName.isNotEmpty()) {
                        sb.append("--- BY NAME ---\n")
                        searchResults.byName.forEach { sb.append("- ${it.name} (${it.id})\n") }
                        sb.append("\n")
                    }
                    if (searchResults.byIngredient.isNotEmpty()) {
                        sb.append("--- BY INGREDIENT ---\n")
                        searchResults.byIngredient.forEach { sb.append("- ${it.name} (${it.id})\n") }
                        sb.append("\n")
                    }

                } else {
                    sb.append("No cocktail found")
                }

                sendEvent(event = SearchReducer.SearchViewEvent.UpdateResult(result = sb.toString()))

            // 4. Error gestion
            } catch (e: Exception) {
                sendEvent(SearchReducer.SearchViewEvent.UpdateResult("Error : ${e.message}"))
            }
        }
    }
}