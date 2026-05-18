package com.example.parisaracycle.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.parisaracycle.data.EcoStatsRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun EcoStatsScreen(repository: EcoStatsRepository) {
    val totalDistance by repository.totalDistanceFlow.collectAsState(initial = 0.0)
    val monthlyDistance by repository.monthlyDistanceFlow.collectAsState(initial = 0.0)
    val scope = rememberCoroutineScope()
    var isTracking by remember { mutableStateOf(false) }
    var currentRideDistance by remember { mutableStateOf(0.0) }

    // CO2 Calculation: 120g per km
    val totalCo2Saved = totalDistance * 120
    val monthlyCo2Saved = monthlyDistance * 120

    // Simulation logic
    LaunchedEffect(isTracking) {
        if (isTracking) {
            while (isTracking) {
                delay(1000) // Update every second for smoother demo
                currentRideDistance += 0.01 // Simulating speed
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Your Green Journey",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(24.dp))

        // Total Impact Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Row(
                modifier = Modifier.padding(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Eco, 
                    contentDescription = null, 
                    tint = Color(0xFF4CAF50),
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = "Total CO2 Saved", style = MaterialTheme.typography.labelLarge)
                    Text(
                        text = String.format("%.1f g", totalCo2Saved),
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Monthly Stats
        StatCard(
            label = "This Month's Progress",
            value = String.format("%.2f km (%.1f g CO2)", monthlyDistance, monthlyCo2Saved),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Trees Stats
        StatCard(
            label = "Trees Equivalent Impact",
            value = String.format("%.2f Young Trees", totalCo2Saved / 20.0),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.weight(1f))

        // Tracking UI
        if (isTracking) {
            Text(
                text = "Live Ride: ${String.format("%.2f km", currentRideDistance)}",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        Button(
            onClick = {
                if (isTracking) {
                    scope.launch {
                        repository.addDistance(currentRideDistance)
                        currentRideDistance = 0.0
                        isTracking = false
                    }
                } else {
                    isTracking = true
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isTracking) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )
        ) {
            Icon(if (isTracking) Icons.Default.Stop else Icons.Default.PlayArrow, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (isTracking) "Stop & Save Ride" else "Start Cycling Now")
        }
        
        if (!isTracking) {
            TextButton(
                onClick = {
                    scope.launch {
                        repository.resetMonthlyStats()
                    }
                },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Reset Monthly Goal")
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = label, style = MaterialTheme.typography.labelSmall)
            Text(text = value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}
