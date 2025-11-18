package com.example.presentation

import androidx.lifecycle.ViewModel
import com.example.domain.repository.CocktailRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TestViewModel @Inject constructor(
    private val repository: CocktailRepository
) : ViewModel() {
    init {
        val test = repository.getCocktailData()
    }
}