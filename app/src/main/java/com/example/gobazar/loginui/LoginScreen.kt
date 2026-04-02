package com.example.gobazar.loginui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.gobazar.R
import com.example.gobazar.navagationscreen.Screen
import com.example.gobazar.repo_viewmodel.AuthViewModel

@Composable
fun LoginScreen(viewModel: AuthViewModel,navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val loginSuccess by viewModel.loginSuccess
    val isLoading by viewModel.isLoading
    val message by viewModel.message

    LaunchedEffect(loginSuccess) {
        if (loginSuccess) {
            navController.navigate(Screen.HomeScreen.route) {
                popUpTo(Screen.LoginScreen.route) { inclusive = true }
            }
        }
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.background))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorResource(id = R.color.card_backround)
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Login",
                    style = MaterialTheme.typography.headlineMedium,
                    color = colorResource(R.color.textPrimary)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Email Field
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it .take(20)},
                    label = { Text("Email") }

                    ,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Password Field
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it.take(10) },
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Login Button
                Button(
                    onClick = {

                        viewModel.login(email,password)



                    },
                    enabled = !isLoading,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Login")
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Signup Text
                TextButton(onClick = {
                    navController.navigate(Screen.SignUpScreen.route)

                }) {
                    Text("Don't have an account? Sign Up")
                }


                if (isLoading) {
                    CircularProgressIndicator()
                }

                // Error message
                if (message.isNotEmpty()) {
                    Text(
                        text = message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}



@Preview(showSystemUi = true)
@Composable
fun LoginUI() {
    val navController = rememberNavController()
//    LoginScreen(navController)
//    FastScreen()
}