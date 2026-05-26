package com.example.fitnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fitnessapp.navigation.BottomNavigationBar
import com.example.fitnessapp.navigation.Screen
import com.example.fitnessapp.screens.HomeScreen
import com.example.fitnessapp.screens.ProfileScreen
import com.example.fitnessapp.screens.ScheduleScreen
import com.example.fitnessapp.viewmodel.FitnessViewModel
import com.example.fitnessapp.ui.theme.FitnessappTheme // Укажи свою тему

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FitnessappTheme {
                val navController = rememberNavController()
                val fitnessViewModel: FitnessViewModel = viewModel()

                Scaffold(
                    bottomBar = { BottomNavigationBar(navController = navController) }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Home.route) { HomeScreen() }
                        composable(Screen.Schedule.route) { ScheduleScreen(fitnessViewModel) }
                        composable(Screen.Profile.route) { ProfileScreen(fitnessViewModel) }
                    }
                }
            }
        }
    }
}