package com.smartgarden.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.smartgarden.app.domain.model.Plant
import me.saket.swipe.SwipeAction
import me.saket.swipe.SwipeableActionsBox

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlantCard(
    plant: Plant,
    onClick: () -> Unit,
    onSwipeToDelete: () -> Unit,
    onSwipeToWater: () -> Unit,
    modifier: Modifier = Modifier
) {
    val waterAction = SwipeAction(
        onSwipe = onSwipeToWater,
        icon = {
            Icon(
                imageVector = Icons.Default.WaterDrop,
                contentDescription = "Đánh dấu đã tưới",
                tint = Color.White
            )
        },
        background = MaterialTheme.colorScheme.primary
    )

    val deleteAction = SwipeAction(
        onSwipe = onSwipeToDelete,
        icon = {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Xóa",
                tint = Color.White
            )
        },
        background = MaterialTheme.colorScheme.error
    )

    SwipeableActionsBox(
        swipeThreshold = 100.dp,
        startActions = listOf(waterAction),
        endActions = listOf(deleteAction),
        modifier = modifier.fillMaxWidth()
    ) {
        Card(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = plant.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Loại: ${plant.type}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Độ ẩm lý tưởng: ${plant.moistureThreshold}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            HealthStatusBadge(
                status = plant.healthStatus,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
        }
    }
}

@Composable
fun HealthStatusBadge(
    status: String,
    modifier: Modifier = Modifier
) {
    val (backgroundColor, textColor) = when (status.lowercase()) {
        "tốt" -> MaterialTheme.colorScheme.primary to MaterialTheme.colorScheme.onPrimary
        "cần chăm sóc" -> MaterialTheme.colorScheme.secondary to MaterialTheme.colorScheme.onSecondary
        "cảnh báo" -> MaterialTheme.colorScheme.error to MaterialTheme.colorScheme.onError
        else -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = status,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            fontWeight = FontWeight.Medium
        )
    }
}
