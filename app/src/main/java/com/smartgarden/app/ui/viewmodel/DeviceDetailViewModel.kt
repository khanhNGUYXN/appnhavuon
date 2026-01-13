package com.smartgarden.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartgarden.app.data.remote.thingsboard.model.AttributesResponse
import com.smartgarden.app.data.remote.thingsboard.model.DeviceResponse
import com.smartgarden.app.data.remote.thingsboard.model.TelemetryResponse
import com.smartgarden.app.domain.usecase.thingsboard.GetAttributesUseCase
import com.smartgarden.app.domain.usecase.thingsboard.GetDeviceByIdUseCase
import com.smartgarden.app.domain.usecase.thingsboard.GetLatestTelemetryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DeviceDetailUiState(
    val device: DeviceResponse? = null,
    val latestTelemetry: TelemetryResponse? = null,
    val attributes: AttributesResponse? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class DeviceDetailViewModel @Inject constructor(
    private val getDeviceByIdUseCase: GetDeviceByIdUseCase,
    private val getLatestTelemetryUseCase: GetLatestTelemetryUseCase,
    private val getAttributesUseCase: GetAttributesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(DeviceDetailUiState())
    val uiState: StateFlow<DeviceDetailUiState> = _uiState.asStateFlow()

    fun loadDeviceDetails(deviceId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            // Load device info
            val deviceResult = getDeviceByIdUseCase(deviceId)
            deviceResult.getOrElse { error ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = error.message ?: "Không thể tải thông tin device"
                )
                return@launch
            }

            val device = deviceResult.getOrNull()
            _uiState.value = _uiState.value.copy(device = device)

            // Load latest telemetry
            val telemetryResult = getLatestTelemetryUseCase(deviceId)
            telemetryResult.getOrElse {
                // Telemetry có thể không có, không phải lỗi nghiêm trọng
            }

            // Load attributes
            val attributesResult = getAttributesUseCase(deviceId)
            attributesResult.getOrElse {
                // Attributes có thể không có, không phải lỗi nghiêm trọng
            }

            _uiState.value = _uiState.value.copy(
                latestTelemetry = telemetryResult.getOrNull(),
                attributes = attributesResult.getOrNull(),
                isLoading = false,
                errorMessage = null
            )
        }
    }

    fun refresh(deviceId: String) {
        loadDeviceDetails(deviceId)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}
