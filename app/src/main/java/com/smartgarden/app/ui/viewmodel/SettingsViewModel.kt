package com.smartgarden.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartgarden.app.data.local.preferences.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val isDarkMode: Boolean = false,
    val followSystemTheme: Boolean = true,
    val thingsBoardUrl: String = "",
    val thingsBoardToken: String = "",
    val thingsBoardUsername: String = "",
    val thingsBoardPassword: String = ""
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                preferencesManager.darkModeFlow,
                preferencesManager.followSystemFlow,
                preferencesManager.thingsBoardUrlFlow,
                preferencesManager.thingsBoardTokenFlow,
                preferencesManager.thingsBoardUsernameFlow
            ) { darkMode, followSystem, url, token, username ->
                Pair(
                    SettingsUiState(
                        isDarkMode = darkMode,
                        followSystemTheme = followSystem,
                        thingsBoardUrl = url ?: "",
                        thingsBoardToken = token ?: "",
                        thingsBoardUsername = username ?: "",
                        thingsBoardPassword = ""
                    ),
                    username
                )
            }.combine(preferencesManager.thingsBoardPasswordFlow) { (state, _), password ->
                state.copy(thingsBoardPassword = password ?: "")
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setDarkMode(enabled)
        }
    }

    fun setFollowSystemTheme(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setFollowSystemTheme(enabled)
        }
    }

    fun setThingsBoardUrl(url: String) {
        viewModelScope.launch {
            preferencesManager.setThingsBoardUrl(url)
        }
    }

    fun setThingsBoardToken(token: String) {
        viewModelScope.launch {
            preferencesManager.setThingsBoardToken(token)
        }
    }

    fun setThingsBoardUsername(username: String) {
        viewModelScope.launch {
            preferencesManager.setThingsBoardUsername(username)
        }
    }

    fun setThingsBoardPassword(password: String) {
        viewModelScope.launch {
            preferencesManager.setThingsBoardPassword(password)
        }
    }
}
