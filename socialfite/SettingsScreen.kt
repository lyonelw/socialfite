package com.example.socialfite

import android.content.Context
import android.content.Intent
import android.provider.Settings as AndroidSettings
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.compose.runtime.DisposableEffect

@Composable
fun SettingsScreen() {
    var accessibilityEnabled by remember {
        mutableStateOf(false)
    }
    val context = LocalContext.current
    var blockReels by remember {
        mutableStateOf(false)
    }
    var blockExplore by remember {
        mutableStateOf(false)
    }

    var reelsBlocked by remember {
        mutableIntStateOf(0)
    }

    var exploreBlocked by remember {
        mutableIntStateOf(0)
    }

    val scope = rememberCoroutineScope()

    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(Unit) {
        accessibilityEnabled =
            AccessibilityUtils.isServiceEnabled(context)

        blockReels =
            SettingsManager.getBlockReels(context)

        InstagramAccessibilityService.blockReels =
            blockReels

        blockExplore =
            SettingsManager.getBlockExplore(context)

        InstagramAccessibilityService.blockExplore =
            blockExplore

        reelsBlocked =
            SettingsManager.getReelsBlocked(context)

        exploreBlocked =
            SettingsManager.getExploreBlocked(context)
    }

    DisposableEffect(lifecycleOwner) {

        val observer = LifecycleEventObserver { _, event ->

            if (event == Lifecycle.Event.ON_RESUME) {

                accessibilityEnabled =
                    AccessibilityUtils.isServiceEnabled(context)

            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(
            "socialfite",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text(
            "a free socialite :)",
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        HorizontalDivider()

        Spacer(Modifier.height(24.dp))

        Text(
            "Status",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    if (accessibilityEnabled)
                        "🟢 Accessibility Enabled"
                    else
                        "🔴 Accessibility Disabled",
                    modifier = Modifier.weight(1f)
                )

                if (!accessibilityEnabled) {

                    Button(
                        onClick = {

                            context.startActivity(
                                Intent(
                                    AndroidSettings.ACTION_ACCESSIBILITY_SETTINGS
                                )
                            )

                        }
                    ) {
                        Text("Enable")
                    }

                }

            }

        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        "🎬 Block Reels",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        "Redirects you back to Home.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Switch(
                    checked = blockReels,
                    onCheckedChange = {

                        blockReels = it

                        InstagramAccessibilityService.blockReels = it

                        scope.launch {
                            SettingsManager.setBlockReels(
                                context,
                                it
                            )
                        }
                    }
                )
            }
        }
        Spacer(
            modifier = Modifier.height(12.dp)
        )
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        "Block Explore",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        "Redirects you back to Home.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Switch(
                    checked = blockExplore,
                    onCheckedChange = {

                        blockExplore = it

                        InstagramAccessibilityService.blockExplore = it

                        scope.launch {
                            SettingsManager.setBlockExplore(
                                context,
                                it
                            )
                        }
                    }
                )
            }
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    "Today's Stats",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.height(12.dp))

                Text("🎬 Reels blocked: $reelsBlocked")

                Text("🔍 Explore blocked: $exploreBlocked")

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                Text(
                    "Total: ${reelsBlocked + exploreBlocked}"
                )
            }
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Button(

            onClick = {

                context.startActivity(

                    Intent(
                        AndroidSettings.ACTION_ACCESSIBILITY_SETTINGS
                    )
                )

            }

        ) {

            Text("Accessibility Settings")

        }
    }
}