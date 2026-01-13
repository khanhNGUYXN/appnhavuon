package com.smartgarden.app.data.remote.thingsboard.repository

import com.smartgarden.app.data.local.preferences.PreferencesManager
import com.smartgarden.app.data.remote.thingsboard.api.ThingsBoardApiModule
import com.smartgarden.app.data.remote.thingsboard.api.ThingsBoardApiService
import com.smartgarden.app.data.remote.thingsboard.model.*
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ThingsBoardRepositoryImpl @Inject constructor(
    private val apiModule: ThingsBoardApiModule,
    private val preferencesManager: PreferencesManager
) : com.smartgarden.app.domain.repository.ThingsBoardRepository {
    private suspend fun getApiService(): ThingsBoardApiService? {
        val url = preferencesManager.thingsBoardUrlFlow.first()
        val token = preferencesManager.thingsBoardTokenFlow.first()
        
        return if (!url.isNullOrBlank() && !token.isNullOrBlank()) {
            apiModule.createApiService(url)
        } else {
            null
        }
    }

    private suspend fun getToken(): String? {
        return preferencesManager.thingsBoardTokenFlow.first()
    }

    private suspend fun getJwtToken(): String? {
        // Ưu tiên JWT token, nếu không có thì thử login
        val jwtToken = preferencesManager.thingsBoardJwtTokenFlow.first()
        if (!jwtToken.isNullOrBlank()) {
            return jwtToken
        }
        
        // Thử login để lấy JWT token
        val username = preferencesManager.thingsBoardUsernameFlow.first()
        val password = preferencesManager.thingsBoardPasswordFlow.first()
        if (!username.isNullOrBlank() && !password.isNullOrBlank()) {
            val apiService = getApiService() ?: return null
            try {
                val loginRequest = com.smartgarden.app.data.remote.thingsboard.model.LoginRequest(username, password)
                val response = apiService.login(loginRequest)
                if (response.isSuccessful && response.body() != null) {
                    val jwt = response.body()!!.token
                    preferencesManager.setThingsBoardJwtToken(jwt)
                    return jwt
                }
            } catch (e: Exception) {
                // Login failed, return null
            }
        }
        
        return null
    }

    override suspend fun getDevices(pageSize: Int, page: Int): Result<DeviceListResponse> {
        return try {
            val apiService = getApiService() ?: return Result.failure(
                Exception("ThingsBoard chưa được cấu hình. Vui lòng cấu hình URL và Token trong Settings.")
            )
            // Tenant APIs cần JWT token
            val jwtToken = getJwtToken() ?: return Result.failure(
                Exception("Cần JWT token để truy cập tenant APIs. Vui lòng cấu hình Username/Password hoặc JWT Token trong Settings.")
            )
            
            val response = apiService.getDevices("Bearer $jwtToken", pageSize, page)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Lỗi: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getDeviceById(deviceId: String): Result<DeviceResponse> {
        return try {
            val apiService = getApiService() ?: return Result.failure(
                Exception("ThingsBoard chưa được cấu hình")
            )
            val jwtToken = getJwtToken() ?: return Result.failure(
                Exception("Cần JWT token để truy cập tenant APIs")
            )
            
            val response = apiService.getDeviceById("Bearer $jwtToken", deviceId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Lỗi: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createDevice(device: ThingsBoardDevice): Result<DeviceResponse> {
        return try {
            val apiService = getApiService() ?: return Result.failure(
                Exception("ThingsBoard chưa được cấu hình")
            )
            val jwtToken = getJwtToken() ?: return Result.failure(
                Exception("Cần JWT token để truy cập tenant APIs")
            )
            
            val response = apiService.createDevice("Bearer $jwtToken", device)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Lỗi: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateDevice(device: ThingsBoardDevice): Result<DeviceResponse> {
        return try {
            val apiService = getApiService() ?: return Result.failure(
                Exception("ThingsBoard chưa được cấu hình")
            )
            val jwtToken = getJwtToken() ?: return Result.failure(
                Exception("Cần JWT token để truy cập tenant APIs")
            )
            
            val response = apiService.updateDevice("Bearer $jwtToken", device)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Lỗi: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteDevice(deviceId: String): Result<Unit> {
        return try {
            val apiService = getApiService() ?: return Result.failure(
                Exception("ThingsBoard chưa được cấu hình")
            )
            val jwtToken = getJwtToken() ?: return Result.failure(
                Exception("Cần JWT token để truy cập tenant APIs")
            )
            
            val response = apiService.deleteDevice("Bearer $jwtToken", deviceId)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Lỗi: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun postTelemetry(deviceId: String, telemetry: TelemetryRequest): Result<Unit> {
        return try {
            val apiService = getApiService() ?: return Result.failure(
                Exception("ThingsBoard chưa được cấu hình")
            )
            // Device Access Token không cần "Bearer" prefix
            val token = getToken() ?: return Result.failure(Exception("Device Access Token không tồn tại"))
            
            val response = apiService.postTelemetry(token, deviceId, telemetry)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Lỗi: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getTelemetry(
        deviceId: String,
        keys: String,
        startTs: Long?,
        endTs: Long?
    ): Result<TelemetryResponse> {
        return try {
            val apiService = getApiService() ?: return Result.failure(
                Exception("ThingsBoard chưa được cấu hình")
            )
            // Device Access Token không cần "Bearer" prefix
            val token = getToken() ?: return Result.failure(Exception("Device Access Token không tồn tại"))
            
            val response = apiService.getTelemetry(token, deviceId, keys, startTs, endTs)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Lỗi: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun postAttributes(deviceId: String, attributes: AttributesRequest): Result<Unit> {
        return try {
            val apiService = getApiService() ?: return Result.failure(
                Exception("ThingsBoard chưa được cấu hình")
            )
            // Device Access Token không cần "Bearer" prefix
            val token = getToken() ?: return Result.failure(Exception("Device Access Token không tồn tại"))
            
            val response = apiService.postAttributes(token, deviceId, attributes)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Lỗi: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getAttributes(deviceId: String): Result<AttributesResponse> {
        return try {
            val apiService = getApiService() ?: return Result.failure(
                Exception("ThingsBoard chưa được cấu hình")
            )
            // Device Access Token không cần "Bearer" prefix
            val token = getToken() ?: return Result.failure(Exception("Device Access Token không tồn tại"))
            
            val response = apiService.getAttributes(token, deviceId)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Lỗi: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
