package com.example.gobazar.navagationscreen

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gobazar.loginui.FastScreen
import com.example.gobazar.loginui.LoginScreen
import com.example.gobazar.loginui.SignupScreen
import com.example.gobazar.main_home_screen.Add_List_Screen
import com.example.gobazar.main_home_screen.HomeScreen
import com.example.gobazar.repo_viewmodel.AuthViewModel
import com.google.firebase.auth.FirebaseAuth

@Composable
fun NavaGationUI() {

    val navController = rememberNavController()
    val viewModel: AuthViewModel = viewModel()
    val auth = FirebaseAuth.getInstance()
    NavHost(
        navController = navController,
        startDestination =  if (auth.currentUser != null) "HomeScreen" else "FastScreen"
    ) {

        composable(Screen.FastScreen.route) {
            FastScreen(navController)
        }

        composable(Screen.LoginScreen.route) {
            LoginScreen(viewModel,navController)
        }

        composable(Screen.SignUpScreen.route) {
            SignupScreen(viewModel,navController)
        }

        composable(Screen.ForgateScreen.route) {
//            ForgateScreen(navController)
        }

        composable(Screen.HomeScreen.route) {
            HomeScreen(navController)
        }


        composable(Screen.Add_List_Screen.route) {
            Add_List_Screen(navController)
        }

    }
}

sealed class Screen(val route: String) {


    object FastScreen : Screen("FastScreen")

    object LoginScreen : Screen("LoginScreen")

    object SignUpScreen : Screen("SignUpScreen")

    object ForgateScreen : Screen("ForgateScreen")

    object HomeScreen : Screen("HomeScreen")

    object Add_List_Screen : Screen("Add_List_Screen")


}