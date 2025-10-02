package com.example.miappderecetas.ui.screens.add_recipe

import androidx.lifecycle.ViewModel
import com.example.miappderecetas.data.model.Recipe
import com.example.miappderecetas.data.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AddRecipeViewModel : ViewModel() {
    private val repository = RecipeRepository

    private val _uiState = MutableStateFlow(AddRecipeUiState())
    val uiState = _uiState.asStateFlow()

    fun onNameChange(name: String) {
        _uiState.update { it.copy(name = name) }
    }

    fun onNewIngredientChange(ingredient: String) {
        _uiState.update { it.copy(newIngredientText = ingredient) }
    }

    fun onPreparationChange(preparation: String) {
        _uiState.update { it.copy(preparation = preparation) }
    }

    fun addIngredient() {
        if (_uiState.value.newIngredientText.isNotBlank()) {
            val normalized = _uiState.value.newIngredientText.trim().replaceFirstChar { it.uppercase() }
            val updatedIngredients = _uiState.value.ingredients.toMutableList()
            if (!updatedIngredients.contains(normalized)) {
                updatedIngredients.add(normalized)
                _uiState.update {
                    it.copy(
                        ingredients = updatedIngredients,
                        newIngredientText = ""
                    )
                }
            } else {
                _uiState.update { it.copy(newIngredientText = "") }
            }
        }
    }

    fun saveRecipe(): Boolean {
        val state = _uiState.value
        if (state.name.isNotBlank() && state.ingredients.isNotEmpty() && state.preparation.isNotBlank()) {
            val newRecipe = Recipe(
                name = state.name,
                ingredients = state.ingredients,
                preparation = state.preparation
            )
            repository.addRecipe(newRecipe)
            return true
        }
        return false
    }
}

data class AddRecipeUiState(
    val name: String = "",
    val ingredients: List<String> = emptyList(),
    val newIngredientText: String = "",
    val preparation: String = ""
)
