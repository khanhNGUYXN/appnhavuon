package com.smartgarden.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.smartgarden.app.domain.model.Plant

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlantForm(
    plant: Plant,
    onPlantChange: (Plant) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = plant.name,
            onValueChange = { onPlantChange(plant.copy(name = it)) },
            label = { Text("Tên cây") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = plant.type,
            onValueChange = { onPlantChange(plant.copy(type = it)) },
            label = { Text("Loại cây (Ví dụ: Rau, Hoa, Cây cảnh)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = plant.moistureThreshold.toString(),
            onValueChange = {
                val value = it.toIntOrNull() ?: 0
                if (value in 0..100) {
                    onPlantChange(plant.copy(moistureThreshold = value))
                }
            },
            label = { Text("Độ ẩm lý tưởng (%)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        var expanded by remember { mutableStateOf(false) }
        val healthStatusOptions = listOf("Tốt", "Cần chăm sóc", "Cảnh báo")

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = plant.healthStatus,
                onValueChange = { },
                readOnly = true,
                label = { Text("Trạng thái sức khỏe") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                healthStatusOptions.forEach { status ->
                    DropdownMenuItem(
                        text = { Text(status) },
                        onClick = {
                            onPlantChange(plant.copy(healthStatus = status))
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}
