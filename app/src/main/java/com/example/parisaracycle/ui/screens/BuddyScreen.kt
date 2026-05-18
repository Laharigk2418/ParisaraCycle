package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class Buddy(val id: Int, val name: String, val distance: String, val route: String)

@Composable
fun BuddyScreen() {
    val buddies = remember {
        listOf(
            Buddy(1, "Rahul", "200m away", "To College"),
            Buddy(2, "Sneha", "500m away", "Main Market Route"),
            Buddy(3, "Amit", "1.2km away", "Village Shortcut")
        )
    }

    var selectedBuddy by remember { mutableStateOf<Buddy?>(null) }
    var showDialog by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Cycle Together",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Find students on your route for safety.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(buddies) { buddy ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    ListItem(
                        headlineContent = { Text(buddy.name, fontWeight = FontWeight.SemiBold) },
                        supportingContent = { Text("${buddy.distance} • ${buddy.route}") },
                        leadingContent = { 
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Icon(
                                    Icons.Default.Person, 
                                    contentDescription = null,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        },
                        trailingContent = {
                            Button(
                                onClick = { 
                                    selectedBuddy = buddy
                                    showDialog = true 
                                }
                            ) {
                                Text("Join")
                            }
                        }
                    )
                }
            }
        }
    }

    if (showDialog && selectedBuddy != null) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            icon = { Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF4CAF50)) },
            title = { Text(text = "Connect with ${selectedBuddy?.name}?") },
            text = { Text("We'll notify ${selectedBuddy?.name} that you want to cycle together on the ${selectedBuddy?.route}. Stay safe!") },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Confirm")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
