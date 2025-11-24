package com.example.presentation.ui.randomGenerator

import androidx.compose.runtime.Immutable
import com.example.presentation.ui.base.Reducer
import com.example.presentation.ui.home.HomeReducer

class RandomGeneratorReducer : Reducer<RandomGeneratorReducer.RandomGeneratorViewState, RandomGeneratorReducer.RandomGeneratorViewEvent, RandomGeneratorReducer.RandomGeneratorViewEffect> {

    @Immutable
    sealed class RandomGeneratorViewEvent : Reducer.ViewEvent {
        data class UpdateLoading(val isLoading: Boolean) : RandomGeneratorViewEvent()
        data class UpdateText(val text: String) : RandomGeneratorViewEvent()
    }

    @Immutable
    sealed class RandomGeneratorViewEffect : Reducer.ViewEffect {
        data object TestEffect: RandomGeneratorViewEffect()
    }

    @Immutable
    data class RandomGeneratorViewState(
        val isLoading: Boolean,
        val text: String
    ) : Reducer.ViewState {
        companion object {
            fun initial() = RandomGeneratorViewState(
                isLoading = false,
                text = ""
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
            is RandomGeneratorViewEvent.UpdateText -> previousState.copy(
                text = event.text) to null
        }
    }

}