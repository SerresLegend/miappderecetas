package com.example.miappderecetas.ui.screens.add_recipe

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.miappderecetas.ui.theme.MiappderecetasTheme
@Composable
fun AddRecipeScreen(
    navController: NavController,
    addRecipeViewModel: AddRecipeViewModel = viewModel()
) {
    val uiState by addRecipeViewModel.uiState.collectAsState()
    val context = LocalContext.current

    AddRecipeScreenContent(
        uiState = uiState,
        onNameChange = { addRecipeViewModel.onNameChange(it) },
        onNewIngredientChange = { addRecipeViewModel.onNewIngredientChange(it) },
        onPreparationChange = { addRecipeViewModel.onPreparationChange(it) },
        onAddIngredient = { addRecipeViewModel.addIngredient() },
        onSaveRecipe = {
            val success = addRecipeViewModel.saveRecipe()
            if (success) {
                Toast.makeText(context, "Receta guardada", Toast.LENGTH_SHORT).show()
                val ingredientes = addRecipeViewModel.uiState.value.ingredients.joinToString(",")
                navController.navigate("recipe_list/$ingredientes") {
                    popUpTo("home") { inclusive = false }
                }
            } else {
                Toast.makeText(context, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            }
        },
        onBack = { navController.popBackStack() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecipeScreenContent(
    uiState: AddRecipeUiState,
    onNameChange: (String) -> Unit,
    onNewIngredientChange: (String) -> Unit,
    onPreparationChange: (String) -> Unit,
    onAddIngredient: () -> Unit,
    onSaveRecipe: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agregar Nueva Receta") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                OutlinedTextField(
                    value = uiState.name,
                    onValueChange = onNameChange,
                    label = { Text("Nombre de la receta") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = uiState.newIngredientText,
                        onValueChange = onNewIngredientChange,
                        label = { Text("Ingrediente") },
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = onAddIngredient) {
                        Text("Añadir")
                    }
                }
            }

            if (uiState.ingredients.isNotEmpty()) {
                item { Text("Ingredientes agregados:") }
                items(uiState.ingredients) { ingredient ->
                    Text("• $ingredient")
                }
            }

            item {
                OutlinedTextField(
                    value = uiState.preparation,
                    onValueChange = onPreparationChange,
                    label = { Text("Preparación") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                )
            }

            item {
                Button(
                    onClick = onSaveRecipe,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Guardar Receta")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddRecipeScreenPreview() {
    MiappderecetasTheme {
        val previewState = AddRecipeUiState(
            name = "Sopa de Maní",
            ingredients = listOf("Maní", "Papas", "Fideo"),
            newIngredientText = "Carne",
            preparation = "Hervir todo junto."
        )
        AddRecipeScreenContent(
            uiState = previewState,
            onNameChange = {},
            onNewIngredientChange = {},
            onPreparationChange = {},
            onAddIngredient = {},
            onSaveRecipe = {},
            onBack = {}
        )
    }
}