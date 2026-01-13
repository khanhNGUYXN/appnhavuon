package com.smartgarden.app.domain.usecase

import com.smartgarden.app.domain.model.Plant
import com.smartgarden.app.domain.repository.PlantRepository
import javax.inject.Inject

class GetPlantByIdUseCase @Inject constructor(
    private val repository: PlantRepository
) {
    suspend operator fun invoke(id: Int): Plant? {
        return repository.getPlantById(id)
    }
}
