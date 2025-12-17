package com.example.timerapp  // ПРАВИЛЬНОЕ ИМЯ ПАКЕТА!

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FocusTimerApp()
                }
            }
        }
    }
}

@Composable
fun FocusTimerApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "focus"
    ) {
        composable("focus") {
            FocusScreen(
                onStatsClick = { navController.navigate("statistics") }
            )
        }
        composable("statistics") {
            StatisticsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}