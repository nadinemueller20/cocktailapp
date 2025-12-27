package com.example.presentation.ui.randomGenerator

import androidx.compose.runtime.Immutable
import com.example.domain.model.Cocktail
import com.example.presentation.ui.base.Reducer
import javax.inject.Inject

class RandomGeneratorReducer @Inject constructor() : Reducer<RandomGeneratorReducer.RandomGeneratorViewState, RandomGeneratorReducer.RandomGeneratorViewEvent, RandomGeneratorReducer.RandomGeneratorViewEffect> {

    @Immutable
    sealed class RandomGeneratorViewEvent : Reducer.ViewEvent {
        data class UpdateLoading(val isLoading: Boolean) : RandomGeneratorViewEvent()
        data class UpdateResult(val result: Cocktail?) : RandomGeneratorViewEvent()
        data class UpdateError(val error: String) : RandomGeneratorViewEvent()
    }

    @Immutable
    sealed class RandomGeneratorViewEffect : Reducer.ViewEffect {
        data object TestEffect: RandomGeneratorViewEffect()
    }

    @Immutable
    data class RandomGeneratorViewState(
        val isLoading: Boolean,
        val apiResult: Cocktail?,
        val error: String?
    ) : Reducer.ViewState {
        companion object {
            fun initial() = RandomGeneratorViewState(
                isLoading = false,
                apiResult = null,
                error = null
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
            is RandomGeneratorViewEvent.UpdateError -> previousState.copy(
                isLoading = false,
                error = event.error
            ) to null
        }
    }

}