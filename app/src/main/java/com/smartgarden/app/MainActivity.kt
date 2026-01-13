package com.smartgarden.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.smartgarden.app.ui.navigation.NavGraph
import com.smartgarden.app.ui.theme.SmartGardenTheme
import com.smartgarden.app.ui.viewmodel.SettingsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartGardenApp()
        }
    }
}

@Composable
fun SmartGardenApp(viewModel: SettingsViewModel = hiltViewModel()) {
    val settingsState by viewModel.uiState.collectAsState()
    val systemDarkMode = isSystemInDarkTheme()
    val useDarkMode = if (settingsState.followSystemTheme) {
        systemDarkMode
    } else {
        settingsState.isDarkMode
    }
    
    SmartGardenTheme(darkTheme = useDarkMode) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            val navController = rememberNavController()
            NavGraph(navController = navController)
        }
    }
}
