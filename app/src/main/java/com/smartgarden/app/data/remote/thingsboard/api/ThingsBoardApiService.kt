package com.smartgarden.app.data.remote.thingsboard.api

import com.smartgarden.app.data.remote.thingsboard.model.*
import retrofit2.Response
import retrofit2.http.*

interface ThingsBoardApiService {
    
    // Authentication
    @POST("api/auth/login")
    suspend fun login(
        @Body loginRequest: com.smartgarden.app.data.remote.thingsboard.model.LoginRequest
    ): Response<com.smartgarden.app.data.remote.thingsboard.model.LoginResponse>
    
    // Device Management
    @GET("api/tenant/devices")
    suspend fun getDevices(
        @Header("X-Authorization") token: String,
        @Query("pageSize") pageSize: Int = 10,
        @Query("page") page: Int = 0
    ): Response<DeviceListResponse>

    @GET("api/device/{deviceId}")
    suspend fun getDeviceById(
        @Header("X-Authorization") token: String,
        @Path("deviceId") deviceId: String
    ): Response<DeviceResponse>

    @POST("api/device")
    suspend fun createDevice(
        @Header("X-Authorization") token: String,
        @Body device: ThingsBoardDevice
    ): Response<DeviceResponse>

    @POST("api/device")
    suspend fun updateDevice(
        @Header("X-Authorization") token: String,
        @Body device: ThingsBoardDevice
    ): Response<DeviceResponse>

    @DELETE("api/device/{deviceId}")
    suspend fun deleteDevice(
        @Header("X-Authorization") token: String,
        @Path("deviceId") deviceId: String
    ): Response<Unit>

    // Telemetry Data
    @POST("api/plugins/telemetry/{deviceId}/timeseries/ANY")
    suspend fun postTelemetry(
        @Header("X-Authorization") token: String,
        @Path("deviceId") deviceId: String,
        @Body telemetry: TelemetryRequest
    ): Response<Unit>

    @GET("api/plugins/telemetry/{deviceId}/values/timeseries")
    suspend fun getTelemetry(
        @Header("X-Authorization") token: String,
        @Path("deviceId") deviceId: String,
        @Query("keys") keys: String,
        @Query("startTs") startTs: Long? = null,
        @Query("endTs") endTs: Long? = null
    ): Response<TelemetryResponse>

    // Attributes
    @POST("api/plugins/telemetry/{deviceId}/attributes/SERVER_SCOPE")
    suspend fun postAttributes(
        @Header("X-Authorization") token: String,
        @Path("deviceId") deviceId: String,
        @Body attributes: AttributesRequest
    ): Response<Unit>

    @GET("api/plugins/telemetry/{deviceId}/values/attributes")
    suspend fun getAttributes(
        @Header("X-Authorization") token: String,
        @Path("deviceId") deviceId: String
    ): Response<AttributesResponse>
}
