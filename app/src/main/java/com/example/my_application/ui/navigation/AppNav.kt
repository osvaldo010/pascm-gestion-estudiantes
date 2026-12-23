package com.example.my_application.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.my_application.ui.screens.HomeScreen
import com.example.my_application.ui.screens.LoginScreen
import com.example.my_application.ui.screens.ProfileScreen
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.my_application.model.Student
import com.example.my_application.ui.screens.FormScreen

@Composable
fun AppNav(){

    val navController = rememberNavController();

    var students by remember { mutableStateOf(listOf<Student>()) }

    NavHost(navController = navController
            , startDestination = "login"){

        composable("login"){
            LoginScreen (
                onLoginSuccess =
                    {navController.navigate("home"){
                        popUpTo("login") {inclusive = true}
                        }
                    }
            )
        }

        composable("home"){
            HomeScreen (
                onGoForm = {
                    navController.navigate("form")
                },

                onGoProfile =
                    {navController.navigate("profile")
                    }
            )
        }

        composable ("form"){
            FormScreen (
                onSubmit = {
                    student -> students = students + student
                    navController.navigate("profile")
                }
            )
        }

        composable("profile"){
            ProfileScreen(students)
        }


    }
}

