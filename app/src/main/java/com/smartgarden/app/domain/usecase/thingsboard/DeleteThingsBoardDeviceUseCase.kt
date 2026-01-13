package com.smartgarden.app.domain.usecase.thingsboard

import com.smartgarden.app.domain.repository.ThingsBoardRepository
import javax.inject.Inject

class DeleteThingsBoardDeviceUseCase @Inject constructor(
    private val repository: ThingsBoardRepository
) {
    suspend operator fun invoke(deviceId: String): Result<Unit> {
        return repository.deleteDevice(deviceId)
    }
}
