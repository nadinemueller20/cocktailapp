package com.example.presentation.ui.base

import com.example.presentation.ui.demo.DemoReducer

interface Reducer<State : Reducer.ViewState, Event : Reducer.ViewEvent, Effect : Reducer.ViewEffect> {
    interface ViewState

    interface ViewEvent

    interface ViewEffect

    fun reduce(previousState: State, event: Event): Pair<State,Effect?>
}
