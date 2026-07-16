package com.example.socialfite

import android.accessibilityservice.AccessibilityServiceInfo
import android.content.Context
import android.view.accessibility.AccessibilityManager

object AccessibilityUtils {

    fun isServiceEnabled(context: Context): Boolean {

        val expectedService = "${context.packageName}/${InstagramAccessibilityService::class.java.name}"

        val enabledServices =
            android.provider.Settings.Secure.getString(
                context.contentResolver,
                android.provider.Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
            ) ?: return false

        return enabledServices.split(':').any {
            it.equals(expectedService, ignoreCase = true)
        }
    }
}