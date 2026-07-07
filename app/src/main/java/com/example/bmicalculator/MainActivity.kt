package com.example.bmicalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bmicalculator.database.BmiDatabase
import com.example.bmicalculator.ui.screens.CalculatorScreen
import com.example.bmicalculator.ui.screens.MeScreen
import com.example.bmicalculator.ui.screens.ResultScreen
import com.example.bmicalculator.ui.theme.BMICalculatorTheme
import com.example.bmicalculator.viewmodel.BmiViewModel
import com.example.bmicalculator.viewmodel.BmiViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val database = BmiDatabase.getDatabase(this)
        val factory = BmiViewModelFactory(database.bmiDao())

        setContent {
            BMICalculatorTheme {
                BmiApp(factory)
            }
        }
    }
}

@Composable
fun BmiApp(factory: BmiViewModelFactory) {
    val navController = rememberNavController()
    val viewModel: BmiViewModel = viewModel(factory = factory)

    NavHost(navController = navController, startDestination = "calculator") {
        composable("calculator") {
            CalculatorScreen(
                viewModel = viewModel,
                onCalculate = {
                    val bmi = viewModel.calculateBmi()
                    navController.navigate("result/$bmi")
                },
                onNavigateToMe = {
                    navController.navigate("me")
                }
            )
        }
        composable(
            route = "result/{bmi}",
            arguments = listOf(navArgument("bmi") { type = NavType.FloatType })
        ) { backStackEntry ->
            val bmi = backStackEntry.arguments?.getFloat("bmi") ?: 0f
            val weight by viewModel.weight.collectAsState()
            val height by viewModel.height.collectAsState()
            val gender by viewModel.gender.collectAsState()
            val age by viewModel.age.collectAsState()

            ResultScreen(
                bmi = bmi,
                weight = weight,
                height = height,
                gender = gender,
                age = age,
                onSave = {
                    viewModel.saveRecord()
                    navController.popBackStack()
                },
                onDiscard = {
                    navController.popBackStack()
                }
            )
        }
        composable("me") {
            MeScreen(onBack = { navController.popBackStack() })
        }
    }
}
