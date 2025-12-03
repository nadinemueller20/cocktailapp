package com.example.presentation.ui.search

import androidx.compose.runtime.Immutable
import com.example.domain.model.CocktailSearchResult
import com.example.presentation.ui.base.Reducer
import javax.inject.Inject

class SearchReducer @Inject constructor() : Reducer<SearchReducer.SearchViewState, SearchReducer.SearchViewEvent, SearchReducer.SearchViewEffect> {

    @Immutable
    sealed class SearchViewEvent : Reducer.ViewEvent {
        data class UpdateLoading(val isLoading: Boolean) : SearchViewEvent()
        data class UpdateText(val text: String) : SearchViewEvent()
        data class UpdateResult(val result: CocktailSearchResult) : SearchViewEvent()
        data class UpdateError(val error: String) : SearchViewEvent()
    }

    @Immutable
    sealed class SearchViewEffect : Reducer.ViewEffect {
        data object TestEffect: SearchViewEffect()
    }

    @Immutable
    data class SearchViewState(
        val isLoading: Boolean,
        val text: String,
        val apiResult: CocktailSearchResult?,
        val error: String?
    ) : Reducer.ViewState {
        companion object {
            fun initial() = SearchViewState(
                isLoading = false,
                text = "",
                apiResult = null,
                error = null
            )
        }
    }

    override fun reduce(
        previousState: SearchViewState,
        event: SearchViewEvent
    ): Pair<SearchViewState, SearchViewEffect?> {
        return when (event) {
            is SearchViewEvent.UpdateLoading -> previousState.copy(
                isLoading = event.isLoading
            ) to null

            is SearchViewEvent.UpdateText -> previousState.copy(
                text = event.text
            ) to null

            is SearchViewEvent.UpdateResult -> previousState.copy(
                isLoading = false, // When receiving result, we stop loading
                apiResult = event.result,
                error = null
            ) to null

            is SearchViewEvent.UpdateError -> previousState.copy (
                error = event.error
            ) to null
        }
    }

}