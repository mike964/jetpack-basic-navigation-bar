package com.example.basicnavigationexample.bottomNavigation

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
// ... other imports

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = { BottomNavigationBar(navController = navController) }
    ) { innerPadding ->
        // Pass the inner padding to the NavHost to ensure content is not obscured
        NavigationGraph(navController = navController, innerPadding = innerPadding)
    }
}