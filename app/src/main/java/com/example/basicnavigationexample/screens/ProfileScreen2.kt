package com.example.basicnavigationexample.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.basicnavigationexample.bottomNavigation.BottomNavItem
import com.example.basicnavigationexample.bottomNavigation.SharedViewModel

@Composable
fun ProfileScreen2(navController: NavHostController, sharedViewModel: SharedViewModel) {
    /* UI for Profile */
    Column(Modifier.padding(16.dp)) {
        Text(text = "Profile Screen")
        Button(onClick = {
            navController.navigate(BottomNavItem.Home.route)
        }) {
            Text(text = "Go to Home")
        }
        Text(
            text = "Count: ${sharedViewModel.count}",
            modifier = Modifier.padding(16.dp)
        )
        Button(onClick = { sharedViewModel.decrement() }) {
            Text(text = "Increment Count")
        }
    }
}
