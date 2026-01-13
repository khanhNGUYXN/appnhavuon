package com.smartgarden.app.data.remote.thingsboard.model

import com.google.gson.annotations.SerializedName

data class AttributesRequest(
    @SerializedName("plantName")
    val plantName: String? = null,
    @SerializedName("plantType")
    val plantType: String? = null,
    @SerializedName("healthStatus")
    val healthStatus: String? = null,
    @SerializedName("moistureThreshold")
    val moistureThreshold: Int? = null
)

data class AttributesResponse(
    @SerializedName("plantName")
    val plantName: String?,
    @SerializedName("plantType")
    val plantType: String?,
    @SerializedName("healthStatus")
    val healthStatus: String?,
    @SerializedName("moistureThreshold")
    val moistureThreshold: Int?
)
