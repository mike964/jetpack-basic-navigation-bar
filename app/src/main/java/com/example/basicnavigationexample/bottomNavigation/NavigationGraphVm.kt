package com.example.basicnavigationexample.bottomNavigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

// # This is example 4 - Bottom navigation with Shared view model

@Composable
fun NavigationGraphVm(navController: NavHostController, modifier: Modifier = Modifier) {

    val sharedVm: SharedViewModel = viewModel()

    NavHost(navController, startDestination = BottomNavItem.Home.route, modifier = modifier) {

        composable(BottomNavItem.Home.route) {
            // Home screen can get its own ViewModel
//                val homeViewModel = viewModel<HomeViewModel>()
//                HomeScreen(homeViewModel)
            HomeScreen2(navController, sharedVm)
        }
        composable(BottomNavItem.Search.route) {
//                val searchViewModel = viewModel<SearchViewModel>()
//                SearchScreen(searchViewModel)
            SearchScreen2(navController, sharedVm)
        }
        composable(BottomNavItem.Profile.route) {
//                val profileViewModel = viewModel<ProfileViewModel>()
//                ProfileScreen(profileViewModel)
            ProfileScreen2(navController, sharedVm)
        }
    }
}

@Composable
fun HomeScreen2(navController: NavHostController, sharedViewModel: SharedViewModel) {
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
