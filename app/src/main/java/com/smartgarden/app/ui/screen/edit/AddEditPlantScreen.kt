package com.smartgarden.app.ui.screen.edit

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.smartgarden.app.domain.model.Plant
import com.smartgarden.app.ui.components.PlantForm
import com.smartgarden.app.ui.viewmodel.PlantViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditPlantScreen(
    plantId: Int = 0,
    onNavigateBack: () -> Unit,
    viewModel: PlantViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var plant by remember {
        mutableStateOf(
            if (plantId == 0) {
                Plant(
                    name = "",
                    type = "",
                    moistureThreshold = 50,
                    lastWatered = System.currentTimeMillis(),
                    healthStatus = "Tốt"
                )
            } else {
                uiState.plants.firstOrNull { it.id == plantId }
                    ?: Plant(
                        name = "",
                        type = "",
                        moistureThreshold = 50,
                        lastWatered = System.currentTimeMillis(),
                        healthStatus = "Tốt"
                    )
            }
        )
    }

    LaunchedEffect(plantId) {
        if (plantId != 0) {
            val existingPlant = uiState.plants.firstOrNull { it.id == plantId }
            if (existingPlant != null) {
                plant = existingPlant
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (plantId == 0) "Thêm cây mới" else "Chỉnh sửa cây") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Quay lại"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            PlantForm(
                plant = plant,
                onPlantChange = { plant = it }
            )

            Button(
                onClick = {
                    if (plantId == 0) {
                        viewModel.addPlant(plant)
                    } else {
                        viewModel.updatePlant(plant.copy(id = plantId))
                    }
                    onNavigateBack()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = plant.name.isNotBlank() && plant.type.isNotBlank()
            ) {
                Text(if (plantId == 0) "Thêm cây" else "Cập nhật")
            }

            if (uiState.isLoading) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }
        }
    }
}
