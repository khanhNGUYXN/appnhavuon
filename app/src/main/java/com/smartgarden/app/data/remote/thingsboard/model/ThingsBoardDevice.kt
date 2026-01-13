package com.smartgarden.app.data.remote.thingsboard.model

import com.google.gson.annotations.SerializedName

data class ThingsBoardDevice(
    @SerializedName("id")
    val id: DeviceId?,
    @SerializedName("createdTime")
    val createdTime: Long?,
    @SerializedName("name")
    val name: String,
    @SerializedName("type")
    val type: String?,
    @SerializedName("label")
    val label: String?
)

data class DeviceId(
    @SerializedName("id")
    val id: String,
    @SerializedName("entityType")
    val entityType: String = "DEVICE"
)

data class DeviceResponse(
    @SerializedName("id")
    val id: DeviceId,
    @SerializedName("createdTime")
    val createdTime: Long,
    @SerializedName("name")
    val name: String,
    @SerializedName("type")
    val type: String?,
    @SerializedName("label")
    val label: String?
)

data class DeviceListResponse(
    @SerializedName("data")
    val data: List<DeviceResponse>?,
    @SerializedName("hasNext")
    val hasNext: Boolean?,
    @SerializedName("totalElements")
    val totalElements: Int?
)
