package com.example.basicnavigationexample.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.navigation.NavHostController

class CounterViewModel : ViewModel() {
    // The count state, exposed as a read-only property
    var count by mutableIntStateOf(0)
        private set // Ensures count can only be modified within the ViewModel

    fun increment() {
        count++
    }

    fun decrement() {
        count--
    }
}

@Composable
fun ScreenA(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Screen A", fontSize = 64.sp)

        var name by remember { mutableStateOf("") }
        var age by remember { mutableStateOf("") }
        var count by remember { mutableIntStateOf(0) }

        // 2. Create the TextField composable
        TextField(
            value = name, // The current text displayed in the TextField
            onValueChange = { newText -> name = newText },
            label = { Text("Enter your name") }, // Optional: A label for the TextField
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp) // Optional: Modifier to fill available width
        )
        TextField(
            value = age, // The current text displayed in the TextField
            onValueChange = { newText -> age = newText },
            label = { Text("Enter your age") }, // Optional: A label for the TextField
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp) // Optional: Modifier to fill available width
        )


        Spacer(modifier = Modifier.height(45.dp))

        Button(
            onClick = {count++}, colors = ButtonDefaults.buttonColors(
                Color(0xFFD5840B)
            )
        ) {
            Text("Counter : $count", fontSize = 32.sp)
        }

        Spacer(modifier = Modifier.height(45.dp))

        Button(onClick = {
//            navController.navigate("B/$name/$age")
            navController.navigate("B?name=$name&age=$age")
        }) {
            Text("Go to screen B", fontSize = 32.sp)
        }
    }
}
