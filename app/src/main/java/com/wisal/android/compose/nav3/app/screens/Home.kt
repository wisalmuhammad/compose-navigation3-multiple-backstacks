package com.wisal.android.compose.nav3.app.screens

import android.annotation.SuppressLint
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.ui.NavDisplay
import com.wisal.android.compose.nav3.app.AppKey


/**
 * This file contains the Composable screens for the Home feature of the application.
 * It defines the UI for the main Home screen (`AppKey.Home`) and its sub-screen (`AppKey.Home1`),
 * including their specific navigation transitions.
 */
@SuppressLint("ComposableNaming")
@Composable
fun EntryProviderScope<NavKey>.featureHome(
    onSubRouteClick: () -> Unit
) {
    entry<AppKey.Home> {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Button(onClick = {
                onSubRouteClick()
            }) {
                Text("Go to Home 1")
            }
        }
    }

    entry<AppKey.Home1>(
        metadata = NavDisplay.transitionSpec {
            // Slide new content up, keeping the old content in place underneath
            slideInVertically(
                initialOffsetY = { it },
                animationSpec = tween(500)
            ) togetherWith ExitTransition.KeepUntilTransitionsFinished
        } + NavDisplay.popTransitionSpec {
            // Slide old content down, revealing the new content in place underneath
            EnterTransition.None togetherWith
                    slideOutVertically(
                        targetOffsetY = { it },
                        animationSpec = tween(500)
                    )
        } + NavDisplay.predictivePopTransitionSpec {
            // Slide old content down, revealing the new content in place underneath
            EnterTransition.None togetherWith
            slideOutVertically(
                targetOffsetY = { it },
                animationSpec = tween(500)
            )
        }
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
                .background(Color.LightGray)
        ) {
            Text("Home 1")
        }
    }
}