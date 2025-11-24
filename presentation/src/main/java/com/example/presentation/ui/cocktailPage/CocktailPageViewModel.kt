package com.example.presentation.ui.cocktailPage

import androidx.lifecycle.viewModelScope
import com.example.domain.repository.CocktailRepository
import com.example.presentation.ui.base.BaseViewModel
import com.example.presentation.ui.home.HomeReducer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CocktailPageViewModel @Inject constructor(
    private val repository: CocktailRepository
) : BaseViewModel<
        CocktailPageReducer.CocktailPageViewState,
        CocktailPageReducer.CocktailPageViewEvent,
        CocktailPageReducer.CocktailPageViewEffect>
    (initialState = CocktailPageReducer.CocktailPageViewState.initial(),
    reducer = CocktailPageReducer()
)
{
    fun onTextChange(text: String) {
        sendEvent(
            event = CocktailPageReducer.CocktailPageViewEvent.UpdateText(text = text)
        )
    }

    fun onButtonClick() {
        viewModelScope.launch {
            sendEvent(event = CocktailPageReducer.CocktailPageViewEvent.UpdateLoading(isLoading = true))
            delay(2000)
            sendEvent(event = CocktailPageReducer.CocktailPageViewEvent.UpdateLoading(isLoading = false))
        }
    }
}