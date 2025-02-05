package com.example.cosmowatch

import android.os.Build
import androidx.activity.compose.setContent
import com.example.cosmowatch.ui.theme.CosmoWatchTheme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private var isLoading by mutableStateOf(true)
    private var isDarkTheme by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        // Splash screen (compatible with Android 12+)
        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)

        // Keep splash screen visible during loading
        splashScreen.setKeepOnScreenCondition { isLoading }

        // Simulate initial app loading
        lifecycleScope.launch {
            // Simulated loading task (replace with actual app initialization)
            delay(2000) // 2 seconds splash screen
            isLoading = false
        }

        setContent {
            // Main app content with theme management
            CosmoWatchTheme(darkTheme = isDarkTheme) {
                NavigationApp (
                    isDarkTheme = isDarkTheme,
                    onThemeUpdated = { newTheme ->
                        // Update theme state
                        isDarkTheme = newTheme

                        // Optional: Persist theme preference
                        saveThemePreference(newTheme)
                    }
                )
            }
        }
    }

    // Optional method to persist theme preference
    private fun saveThemePreference(isDarkMode: Boolean) {
        val prefs = getSharedPreferences("SpaceLaunchPrefs", MODE_PRIVATE)
        prefs.edit().putBoolean("darkMode", isDarkMode).apply()
    }

    // Optional method to load theme preference on app start
    private fun loadThemePreference(): Boolean {
        val prefs = getSharedPreferences("SpaceLaunchPrefs", MODE_PRIVATE)
        return prefs.getBoolean("darkMode", false) // Default to light mode
    }

    // Optional: Handle back navigation
    override fun onBackPressed() {
        // Custom back navigation logic if needed
        super.onBackPressed()
    }
}