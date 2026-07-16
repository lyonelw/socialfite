package com.example.socialfite

import android.accessibilityservice.AccessibilityService
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class InstagramAccessibilityService : AccessibilityService() {

    companion object {

        @Volatile
        var blockReels = true

        @Volatile
        var blockExplore = false

        @Volatile
        var blockStories = false

    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {

        if (event?.packageName != "com.instagram.android")
            return

        val source = event.source ?: return

        if (
            source.viewIdResourceName ==
            "com.instagram.android:id/search_tab"
        ) {

            if (!blockExplore)
                return

            val root = rootInActiveWindow ?: return

            val home =
                root.findAccessibilityNodeInfosByViewId(
                    "com.instagram.android:id/feed_tab"
                )

            if (home.isNotEmpty()) {

                home[0].performAction(
                    AccessibilityNodeInfo.ACTION_CLICK
                )
                CoroutineScope(Dispatchers.IO).launch {

                    SettingsManager.incrementExplore(
                        applicationContext
                    )

                }
            }
        }

        if (source.viewIdResourceName ==
            "com.instagram.android:id/clips_tab") {

            if (!blockReels)
                return

            val root = rootInActiveWindow ?: return

            val home = root.findAccessibilityNodeInfosByViewId(
                "com.instagram.android:id/feed_tab"
            )

            if (home.isNotEmpty()) {

                home[0].performAction(
                    AccessibilityNodeInfo.ACTION_CLICK
                )
                CoroutineScope(Dispatchers.IO).launch {

                    SettingsManager.incrementReels(
                        applicationContext
                    )

                }
            }
        }
    }

    override fun onInterrupt() {}

    private fun dumpTree(node: AccessibilityNodeInfo?, depth: Int) {

        if (node == null) return

        val indent = " ".repeat(depth * 2)

        Log.d(
            "Socialfite",
            "${indent}${node.className}" +
                    " text=${node.text}" +
                    " desc=${node.contentDescription}" +
                    " id=${node.viewIdResourceName}"
        )

        for (i in 0 until node.childCount) {
            dumpTree(node.getChild(i), depth + 1)
        }
    }
}