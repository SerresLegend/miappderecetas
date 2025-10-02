package com.example.miappderecetas.ui.screens.recipe_list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.miappderecetas.data.model.Recipe
import com.example.miappderecetas.ui.theme.MiappderecetasTheme

@Composable
fun RecipeListScreen(
    navController: NavController,
    recipeListViewModel: RecipeListViewModel = viewModel()
) {
    val recipes by recipeListViewModel.recipes.collectAsState()
    val navBackStackEntry = navController.currentBackStackEntry
    val ingredientsString = navBackStackEntry?.arguments?.getString("ingredients") ?: ""
    val selectedIngredients = ingredientsString.split(",").filter { it.isNotBlank() }

    LaunchedEffect(ingredientsString) {
        recipeListViewModel.loadRecipes(selectedIngredients)
    }

    RecipeListScreenContent(
        recipes = recipes,
        onRecipeClick = { recipeName ->
            navController.navigate("recipe_detail/$recipeName")
        },
        onAddRecipeClick = {
            navController.navigate("add_recipe")
        },
        onBack = {
            navController.navigate("home") {
                popUpTo("home") { inclusive = true }
            }
        }
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeListScreenContent(
    recipes: List<Recipe>,
    onRecipeClick: (String) -> Unit,
    onAddRecipeClick: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recetas Encontradas") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        if (recipes.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("No hay recetas con esos ingredientes.", fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = onAddRecipeClick) {
                        Text("¿Quieres agregar una?")
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
            ) {
                items(recipes) { recipe ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable { onRecipeClick(recipe.name) }
                    ) {
                        Text(
                            text = recipe.name,
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true, name = "Con Recetas")
@Composable
fun RecipeListPreview() {
    MiappderecetasTheme {
        val sampleRecipes = listOf(
            Recipe("Majadito", emptyList(), ""),
            Recipe("Arrocito con huevo", emptyList(), "")
        )
        RecipeListScreenContent(
            recipes = sampleRecipes,
            onRecipeClick = {},
            onAddRecipeClick = {},
            onBack = {}
        )
    }
}

@Preview(showBackground = true, name = "Sin Recetas")
@Composable
fun EmptyRecipeListPreview() {
    MiappderecetasTheme {
        RecipeListScreenContent(
            recipes = emptyList(),
            onRecipeClick = {},
            onAddRecipeClick = {},
            onBack = {}
        )
    }
}
