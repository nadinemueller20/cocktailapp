package com.example.presentation.ui.cocktailPage

import androidx.compose.runtime.Immutable
import com.example.presentation.ui.base.Reducer
import javax.inject.Inject

class CocktailPageReducer @Inject constructor() : Reducer<CocktailPageReducer.CocktailPageViewState, CocktailPageReducer.CocktailPageViewEvent, CocktailPageReducer.CocktailPageViewEffect> {

    @Immutable
    sealed class CocktailPageViewEvent : Reducer.ViewEvent {
        data class UpdateLoading(val isLoading: Boolean) : CocktailPageViewEvent()
        data class UpdateText(val text: String) : CocktailPageViewEvent()
        data class UpdateResult(val result: String) : CocktailPageViewEvent()
        data class UpdateImage(val imageURL: String) : CocktailPageViewEvent()
    }

    @Immutable
    sealed class CocktailPageViewEffect : Reducer.ViewEffect {
        data object TestEffect: CocktailPageViewEffect()
    }

    @Immutable
    data class CocktailPageViewState(
        val isLoading: Boolean,
        val text: String,
        val apiResult: String,
        val imageURL: String
    ) : Reducer.ViewState {
        companion object {
            fun initial() = CocktailPageViewState(
                isLoading = false,
                text = "",
                apiResult = "",
                imageURL = ""
            )
        }
    }

    override fun reduce(
        previousState: CocktailPageViewState,
        event: CocktailPageViewEvent
    ): Pair<CocktailPageViewState, CocktailPageViewEffect?> {
        return when (event) {
            is CocktailPageViewEvent.UpdateLoading -> previousState.copy(
                isLoading = event.isLoading
            ) to null
            is CocktailPageViewEvent.UpdateText -> previousState.copy(
                text = event.text
            ) to null
            is CocktailPageViewEvent.UpdateResult -> previousState.copy(
                isLoading = false,
                apiResult = event.result
            ) to null
            is CocktailPageViewEvent.UpdateImage -> previousState.copy(
                imageURL = event.imageURL
            ) to null
        }
    }

}