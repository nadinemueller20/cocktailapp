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
                val results = useCase(query)

                // 3. Formating results
                if (results.isNotEmpty()) {
                    val formattedList = results.joinToString(separator = "\n") { "- ${it.name} (${it.id})" }
                    sendEvent(event = SearchReducer.SearchViewEvent.UpdateResult(result = formattedList))
                } else {
                    sendEvent(event = SearchReducer.SearchViewEvent.UpdateResult(result = "No cocktail found"))
                }

            // 4. Error gestion
            } catch (e: Exception) {
                sendEvent(SearchReducer.SearchViewEvent.UpdateResult("Error : ${e.message}"))
            }
        }
    }
}