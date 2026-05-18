package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLocation
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@Composable
fun MapScreen() {
    val initialLocation = LatLng(12.9716, 77.5946) // Bangalore
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(initialLocation, 14f)
    }

    val dangerZones = remember { mutableStateListOf<LatLng>() }
    var isAddingDangerZone by remember { mutableStateOf(false) }
    var isMapLoaded by remember { mutableStateOf(false) }

    // Simulated "Safe Route" points (Infrastructure Goal)
    val safeRoute = remember {
        listOf(
            LatLng(12.9716, 77.5946),
            LatLng(12.9750, 77.5980),
            LatLng(12.9780, 77.5950),
            LatLng(12.9810, 77.5920)
        )
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { isAddingDangerZone = !isAddingDangerZone },
                containerColor = if (isAddingDangerZone) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primaryContainer
            ) {
                Icon(Icons.Default.AddLocation, contentDescription = "Pin Danger Zone")
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                onMapLoaded = { isMapLoaded = true },
                properties = MapProperties(mapType = MapType.NORMAL),
                uiSettings = MapUiSettings(zoomControlsEnabled = true),
                onMapClick = { latLng ->
                    if (isAddingDangerZone) {
                        dangerZones.add(latLng)
                        isAddingDangerZone = false
                    }
                }
            ) {
                // Visualize Cycle-Friendly Infrastructure
                Polyline(
                    points = safeRoute,
                    color = Color(0xFF4CAF50),
                    width = 12f,
                    geodesic = true
                )

                dangerZones.forEach { position ->
                    Marker(
                        state = rememberMarkerState(position = position),
                        title = "Danger Zone",
                        snippet = "Pothole/Blockage Reported",
                        icon = null // In a real app, use a custom red icon
                    )
                }

                Marker(
                    state = rememberMarkerState(position = LatLng(12.9810, 77.5920)),
                    title = "Safe Destination",
                    snippet = "Shaded Parking Available"
                )
            }
            
            if (!isMapLoaded) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            // UI Feedback for adding markers
            if (isAddingDangerZone) {
                Card(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Text(
                        text = "Tap on map to report a blockage",
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}
