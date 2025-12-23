package com.wisal.android.compose.nav3.app.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.wisal.android.compose.nav3.app.AppKey

/**
 * It defines the UI for the Profile screen (`AppKey.Profile`)
 */
@Composable
fun EntryProviderScope<NavKey>.featureProfile(

) {
    entry<AppKey.Profile> {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text("Profile")
        }
    }
}