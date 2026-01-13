package com.smartgarden.app.domain.usecase

import com.smartgarden.app.domain.model.Plant
import com.smartgarden.app.domain.repository.PlantRepository
import javax.inject.Inject

class AddPlantUseCase @Inject constructor(
    private val repository: PlantRepository
) {
    suspend operator fun invoke(plant: Plant): Long {
        return repository.insertPlant(plant)
    }
}
