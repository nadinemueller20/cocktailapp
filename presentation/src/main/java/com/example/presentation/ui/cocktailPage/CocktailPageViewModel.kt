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
    /*fun onTextChange(text: String) {
        sendEvent(
            event = CocktailPageReducer.CocktailPageViewEvent.UpdateText(text = text)
        )
    }*/

    /*fun onButtonClick() {
        val id = state.value.text

        viewModelScope.launch {
            sendEvent(event = CocktailPageReducer.CocktailPageViewEvent.UpdateLoading(isLoading = true))

            try {
                // 2. API Call
                val result = useCase(id)

                // 3. Formating results
                if (result != null) {
                    sendEvent(event = CocktailPageReducer.CocktailPageViewEvent.UpdateResult(result = "Cocktail : ${result.name}"))
                    sendEvent(event = CocktailPageReducer.CocktailPageViewEvent.UpdateImage(imageURL = result.imageUrl))
                } else {
                    sendEvent(event = CocktailPageReducer.CocktailPageViewEvent.UpdateResult(result = "No cocktail corresponding to id ${id}"))
                    sendEvent(event = CocktailPageReducer.CocktailPageViewEvent.UpdateImage(imageURL = ""))
                }

                // 4. Error gestion
            } catch (e: Exception) {
                sendEvent(CocktailPageReducer.CocktailPageViewEvent.UpdateResult("Error : ${e.message}"))
            }
        }
    }*/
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