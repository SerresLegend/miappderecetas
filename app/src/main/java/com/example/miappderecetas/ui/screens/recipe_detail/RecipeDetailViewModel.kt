package com.example.miappderecetas.ui.screens.recipe_detail

import androidx.lifecycle.ViewModel
import com.example.miappderecetas.data.model.Recipe
import com.example.miappderecetas.data.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RecipeDetailViewModel : ViewModel() {
    private val repository = RecipeRepository

    private val _recipe = MutableStateFlow<Recipe?>(null)
    val recipe: StateFlow<Recipe?> = _recipe.asStateFlow()

    fun loadRecipe(recipeName: String) {
        _recipe.value = repository.getRecipeByName(recipeName)
    }
}
