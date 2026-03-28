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
fun SearchScreen2(navController: NavHostController, sharedViewModel: SharedViewModel) {
    /* UI for Search */
    Column(Modifier.padding(16.dp)) {
        Text(text = "Search Screen")
        Button(onClick = {
            navController.navigate(BottomNavItem.Profile.route)
        }) {
            Text(text = "Go to Profile")
        }
        Button(onClick = {
            navController.navigate(BottomNavItem.Home.route)
        }) {
            Text(text = "Go to Home")
        }
        Text(
            text = "Count: ${sharedViewModel.count}",
            modifier = Modifier.padding(16.dp)
        )
        Button(onClick = { sharedViewModel.increment() }) {
            Text(text = "Increment Count")
        }
    }
}

