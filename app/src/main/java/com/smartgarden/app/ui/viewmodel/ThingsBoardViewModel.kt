package com.smartgarden.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartgarden.app.data.remote.thingsboard.model.DeviceResponse
import com.smartgarden.app.domain.usecase.thingsboard.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ThingsBoardUiState(
    val devices: List<DeviceResponse> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class ThingsBoardViewModel @Inject constructor(
    private val getDevicesUseCase: GetThingsBoardDevicesUseCase,
    private val deleteDeviceUseCase: DeleteThingsBoardDeviceUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ThingsBoardUiState())
    val uiState: StateFlow<ThingsBoardUiState> = _uiState.asStateFlow()

    init {
        loadDevices()
    }

    fun loadDevices() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            val result = getDevicesUseCase()
            result.getOrElse { error ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = error.message ?: "Lỗi không xác định"
                )
                return@launch
            }
            _uiState.value = _uiState.value.copy(
                devices = result.getOrNull()?.data ?: emptyList(),
                isLoading = false,
                errorMessage = null
            )
        }
    }

    fun deleteDevice(deviceId: String) {
        viewModelScope.launch {
            val result = deleteDeviceUseCase(deviceId)
            result.getOrElse { error ->
                _uiState.value = _uiState.value.copy(
                    errorMessage = error.message ?: "Không thể xóa device"
                )
                return@launch
            }
            loadDevices() // Reload after delete
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}
