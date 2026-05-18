package com.example.parisaracycle.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "eco_stats")

class EcoStatsRepository(private val context: Context) {
    private val TOTAL_DISTANCE = doublePreferencesKey("total_distance")
    private val MONTHLY_DISTANCE = doublePreferencesKey("monthly_distance")

    val totalDistanceFlow: Flow<Double> = context.dataStore.data
        .map { preferences -> preferences[TOTAL_DISTANCE] ?: 0.0 }

    val monthlyDistanceFlow: Flow<Double> = context.dataStore.data
        .map { preferences -> preferences[MONTHLY_DISTANCE] ?: 0.0 }

    suspend fun addDistance(distanceKm: Double) {
        context.dataStore.edit { preferences ->
            val currentTotal = preferences[TOTAL_DISTANCE] ?: 0.0
            val currentMonthly = preferences[MONTHLY_DISTANCE] ?: 0.0
            preferences[TOTAL_DISTANCE] = currentTotal + distanceKm
            preferences[MONTHLY_DISTANCE] = currentMonthly + distanceKm
        }
    }

    suspend fun resetMonthlyStats() {
        context.dataStore.edit { preferences ->
            preferences[MONTHLY_DISTANCE] = 0.0
        }
    }
}
