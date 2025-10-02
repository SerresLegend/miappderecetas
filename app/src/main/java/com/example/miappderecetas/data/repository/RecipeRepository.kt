package com.example.miappderecetas.data.repository

import com.example.miappderecetas.data.model.Recipe

object RecipeRepository {
    private val initialIngredients = mutableListOf("Lechuga", "Arroz", "Huevo", "Tomate", "Pollo", "Queso", "Fideo largo", "Ajo", "Plátano", "Urucú")
    private val recipes = mutableListOf(
        Recipe(
            name = "Majadito",
            ingredients = listOf("Arroz", "Huevo", "Plátano", "Pollo", "Urucú"),
            preparation = "Cocer el arroz. En una sartén, freír el pollo con urucú. Mezclar todo. Servir con huevo y plátano fritos."
        ),
        Recipe(
            name = "Arrocito con huevo",
            ingredients = listOf("Arroz", "Huevo"),
            preparation = "Cocer el arroz. Freír el huevo. Servir el huevo encima del arroz."
        )
    )

    fun addIngredient(ingredient: String) {
        val normalized = ingredient.trim().replaceFirstChar { it.uppercase() }
        if (normalized.isNotBlank() && !initialIngredients.contains(normalized)) {
            initialIngredients.add(normalized)
        }
    }

    fun getRecipes(): List<Recipe> {
        return recipes
    }

    fun getRecipeByName(name: String): Recipe? {
        return recipes.find { it.name == name }
    }

    fun getIngredients(): List<String> {
        return initialIngredients.sorted()
    }

    fun addRecipe(recipe: Recipe) {
        recipes.add(recipe)
        recipe.ingredients.forEach { ingredient ->
            if (!initialIngredients.contains(ingredient)) {
                initialIngredients.add(ingredient)
            }
        }
    }

    fun findRecipesByIngredients(selectedIngredients: List<String>): List<Recipe> {
        if (selectedIngredients.isEmpty()) return emptyList()
        return recipes.filter { recipe ->
            selectedIngredients.containsAll(recipe.ingredients)
        }
    }
}