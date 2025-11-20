package com.example.presentation.ui.demo

import androidx.lifecycle.viewModelScope
import com.example.domain.repository.CocktailRepository
import com.example.presentation.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DemoViewModel @Inject constructor(
    private val repository: CocktailRepository
) : BaseViewModel<
        DemoReducer.DemoViewState,
        DemoReducer.DemoViewEvent,
        DemoReducer.DemoViewEffect>
    (initialState = DemoReducer.DemoViewState.initial(),
            reducer = DemoReducer()
)
{
    fun onTextChange(text: String) {
        sendEvent(
            event = DemoReducer.DemoViewEvent.UpdateText(text = text)
        )
    }

    fun onButtonClick() {
        viewModelScope.launch {
            sendEvent(event = DemoReducer.DemoViewEvent.UpdateLoading(isLoading = true))
            delay(2000)
            sendEvent(event = DemoReducer.DemoViewEvent.UpdateLoading(isLoading = false))
        }
    }
}