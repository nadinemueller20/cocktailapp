package com.example.presentation.ui.search

import androidx.lifecycle.viewModelScope
import com.example.domain.repository.CocktailRepository
import com.example.presentation.ui.base.BaseViewModel
import com.example.presentation.ui.home.HomeReducer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: CocktailRepository
) : BaseViewModel<
        SearchReducer.SearchViewState,
        SearchReducer.SearchViewEvent,
        SearchReducer.SearchViewEffect>
    (initialState = SearchReducer.SearchViewState.initial(),
    reducer = SearchReducer()
)
{
    fun onTextChange(text: String) {
        sendEvent(
            event = SearchReducer.SearchViewEvent.UpdateText(text = text)
        )
    }

    fun onButtonClick() {
        viewModelScope.launch {
            sendEvent(event = SearchReducer.SearchViewEvent.UpdateLoading(isLoading = true))
            delay(2000)
            sendEvent(event = SearchReducer.SearchViewEvent.UpdateLoading(isLoading = false))
        }
    }
}