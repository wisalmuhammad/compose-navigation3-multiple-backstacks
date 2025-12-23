package com.wisal.android.compose.nav3.app.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.wisal.android.compose.nav3.app.AppKey

/**
 * It defines the UI for the Settings screen (`AppKey.Settings`) and its sub-screen (`AppKey.Settings1`),
 */
@SuppressLint("ComposableNaming")
@Composable
fun EntryProviderScope<NavKey>.featureSettings(
   onSubRouteClick: () -> Unit
) {
    entry<AppKey.Settings> {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Button(onClick = {
                onSubRouteClick()
            }) {
                Text("Go to Settings A")
            }
        }
    }
    entry<AppKey.Setting1> {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text("Settings A")
        }
    }
}