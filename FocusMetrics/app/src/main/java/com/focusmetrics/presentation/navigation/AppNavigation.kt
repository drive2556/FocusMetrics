package com.focusmetrics.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.focusmetrics.presentation.analytics.AnalyticsScreen
import com.focusmetrics.presentation.onboarding.OnboardingScreen
import com.focusmetrics.presentation.settings.HistoryScreen
import com.focusmetrics.presentation.settings.SettingsScreen
import com.focusmetrics.presentation.streaks.StreaksScreen
import com.focusmetrics.presentation.timer.TimerScreen
import kotlinx.coroutines.flow.map

private const val ROUTE_ONBOARDING = "onboarding"
private const val ROUTE_TIMER = "timer"
private const val ROUTE_ANALYTICS = "analytics"
private const val ROUTE_STREAKS = "streaks"
private const val ROUTE_SETTINGS = "settings"
private const val ROUTE_HISTORY = "settings/history"

@Composable
fun AppNavigation(
    dataStore: DataStore<Preferences> = LocalContext.current.appDataStore
) {
    val navController = rememberNavController()
    var startDestination by remember { mutableStateOf<String?>(null) }

    // Check onboarding completion
    val onboardingComplete by dataStore.data
        .map { prefs -> prefs[booleanPreferencesKey("onboarding_complete")] ?: false }
        .collectAsState(initial = null)

    LaunchedEffect(onboardingComplete) {
        if (onboardingComplete != null) {
            startDestination = if (onboardingComplete == true) ROUTE_TIMER else ROUTE_ONBOARDING
        }
    }

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in listOf(ROUTE_TIMER, ROUTE_ANALYTICS, ROUTE_STREAKS, ROUTE_SETTINGS)

    if (startDestination == null) return // Splash while loading prefs

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = startDestination!!,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(ROUTE_ONBOARDING) {
                OnboardingScreen(
                    onComplete = {
                        navController.navigate(ROUTE_TIMER) {
                            popUpTo(ROUTE_ONBOARDING) { inclusive = true }
                        }
                    }
                )
            }
            composable(ROUTE_TIMER) { TimerScreen() }
            composable(ROUTE_ANALYTICS) { AnalyticsScreen() }
            composable(ROUTE_STREAKS) { StreaksScreen() }
            composable(ROUTE_SETTINGS) {
                SettingsScreen(onNavigateToHistory = { navController.navigate(ROUTE_HISTORY) })
            }
            composable(ROUTE_HISTORY) {
                HistoryScreen(onNavigateBack = { navController.popBackStack() })
            }
        }
    }
}
