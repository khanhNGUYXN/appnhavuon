package com.smartgarden.app.domain.usecase.thingsboard

import com.smartgarden.app.data.remote.thingsboard.model.TelemetryResponse
import com.smartgarden.app.domain.repository.ThingsBoardRepository
import javax.inject.Inject

class GetLatestTelemetryUseCase @Inject constructor(
    private val repository: ThingsBoardRepository
) {
    suspend operator fun invoke(
        deviceId: String,
        keys: String = "temperature,humidity,moisture"
    ): Result<TelemetryResponse> {
        return repository.getTelemetry(deviceId, keys, null, null)
    }
}
