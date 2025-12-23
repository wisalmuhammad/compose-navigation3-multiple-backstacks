package com.wisal.android.compose.nav3.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.wisal.android.compose.nav3.app.ui.theme.Nav3composeTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Created By Wisal Muhammad 23-DEC-2025
 */
/**
 * Marks the MainActivity class for dependency injection by Hilt.
 * This allows Hilt to provide dependencies to this activity, such as ViewModels.
 * All activities that use Hilt must be annotated with @AndroidEntryPoint.
 */
@AndroidEntryPoint
/**
 * MainActivity is the main entry point of the application.
 * It extends ComponentActivity, which is a base class for activities that use Jetpack Compose.
 */
class MainActivity : ComponentActivity() {
    /**
     * This method is called when the activity is first created.
     * It is used to initialize the activity, including setting up the UI.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // This function enables the app to draw from edge to edge on the screen,
        enableEdgeToEdge()
        // setContent is a Composable function that defines the UI of the activity.
        setContent {
            // Nav3composeTheme is a Composable function that provides a theme to the UI.
            // It is used to style the UI elements in the app.
            Nav3composeTheme {
                // MyApp is a Composable function that defines the main UI of the app.
                MyApp()
            }
        }
    }
}