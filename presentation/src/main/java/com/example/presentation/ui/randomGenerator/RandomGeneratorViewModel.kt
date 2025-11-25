package com.example.presentation.ui.randomGenerator

import android.R.attr.name
import androidx.lifecycle.viewModelScope
import com.example.domain.repository.CocktailRepository
import com.example.domain.usecase.GetRandomCocktailUseCase
import com.example.presentation.ui.base.BaseViewModel
import com.example.presentation.ui.home.HomeReducer
import com.example.presentation.ui.search.SearchReducer
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RandomGeneratorViewModel @Inject constructor(
    private val useCase: GetRandomCocktailUseCase,
    reducer: RandomGeneratorReducer
) : BaseViewModel<
        RandomGeneratorReducer.RandomGeneratorViewState,
        RandomGeneratorReducer.RandomGeneratorViewEvent,
        RandomGeneratorReducer.RandomGeneratorViewEffect>
    (initialState = RandomGeneratorReducer.RandomGeneratorViewState.initial(),
    reducer = reducer
)
{
    fun onButtonClick() {
        viewModelScope.launch {
            sendEvent(event = RandomGeneratorReducer.RandomGeneratorViewEvent.UpdateLoading(isLoading = true))

            try {
                val result = useCase()
                sendEvent(event = RandomGeneratorReducer.RandomGeneratorViewEvent.UpdateResult(result = "- ${result.name} (${result.id})"))
            } catch (e: Exception) {
                sendEvent(event = RandomGeneratorReducer.RandomGeneratorViewEvent.UpdateResult("Error : ${e.message}"))
            }

        }
    }
}