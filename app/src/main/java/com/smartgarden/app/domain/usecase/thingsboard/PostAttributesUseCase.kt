package com.smartgarden.app.domain.usecase.thingsboard

import com.smartgarden.app.data.remote.thingsboard.model.AttributesRequest
import com.smartgarden.app.domain.repository.ThingsBoardRepository
import javax.inject.Inject

class PostAttributesUseCase @Inject constructor(
    private val repository: ThingsBoardRepository
) {
    suspend operator fun invoke(deviceId: String, attributes: AttributesRequest): Result<Unit> {
        return repository.postAttributes(deviceId, attributes)
    }
}
