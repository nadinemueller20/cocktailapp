package com.example.presentation.ui.cocktailPage

import androidx.lifecycle.viewModelScope
import com.example.domain.usecase.GetCocktailDetailsUseCase
import com.example.presentation.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CocktailPageViewModel @Inject constructor(
    private val useCase: GetCocktailDetailsUseCase,
    reducer: CocktailPageReducer
) : BaseViewModel<
        CocktailPageReducer.CocktailPageViewState,
        CocktailPageReducer.CocktailPageViewEvent,
        CocktailPageReducer.CocktailPageViewEffect>
    (initialState = CocktailPageReducer.CocktailPageViewState.initial(),
    reducer = reducer
)
{

    fun fetchCocktailDetails(id: String) {
        viewModelScope.launch {
            sendEvent(CocktailPageReducer.CocktailPageViewEvent.UpdateLoading(true))

            try {
                val result = useCase(id)

                if (result != null) {
                    sendEvent(event = CocktailPageReducer.CocktailPageViewEvent.UpdateCocktailInfo(result = result))
                } else {
                    sendEvent(CocktailPageReducer.CocktailPageViewEvent.UpdateError("No cocktail found with id ${id}"))
                }
            } catch (e: Exception) {
                sendEvent(CocktailPageReducer.CocktailPageViewEvent.UpdateError("Error : ${e.message}"))
            }

        }
    }
}