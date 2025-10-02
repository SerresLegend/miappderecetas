package com.example.miappderecetas.ui.screens.home

import androidx.lifecycle.ViewModel
import com.example.miappderecetas.data.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeViewModel : ViewModel() {
    private val repository = RecipeRepository

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _newIngredient = MutableStateFlow("")
    val newIngredient = _newIngredient.asStateFlow()

    init {
        _uiState.value = HomeUiState(ingredients = repository.getIngredients().distinct().sorted())
    }

    fun onIngredientClicked(ingredient: String) {
        _uiState.update { currentState ->
            val selected = currentState.selectedIngredients.toMutableSet()
            if (selected.contains(ingredient)) {
                selected.remove(ingredient)
            } else {
                selected.add(ingredient)
            }
            currentState.copy(selectedIngredients = selected)
        }
    }

    fun onNewIngredientChange(value: String) {
        _newIngredient.value = value
    }

    fun addNewIngredient() {
        val ingredient = _newIngredient.value.trim()
        if (ingredient.isNotEmpty()) {
            repository.addIngredient(ingredient)
            _uiState.update { it.copy(ingredients = repository.getIngredients()) }
            _newIngredient.value = ""
        }
    }
}

data class HomeUiState(
    val ingredients: List<String> = emptyList(),
    val selectedIngredients: Set<String> = emptySet()
)
