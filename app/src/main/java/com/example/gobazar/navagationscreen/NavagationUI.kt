package com.example.gobazar.navagationscreen

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gobazar.loginui.FastScreen
import com.example.gobazar.loginui.LoginScreen
import com.example.gobazar.loginui.SignupScreen

@Composable
fun NavaGationUI() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.FastScreen.route
    ) {

        composable(Screen.FastScreen.route) {
            FastScreen(navController)
        }

        composable(Screen.LoginScreen.route) {
            LoginScreen(navController)
        }

        composable(Screen.SignUpScreen.route) {
            SignupScreen(navController)
        }

        composable(Screen.ForgateScreen.route) {
//            ForgateScreen(navController)
        }

        composable(Screen.HomeScreen.route) {
//            HomeScreen(navController)
        }
    }
}

sealed class Screen(val route: String) {


    object FastScreen : Screen("FastScreen")

    object LoginScreen : Screen("LoginScreen")

    object SignUpScreen : Screen("SignUpScreen")

    object ForgateScreen : Screen("ForgateScreen")

    object HomeScreen : Screen("HomeScreen")
}