package com.smartgarden.app.domain.usecase

import com.smartgarden.app.domain.model.Plant
import com.smartgarden.app.domain.repository.PlantRepository
import javax.inject.Inject

class DeletePlantUseCase @Inject constructor(
    private val repository: PlantRepository
) {
    suspend operator fun invoke(plant: Plant) {
        repository.deletePlant(plant)
    }

    suspend operator fun invoke(id: Int) {
        repository.deletePlantById(id)
    }
}
