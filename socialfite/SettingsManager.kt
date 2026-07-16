package com.example.socialfite

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore("settings")

object SettingsManager {

    private val BLOCK_REELS =
        booleanPreferencesKey("block_reels")
    private val BLOCK_EXPLORE =
        booleanPreferencesKey("block_explore")

    private val REELS_BLOCKED =
        intPreferencesKey("reels_blocked")

    private val EXPLORE_BLOCKED =
        intPreferencesKey("explore_blocked")


    suspend fun incrementReels(context: Context) {

        context.dataStore.edit {

            val current = it[REELS_BLOCKED] ?: 0
            it[REELS_BLOCKED] = current + 1

        }

    }

    suspend fun getReelsBlocked(
        context: Context
    ): Int {

        return context.dataStore.data.first()[REELS_BLOCKED] ?: 0

    }

    suspend fun incrementExplore(context: Context) {

        context.dataStore.edit {

            val current = it[EXPLORE_BLOCKED] ?: 0
            it[EXPLORE_BLOCKED] = current + 1

        }

    }

    suspend fun getExploreBlocked(
        context: Context
    ): Int {

        return context.dataStore.data.first()[EXPLORE_BLOCKED] ?: 0

    }
    suspend fun getBlockExplore(
        context: Context
    ): Boolean {

        return context.dataStore.data.first()[BLOCK_EXPLORE]
            ?: false
    }

    suspend fun setBlockExplore(
        context: Context,
        enabled: Boolean
    ) {

        context.dataStore.edit {
            it[BLOCK_EXPLORE] = enabled
        }
    }

    suspend fun getBlockReels(
        context: Context
    ): Boolean {

        return context.dataStore.data.first()[BLOCK_REELS]
            ?: true
    }

    suspend fun setBlockReels(
        context: Context,
        enabled: Boolean
    ) {

        context.dataStore.edit {
            it[BLOCK_REELS] = enabled
        }

    }
}