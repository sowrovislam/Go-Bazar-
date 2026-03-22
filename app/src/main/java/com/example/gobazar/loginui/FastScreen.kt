package com.example.gobazar.loginui

import android.graphics.drawable.PaintDrawable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gobazar.R
import com.example.gobazar.navagationscreen.Screen
import kotlinx.coroutines.delay

@Composable
fun FastScreen( navController: NavController) {



    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.background)),
        contentAlignment = Alignment.Center

    ) {


        LaunchedEffect(Unit) {
            delay(2000) // better use 2 seconds for splash

            navController.navigate(Screen.LoginScreen.route) {
                popUpTo(Screen.FastScreen.route) { inclusive = true } // ✅ correct
            }
        }






        Image(

            modifier = Modifier
                .clip(CircleShape)
                .size(200.dp),
            painter = painterResource(R.drawable.img),
            contentDescription = "Image",)









    }


}

@Preview(showSystemUi = true)
@Composable
fun FastUI() {


//    FastScreen()
}