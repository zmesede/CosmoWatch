package com.example.cosmowatch

import androidx.activity.compose.setContent
import com.example.cosmowatch.ui.theme.CosmoWatchTheme
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    private var isLoading by mutableStateOf(true)
    private var isDarkTheme by mutableStateOf(false)

    // Instance Retrofit
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://ll.thespacedevs.com/2.3.0/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val apiService: ApiService = retrofit.create(ApiService::class.java)

    override fun onCreate(savedInstanceState: Bundle?) {
        // Splash screen (compatible with Android 12+)
        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)

        isDarkTheme = loadThemePreference()

        // Keep splash screen visible during loading
        splashScreen.setKeepOnScreenCondition { isLoading }

        // Simulate initial app loading
        lifecycleScope.launch {
            fetchDataFromApi() // Appelle l'API
            // Simulated loading task (replace with actual app initialization)
            delay(1000) // 1 seconds splash screen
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
                        saveThemePreference(newTheme)
                    }
                )
            }
        }
    }

    private suspend fun fetchDataFromApi() {
        try {
            val response = apiService.getLaunches("2025-02-10","net", 4)
            if (response.isSuccessful) {
                val launches = response.body()
                Log.d("API_RESPONSE", "Données reçues : $launches")
            } else {
                Log.e("API_ERROR", "Erreur API: ${response.errorBody()?.string()}")
            }
        } catch (e: Exception) {
            Log.e("API_ERROR", "Exception: ${e.message}")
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