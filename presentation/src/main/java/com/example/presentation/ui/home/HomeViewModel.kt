package com.example.presentation.ui.home

import android.R.attr.text
import androidx.lifecycle.viewModelScope
import com.example.domain.repository.CocktailRepository
import com.example.presentation.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: CocktailRepository
) : BaseViewModel<
        HomeReducer.HomeViewState,
        HomeReducer.HomeViewEvent,
        HomeReducer.HomeViewEffect>
    (initialState = HomeReducer.HomeViewState.initial(),
    reducer = HomeReducer()
)
{
    fun onTextChange(text: String) {
        sendEvent(
            event = HomeReducer.HomeViewEvent.UpdateText(text = text)
        )
    }

    fun onButtonClick() {
        viewModelScope.launch {
            sendEvent(event = HomeReducer.HomeViewEvent.UpdateLoading(isLoading = true))
            delay(2000)
            sendEvent(event = HomeReducer.HomeViewEvent.UpdateLoading(isLoading = false))
        }
    }
}