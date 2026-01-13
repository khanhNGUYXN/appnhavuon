package com.smartgarden.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.smartgarden.app.ui.screen.dashboard.DashboardScreen
import com.smartgarden.app.ui.screen.detail.PlantDetailScreen
import com.smartgarden.app.ui.screen.edit.AddEditPlantScreen
import com.smartgarden.app.ui.screen.settings.SettingsScreen
import com.smartgarden.app.ui.screen.statistics.StatisticsScreen
import com.smartgarden.app.ui.screen.thingsboard.DeviceDetailScreen
import com.smartgarden.app.ui.screen.thingsboard.ThingsBoardScreen

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object AddPlant : Screen("add_plant")
    object Settings : Screen("settings")
    object Statistics : Screen("statistics")
    object ThingsBoard : Screen("thingsboard")
    data class EditPlant(val id: Int = 0) : Screen("edit_plant/{id}") {
        fun createRoute(id: Int) = "edit_plant/$id"
    }
    data class PlantDetail(val id: Int = 0) : Screen("plant_detail/{id}") {
        fun createRoute(id: Int) = "plant_detail/$id"
    }
    data class DeviceDetail(val deviceId: String = "") : Screen("device_detail/{deviceId}") {
        fun createRoute(deviceId: String) = "device_detail/$deviceId"
    }
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToAddPlant = {
                    navController.navigate(Screen.AddPlant.route)
                },
                onNavigateToPlantDetail = { id ->
                    navController.navigate(Screen.PlantDetail(id).createRoute(id))
                },
                onNavigateToEditPlant = { id ->
                    navController.navigate(Screen.EditPlant(id).createRoute(id))
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                },
                onNavigateToStatistics = {
                    navController.navigate(Screen.Statistics.route)
                },
                onNavigateToThingsBoard = {
                    navController.navigate(Screen.ThingsBoard.route)
                }
            )
        }
        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.Statistics.route) {
            StatisticsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.ThingsBoard.route) {
            ThingsBoardScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToDeviceDetail = { deviceId ->
                    navController.navigate(Screen.DeviceDetail(deviceId).createRoute(deviceId))
                }
            )
        }
        composable(Screen.DeviceDetail().route) { backStackEntry ->
            val deviceId = backStackEntry.arguments?.getString("deviceId") ?: ""
            DeviceDetailScreen(
                deviceId = deviceId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.AddPlant.route) {
            AddEditPlantScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.EditPlant().route) { backStackEntry ->
            val plantId = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
            AddEditPlantScreen(
                plantId = plantId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.PlantDetail().route) { backStackEntry ->
            val plantId = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
            PlantDetailScreen(
                plantId = plantId,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToEdit = { id ->
                    navController.navigate(Screen.EditPlant(id).createRoute(id))
                }
            )
        }
    }
}
