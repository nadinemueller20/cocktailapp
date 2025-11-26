package com.example.presentation.ui.cocktailPage

import androidx.compose.runtime.Immutable
import com.example.domain.model.CocktailDetailed
import com.example.presentation.ui.base.Reducer
import javax.inject.Inject

class CocktailPageReducer @Inject constructor() : Reducer<CocktailPageReducer.CocktailPageViewState, CocktailPageReducer.CocktailPageViewEvent, CocktailPageReducer.CocktailPageViewEffect> {

    @Immutable
    sealed class CocktailPageViewEvent : Reducer.ViewEvent {
        data class UpdateLoading(val isLoading: Boolean) : CocktailPageViewEvent()
        data class UpdateCocktailInfo(val result: CocktailDetailed) : CocktailPageViewEvent()
        data class UpdateError(val errorMessage: String) : CocktailPageViewEvent()
    }

    @Immutable
    sealed class CocktailPageViewEffect : Reducer.ViewEffect {
        //data object TestEffect: CocktailPageViewEffect()
    }

    @Immutable
    data class CocktailPageViewState(
        val isLoading: Boolean,
        val apiResult: CocktailDetailed? = null,
        val errorMessage: String? = null
    ) : Reducer.ViewState {
        companion object {
            fun initial() = CocktailPageViewState(
                isLoading = false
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
            is CocktailPageViewEvent.UpdateCocktailInfo -> previousState.copy(
                isLoading = false,
                apiResult = event.result
            ) to null
            is CocktailPageViewEvent.UpdateError -> previousState.copy(
                isLoading = false,
                apiResult = null,
                errorMessage = event.errorMessage
            ) to null
        }
    }

}