package com.smartgarden.app.data.mapper

import com.smartgarden.app.data.local.entity.PlantEntity
import com.smartgarden.app.domain.model.Plant

fun PlantEntity.toDomain(): Plant {
    return Plant(
        id = id,
        name = name,
        type = type,
        moistureThreshold = moistureThreshold,
        lastWatered = lastWatered,
        healthStatus = healthStatus
    )
}

fun Plant.toEntity(): PlantEntity {
    return PlantEntity(
        id = id,
        name = name,
        type = type,
        moistureThreshold = moistureThreshold,
        lastWatered = lastWatered,
        healthStatus = healthStatus
    )
}
