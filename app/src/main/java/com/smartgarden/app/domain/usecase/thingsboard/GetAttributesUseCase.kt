package com.smartgarden.app.domain.usecase.thingsboard

import com.smartgarden.app.data.remote.thingsboard.model.AttributesResponse
import com.smartgarden.app.domain.repository.ThingsBoardRepository
import javax.inject.Inject

class GetAttributesUseCase @Inject constructor(
    private val repository: ThingsBoardRepository
) {
    suspend operator fun invoke(deviceId: String): Result<AttributesResponse> {
        return repository.getAttributes(deviceId)
    }
}
