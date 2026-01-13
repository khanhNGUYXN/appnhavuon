package com.smartgarden.app.domain.usecase.thingsboard

import com.smartgarden.app.data.remote.thingsboard.model.DeviceListResponse
import com.smartgarden.app.domain.repository.ThingsBoardRepository
import javax.inject.Inject

class GetThingsBoardDevicesUseCase @Inject constructor(
    private val repository: ThingsBoardRepository
) {
    suspend operator fun invoke(pageSize: Int = 10, page: Int = 0): Result<DeviceListResponse> {
        return repository.getDevices(pageSize, page)
    }
}
