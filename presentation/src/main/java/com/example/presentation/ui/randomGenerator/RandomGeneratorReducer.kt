package com.example.presentation.ui.randomGenerator

import androidx.compose.runtime.Immutable
import com.example.presentation.ui.base.Reducer
import com.example.presentation.ui.cocktailPage.CocktailPageReducer.CocktailPageViewEvent
import javax.inject.Inject

class RandomGeneratorReducer @Inject constructor() : Reducer<RandomGeneratorReducer.RandomGeneratorViewState, RandomGeneratorReducer.RandomGeneratorViewEvent, RandomGeneratorReducer.RandomGeneratorViewEffect> {

    @Immutable
    sealed class RandomGeneratorViewEvent : Reducer.ViewEvent {
        data class UpdateLoading(val isLoading: Boolean) : RandomGeneratorViewEvent()
        data class UpdateResult(val result: String) : RandomGeneratorViewEvent()
        data class UpdateImage(val imageURL: String) : RandomGeneratorViewEvent()
    }

    @Immutable
    sealed class RandomGeneratorViewEffect : Reducer.ViewEffect {
        data object TestEffect: RandomGeneratorViewEffect()
    }

    @Immutable
    data class RandomGeneratorViewState(
        val isLoading: Boolean,
        val apiResult: String,
        val imageURL: String
    ) : Reducer.ViewState {
        companion object {
            fun initial() = RandomGeneratorViewState(
                isLoading = false,
                apiResult = "",
                imageURL = ""
            )
        }
    }

    override fun reduce(
        previousState: RandomGeneratorViewState,
        event: RandomGeneratorViewEvent
    ): Pair<RandomGeneratorViewState, RandomGeneratorViewEffect?> {
        return when (event) {
            is RandomGeneratorViewEvent.UpdateLoading -> previousState.copy(
                isLoading = event.isLoading
            ) to null
            is RandomGeneratorViewEvent.UpdateResult -> previousState.copy(
                isLoading = false,
                apiResult = event.result
            ) to null
            is RandomGeneratorViewEvent.UpdateImage -> previousState.copy(
                imageURL = event.imageURL
            ) to null
        }
    }

}