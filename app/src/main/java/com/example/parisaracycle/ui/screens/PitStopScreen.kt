package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class PitStop(val id: Int, val name: String, val type: String, val distance: String, val icon: ImageVector)

@Composable
fun PitStopScreen() {
    val pitStops = remember {
        listOf(
            PitStop(1, "City Cycle Works", "Repair Shop", "400m", Icons.Default.Build),
            PitStop(2, "Public Water Point", "Water Point", "600m", Icons.Default.WaterDrop),
            PitStop(3, "Green Riders Hub", "Repair & Cafe", "1.5km", Icons.Default.Build),
            PitStop(4, "Village Well", "Water Point", "2.1km", Icons.Default.WaterDrop)
        )
    }

    var showToast by remember { mutableStateOf(false) }
    var selectedStopName by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Pit-Stop Finder",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Find repair shops and water points near you.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(pitStops) { stop ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    ListItem(
                        headlineContent = { Text(stop.name, fontWeight = FontWeight.SemiBold) },
                        supportingContent = { Text("${stop.type} • ${stop.distance}") },
                        leadingContent = { 
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = MaterialTheme.colorScheme.tertiaryContainer
                            ) {
                                Icon(
                                    stop.icon, 
                                    contentDescription = null,
                                    modifier = Modifier.padding(8.dp),
                                    tint = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                        },
                        trailingContent = {
                            IconButton(onClick = { 
                                selectedStopName = stop.name
                                showToast = true
                            }) {
                                Icon(Icons.Default.LocationOn, contentDescription = "Navigate", tint = MaterialTheme.colorScheme.primary)
                            }
                        }
                    )
                }
            }
        }
        
        if (showToast) {
            Snackbar(
                modifier = Modifier.padding(bottom = 16.dp),
                action = {
                    TextButton(onClick = { showToast = false }) {
                        Text("Dismiss")
                    }
                }
            ) {
                Text("Starting navigation to $selectedStopName...")
            }
            
            // Auto hide snackbar
            LaunchedEffect(showToast) {
                if (showToast) {
                    kotlinx.coroutines.delay(3000)
                    showToast = false
                }
            }
        }
    }
}
