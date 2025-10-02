package com.example.miappderecetas.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.miappderecetas.ui.theme.MiappderecetasTheme

@Composable
fun HomeScreen(
    navController: NavController,
    homeViewModel: HomeViewModel = viewModel()
) {
    val uiState by homeViewModel.uiState.collectAsState()
    val newIngredient by homeViewModel.newIngredient.collectAsState()

    HomeScreenContent(
        uiState = uiState,
        newIngredient = newIngredient,
        onIngredientClicked = { homeViewModel.onIngredientClicked(it) },
        onSearchClicked = {
            val selected = uiState.selectedIngredients.joinToString(",")
            if (selected.isNotEmpty()) {
                navController.navigate("recipe_list/$selected")
            }
        },
        onNewIngredientChange = { homeViewModel.onNewIngredientChange(it) },
        onAddNewIngredient = { homeViewModel.addNewIngredient() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenContent(
    uiState: HomeUiState,
    newIngredient: String,
    onIngredientClicked: (String) -> Unit,
    onSearchClicked: () -> Unit,
    onNewIngredientChange: (String) -> Unit,
    onAddNewIngredient: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Selecciona Ingredientes") })
        },
        bottomBar = {
            Button(
                onClick = onSearchClicked,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                enabled = uiState.selectedIngredients.isNotEmpty()
            ) {
                Text("Buscar Receta")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = newIngredient,
                    onValueChange = onNewIngredientChange,
                    label = { Text("Nuevo ingrediente") },
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                Button(onClick = onAddNewIngredient) {
                    Text("Agregar")
                }
            }
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp),
                contentPadding = PaddingValues(8.dp)
            ) {
                items(uiState.ingredients) { ingredient ->
                    val isSelected = uiState.selectedIngredients.contains(ingredient)
                    FilterChip(
                        selected = isSelected,
                        onClick = { onIngredientClicked(ingredient) },
                        label = { Text(ingredient) },
                        modifier = Modifier.padding(4.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    MiappderecetasTheme {
        val previewState = HomeUiState(
            ingredients = listOf("Arroz", "Huevo", "Pollo", "Tomate", "Queso", "Ajo"),
            selectedIngredients = setOf("Arroz", "Huevo")
        )
        HomeScreenContent(
            uiState = previewState,
            newIngredient = "",
            onIngredientClicked = {},
            onSearchClicked = {},
            onNewIngredientChange = {},
            onAddNewIngredient = {}
        )
    }
}
