package com.example.presentation.ui.randomGenerator

import androidx.lifecycle.viewModelScope
import com.example.domain.repository.CocktailRepository
import com.example.presentation.ui.base.BaseViewModel
import com.example.presentation.ui.home.HomeReducer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RandomGeneratorViewModel @Inject constructor(
    private val repository: CocktailRepository
) : BaseViewModel<
        RandomGeneratorReducer.RandomGeneratorViewState,
        RandomGeneratorReducer.RandomGeneratorViewEvent,
        RandomGeneratorReducer.RandomGeneratorViewEffect>
    (initialState = RandomGeneratorReducer.RandomGeneratorViewState.initial(),
    reducer = RandomGeneratorReducer()
)
{
    fun onTextChange(text: String) {
        sendEvent(
            event = RandomGeneratorReducer.RandomGeneratorViewEvent.UpdateText(text = text)
        )
    }

    fun onButtonClick() {
        viewModelScope.launch {
            sendEvent(event = RandomGeneratorReducer.RandomGeneratorViewEvent.UpdateLoading(isLoading = true))
            delay(2000)
            sendEvent(event = RandomGeneratorReducer.RandomGeneratorViewEvent.UpdateLoading(isLoading = false))
        }
    }
}