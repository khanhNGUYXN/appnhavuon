package com.smartgarden.app.domain.model

data class Plant(
    val id: Int = 0,
    val name: String,
    val type: String,
    val moistureThreshold: Int,
    val lastWatered: Long,
    val healthStatus: String
)
