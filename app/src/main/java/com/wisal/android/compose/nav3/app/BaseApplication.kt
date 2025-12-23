package com.wisal.android.compose.nav3.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * The `BaseApplication` class is the entry point of the application process.
 * It inherits from `android.app.Application`.
 * By annotating this class with `@HiltAndroidApp`, we enable Hilt for dependency injection throughout the app.
 * This class must be registered in the AndroidManifest.xml file.
 */
@HiltAndroidApp
class BaseApplication: Application() {
}