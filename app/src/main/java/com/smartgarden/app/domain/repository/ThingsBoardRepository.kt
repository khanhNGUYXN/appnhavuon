package com.smartgarden.app.domain.repository

import com.smartgarden.app.data.remote.thingsboard.model.*

interface ThingsBoardRepository {
    suspend fun getDevices(pageSize: Int = 10, page: Int = 0): Result<DeviceListResponse>
    suspend fun getDeviceById(deviceId: String): Result<DeviceResponse>
    suspend fun createDevice(device: ThingsBoardDevice): Result<DeviceResponse>
    suspend fun updateDevice(device: ThingsBoardDevice): Result<DeviceResponse>
    suspend fun deleteDevice(deviceId: String): Result<Unit>
    suspend fun postTelemetry(deviceId: String, telemetry: TelemetryRequest): Result<Unit>
    suspend fun getTelemetry(
        deviceId: String,
        keys: String = "temperature,humidity,moisture",
        startTs: Long? = null,
        endTs: Long? = null
    ): Result<TelemetryResponse>
    suspend fun postAttributes(deviceId: String, attributes: AttributesRequest): Result<Unit>
    suspend fun getAttributes(deviceId: String): Result<AttributesResponse>
}
