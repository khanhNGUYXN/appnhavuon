package com.smartgarden.app.data.remote.thingsboard.model

import com.google.gson.annotations.SerializedName

data class TelemetryData(
    @SerializedName("temperature")
    val temperature: Double?,
    @SerializedName("humidity")
    val humidity: Double?,
    @SerializedName("moisture")
    val moisture: Double?,
    @SerializedName("ts")
    val timestamp: Long?
)

data class TelemetryRequest(
    @SerializedName("temperature")
    val temperature: Double? = null,
    @SerializedName("humidity")
    val humidity: Double? = null,
    @SerializedName("moisture")
    val moisture: Double? = null
)

data class TelemetryResponse(
    @SerializedName("temperature")
    val temperature: List<TelemetryValue>?,
    @SerializedName("humidity")
    val humidity: List<TelemetryValue>?,
    @SerializedName("moisture")
    val moisture: List<TelemetryValue>?
)

data class TelemetryValue(
    @SerializedName("value")
    val value: Double,
    @SerializedName("ts")
    val timestamp: Long
)
