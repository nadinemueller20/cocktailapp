package com.example.presentation.ui.home

import com.example.domain.repository.CocktailRepository
import com.example.presentation.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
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

    fun onButtonClick() {

    }
}