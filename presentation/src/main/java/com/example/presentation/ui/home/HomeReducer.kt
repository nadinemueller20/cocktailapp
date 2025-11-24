package com.example.presentation.ui.home

import androidx.compose.runtime.Immutable
import com.example.presentation.ui.base.Reducer
import com.example.presentation.ui.demo.DemoReducer.DemoViewState

class HomeReducer : Reducer<HomeReducer.HomeViewState, HomeReducer.HomeViewEvent, HomeReducer.HomeViewEffect> {

    @Immutable
    sealed class HomeViewEvent : Reducer.ViewEvent {
        data class UpdateLoading(val isLoading: Boolean) : HomeViewEvent()
        data class UpdateText(val text: String) : HomeViewEvent()
    }

    @Immutable
    sealed class HomeViewEffect : Reducer.ViewEffect {
        data object TestEffect: HomeViewEffect()
    }

    @Immutable
    data class HomeViewState(
        val isLoading: Boolean,
        val text: String
    ) : Reducer.ViewState {
        companion object {
            fun initial() = HomeViewState(
                isLoading = false,
                text = ""
            )
        }
    }

    override fun reduce(
        previousState: HomeViewState,
        event: HomeViewEvent
    ): Pair<HomeViewState, HomeViewEffect?> {
        return when (event) {
            is HomeViewEvent.UpdateLoading -> previousState.copy(
                isLoading = event.isLoading
            ) to null
            is HomeViewEvent.UpdateText -> previousState.copy(
                text = event.text) to null
        }
    }

}