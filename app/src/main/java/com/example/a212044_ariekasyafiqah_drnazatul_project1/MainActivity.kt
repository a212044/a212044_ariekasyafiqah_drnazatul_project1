package com.example.a212044_ariekasyafiqah_drnazatul_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a212044_ariekasyafiqah_drnazatul_project1.ui.theme.a212044_ariekasyafiqah_drnazatul_project1Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            a212044_ariekasyafiqah_drnazatul_project1Theme {

                val navController = rememberNavController()
                val viewModel: MainViewModel = viewModel()

                NavHost(
                    navController = navController,
                    startDestination = "splash"
                ) {
                    composable("splash") {
                        SplashScreen(navController)
                    }
                    composable("home") {
                        HomeScreen(navController, viewModel)
                    }
                    composable("workout") {
                        WorkoutScreen(navController, viewModel)
                    }
                    composable("hydration") {
                        HydrationScreen(navController, viewModel)
                    }
                    composable("task") {
                        TaskScreen(navController, viewModel)
                    }
                    composable("profile") {
                        ProfileScreen(navController, viewModel)
                    }
                }
            }
        }
    }
}