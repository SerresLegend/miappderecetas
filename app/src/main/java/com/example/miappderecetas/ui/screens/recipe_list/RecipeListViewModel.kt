package com.example.miappderecetas.ui.screens.recipe_list

import androidx.lifecycle.ViewModel
import com.example.miappderecetas.data.model.Recipe
import com.example.miappderecetas.data.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RecipeListViewModel : ViewModel() {
    private val repository = RecipeRepository

    private val _recipes = MutableStateFlow<List<Recipe>>(emptyList())
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    fun loadRecipes(selectedIngredients: List<String>) {
        _recipes.value = repository.findRecipesByIngredients(selectedIngredients)
    }
}
