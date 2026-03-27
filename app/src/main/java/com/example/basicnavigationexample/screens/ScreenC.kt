package com.example.basicnavigationexample.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun ScreenC(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFF4AA1AC)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Screen C", fontSize = 64.sp)
        Spacer(modifier = Modifier.height(65.dp))
        Button(onClick = { navController.navigate("A")}) {
            Text("Go to screen A", fontSize = 40.sp)
        }
        Button(onClick = { navController.navigate("B")}) {
            Text("Go to screen B", fontSize = 40.sp)
        }
    }
}
