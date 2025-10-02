package com.example.miappderecetas.ui.screens.recipe_detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.miappderecetas.data.model.Recipe
import com.example.miappderecetas.ui.screens.recipe_detail.RecipeDetailViewModel
import com.example.miappderecetas.ui.theme.MiappderecetasTheme
import androidx.compose.runtime.LaunchedEffect

@Composable
fun RecipeDetailScreen(
    navController: NavController,
    recipeDetailViewModel: RecipeDetailViewModel = viewModel()
) {
    val recipe by recipeDetailViewModel.recipe.collectAsState()
    val navBackStackEntry = navController.currentBackStackEntry
    val recipeName = navBackStackEntry?.arguments?.getString("recipeName") ?: ""

    LaunchedEffect(recipeName) {
        recipeDetailViewModel.loadRecipe(recipeName)
    }

    RecipeDetailScreenContent(
        recipe = recipe,
        onBack = { navController.popBackStack() }
    )
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreenContent(
    recipe: Recipe?,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(recipe?.name ?: "Detalle de Receta") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            item {
                recipe?.let {
                    Text(it.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Ingredientes:", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    it.ingredients.forEach { ingredient ->
                        Text("• $ingredient")
                    }
                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Preparación:", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(it.preparation)
                } ?: run {
                    Text("Receta no encontrada.")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecipeDetailPreview() {
    MiappderecetasTheme {
        val sampleRecipe = Recipe(
            name = "Majadito",
            ingredients = listOf("Arroz", "Huevo", "Plátano", "Pollo", "Urucú"),
            preparation = "Cocer el arroz. En una sartén, freír el pollo con urucú. Mezclar todo. Servir con huevo y plátano fritos."
        )
        RecipeDetailScreenContent(recipe = sampleRecipe, onBack = {})
    }
}