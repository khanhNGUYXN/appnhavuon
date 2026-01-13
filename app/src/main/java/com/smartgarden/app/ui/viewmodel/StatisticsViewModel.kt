package com.smartgarden.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartgarden.app.domain.usecase.GetPlantsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StatisticsUiState(
    val totalPlants: Int = 0,
    val plantsNeedingCare: Int = 0,
    val healthStats: Map<String, Int> = emptyMap(),
    val typeDistribution: Map<String, Int> = emptyMap()
)

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val getPlantsUseCase: GetPlantsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(StatisticsUiState())
    val uiState: StateFlow<StatisticsUiState> = _uiState.asStateFlow()

    init {
        loadStatistics()
    }

    private fun loadStatistics() {
        viewModelScope.launch {
            getPlantsUseCase().map { plants ->
                val totalPlants = plants.size
                val plantsNeedingCare = plants.count { 
                    it.healthStatus.lowercase() != "tốt" 
                }
                
                val healthStats = plants.groupingBy { it.healthStatus }
                    .eachCount()
                
                val typeDistribution = plants.groupingBy { it.type }
                    .eachCount()

                StatisticsUiState(
                    totalPlants = totalPlants,
                    plantsNeedingCare = plantsNeedingCare,
                    healthStats = healthStats,
                    typeDistribution = typeDistribution
                )
            }.collect { stats ->
                _uiState.value = stats
            }
        }
    }
}
