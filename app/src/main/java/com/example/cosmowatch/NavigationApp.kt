package com.example.cosmowatch

import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Settings
import HomeScreen
import com.example.cosmowatch.Launch.LaunchesScreen
import SettingsScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cosmowatch.Launch.LaunchDetailView
import com.example.cosmowatch.News.NewsDetailView
import com.example.cosmowatch.News.NewsMenuView

@Composable
fun NavigationApp(
    isDarkTheme: Boolean,
    onThemeUpdated: (Boolean) -> Unit
) {
    val navController = rememberNavController()
    val scope = rememberCoroutineScope()

    Scaffold(
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .background(Color(ContextCompat.getColor(LocalContext.current,R.color.navbackground))) // Force la couleur de fond
            ) {
                BottomNavigation(
                    modifier = Modifier.height(80.dp),
                    backgroundColor = Color(
                        ContextCompat.getColor(
                            LocalContext.current,
                            R.color.navbackground
                        )
                    ),

                    ) {
                    BottomNavigationItem(
                        icon = { Icon(Icons.Default.Home, "Home") },
                        label = { Text("Home") },
                        selected = false,
                        onClick = {
                            navController.navigate("home")
                        }
                    )
                    BottomNavigationItem(
                        icon = { Icon(Icons.Default.RocketLaunch, "Launches") },
                        label = { Text("Launch") },
                        selected = false,
                        onClick = {
                            navController.navigate("launches")
                        }
                    )
                    BottomNavigationItem(
                        icon = { Icon(Icons.Default.AutoStories, "News") },
                        label = { Text("News") },
                        selected = false, //
                        onClick = {
                            navController.navigate("newsList")
                        }
                    )
                    BottomNavigationItem(
                        icon = { Icon(Icons.Default.Settings, "Settings") },
                        label = { Text("Settings") },
                        selected = false,
                        onClick = {
                            navController.navigate("settings")
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(navController = navController, startDestination = "home", modifier = Modifier.padding(paddingValues)) {
            composable("home") {
                HomeScreen(navController = navController)
            }
            composable("launches") {
                LaunchesScreen(navController = navController)
            }

            composable("launchDetail/{launchId}") { backStackEntry ->
                val launchId = backStackEntry.arguments?.getString("launchId")
                if (launchId != null) {
                    LaunchDetailView(launchId = launchId)
                } else {
                    Text("Erreur : Lancement introuvable")
                }
            }

            composable("newsList") {
                NewsMenuView(navController = navController)
            }

            composable("newsDetail/{newsId}") { backStackEntry ->
                val newsId = backStackEntry.arguments?.getString("newsId")?.toInt() ?: 0
                NewsDetailView(newsId = newsId)
            }

            composable("settings") {
                SettingsScreen(isDarkTheme = isDarkTheme, onThemeToggle = onThemeUpdated)
            }
        }
    }
}
