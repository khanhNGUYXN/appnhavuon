package com.smartgarden.app.domain.usecase.thingsboard

import com.smartgarden.app.data.remote.thingsboard.model.DeviceResponse
import com.smartgarden.app.data.remote.thingsboard.model.ThingsBoardDevice
import com.smartgarden.app.domain.repository.ThingsBoardRepository
import javax.inject.Inject

class CreateThingsBoardDeviceUseCase @Inject constructor(
    private val repository: ThingsBoardRepository
) {
    suspend operator fun invoke(device: ThingsBoardDevice): Result<DeviceResponse> {
        return repository.createDevice(device)
    }
}
