package com.smartgarden.app.data.repository

import com.smartgarden.app.data.local.dao.PlantDao
import com.smartgarden.app.data.mapper.toDomain
import com.smartgarden.app.data.mapper.toEntity
import com.smartgarden.app.domain.model.Plant
import com.smartgarden.app.domain.repository.PlantRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PlantRepositoryImpl @Inject constructor(
    private val plantDao: PlantDao
) : PlantRepository {
    override fun getAllPlants(): Flow<List<Plant>> {
        return plantDao.getAllPlants().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getPlantById(id: Int): Plant? {
        return plantDao.getPlantById(id)?.toDomain()
    }

    override suspend fun insertPlant(plant: Plant): Long {
        return plantDao.insertPlant(plant.toEntity())
    }

    override suspend fun updatePlant(plant: Plant) {
        plantDao.updatePlant(plant.toEntity())
    }

    override suspend fun deletePlant(plant: Plant) {
        plantDao.deletePlant(plant.toEntity())
    }

    override suspend fun deletePlantById(id: Int) {
        plantDao.deletePlantById(id)
    }
}
