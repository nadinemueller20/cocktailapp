package com.example.presentation.ui.demo

import androidx.compose.runtime.Immutable
import com.example.presentation.ui.base.Reducer

class DemoReducer : Reducer<DemoReducer.DemoViewState, DemoReducer.DemoViewEvent, DemoReducer.DemoViewEffect> {


    @Immutable
    sealed class DemoViewEvent : Reducer.ViewEvent {
        data class UpdateLoading(val isLoading: Boolean) : DemoViewEvent()
        data class UpdateText(val text: String) : DemoViewEvent()
    }

    @Immutable
    sealed class DemoViewEffect : Reducer.ViewEffect {
        data object TestEffect: DemoViewEffect()
    }

    @Immutable
    data class DemoViewState(
        val isLoading: Boolean,
        val text: String
    ) : Reducer.ViewState {
        companion object {
            fun initial() = DemoViewState(
                isLoading = false,
                text = ""
            )
        }
    }

    override fun reduce(
        previousState: DemoViewState,
        event: DemoViewEvent
    ): Pair<DemoViewState, DemoViewEffect?> {
        return when (event) {
            is DemoViewEvent.UpdateLoading -> previousState.copy(
                isLoading = event.isLoading
            ) to null
            is DemoViewEvent.UpdateText -> previousState.copy(
                text = event.text) to null
        }
    }
}