package com.smartgarden.app.domain.usecase.thingsboard

import com.smartgarden.app.data.remote.thingsboard.model.TelemetryRequest
import com.smartgarden.app.domain.repository.ThingsBoardRepository
import javax.inject.Inject

class PostTelemetryUseCase @Inject constructor(
    private val repository: ThingsBoardRepository
) {
    suspend operator fun invoke(deviceId: String, telemetry: TelemetryRequest): Result<Unit> {
        return repository.postTelemetry(deviceId, telemetry)
    }
}
