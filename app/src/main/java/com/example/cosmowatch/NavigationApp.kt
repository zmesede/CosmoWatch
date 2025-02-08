package com.example.cosmowatch

import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Settings
import HomeScreen
import LaunchesScreen
import SettingsScreen
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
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
import androidx.core.content.ContextCompat
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch

@Composable
fun NavigationApp(
    isDarkTheme: Boolean,
    onThemeUpdated: (Boolean) -> Unit
) {
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { 4 })
    val scope = rememberCoroutineScope()
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigation (backgroundColor = Color(ContextCompat.getColor(LocalContext.current, R.color.navbackgroung))){
                BottomNavigationItem(
                    icon = { Icon(Icons.Default.Home, "Home") },
                    label = { Text("Home") },
                    selected = pagerState.currentPage == 0,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(0)
                        }
                    }
                )
                BottomNavigationItem(
                    icon = { Icon(Icons.Default.RocketLaunch, "Launches") },
                    label = { Text("Launch") },
                    selected = pagerState.currentPage == 1,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(1)
                        }
                    }
                )
                BottomNavigationItem(
                    icon = { Icon(Icons.Default.AutoStories, "News") },
                    label = { Text("News") },
                    selected = pagerState.currentPage == 2,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(2)
                        }
                    }
                )
                BottomNavigationItem(
                    icon = { Icon(Icons.Default.Settings, "Settings") },
                    label = { Text("Settings") },
                    selected = pagerState.currentPage == 3,
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(3)
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.padding(paddingValues)
        ) { page ->
            when (page) {
                0 -> HomeScreen(navController)
                1 -> LaunchesScreen(navController)
                2 -> NewsScreen(navController)
                3 -> SettingsScreen(isDarkTheme = isDarkTheme, onThemeToggle = onThemeUpdated)
            }
        }
    }
}