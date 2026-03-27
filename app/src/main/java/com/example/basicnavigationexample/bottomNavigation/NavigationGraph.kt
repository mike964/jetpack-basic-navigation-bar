package com.example.basicnavigationexample.bottomNavigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavigationGraph(navController: NavHostController, innerPadding: PaddingValues) {
    NavHost(
        navController,
        startDestination = BottomNavItem.Home.route,
        modifier = Modifier.padding(innerPadding)
    ) {
        composable(BottomNavItem.Home.route) {
            HomeScreen( navController )
        }
        composable(BottomNavItem.Search.route) {
            SearchScreen(navController )
        }
        composable(BottomNavItem.Profile.route) {
            ProfileScreen(navController)
        }
    }
}

// Placeholder screens
@Composable
fun HomeScreen(navController: NavController) {
    /* UI for Home */
    Column(Modifier.padding(16.dp)) {
        Text(text = "Home Screen")
        Button(onClick = {
            navController.navigate(BottomNavItem.Search.route)
        }) {
            Text(text = "Go to Search")
        }
    }
}

@Composable
fun SearchScreen(navController: NavController) {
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
    }
}

@Composable
fun ProfileScreen(navController: NavController) {
    /* UI for Profile */
    Column(Modifier.padding(16.dp)) {
        Text(text = "Profile Screen")
        Button(onClick = {
            navController.navigate(BottomNavItem.Home.route)
        }) {
            Text(text = "Go to Home")
        }
    }
}