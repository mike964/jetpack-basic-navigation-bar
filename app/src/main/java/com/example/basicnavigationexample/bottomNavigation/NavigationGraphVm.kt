package com.example.basicnavigationexample.bottomNavigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.basicnavigationexample.NoteDetail
import com.example.basicnavigationexample.screens.HomeScreen2
import com.example.basicnavigationexample.screens.NoteDetailScreen
import com.example.basicnavigationexample.screens.ProfileScreen2
import com.example.basicnavigationexample.screens.SearchScreen2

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
        composable<NoteDetail> { backStackEntry ->
            val args = backStackEntry.toRoute<NoteDetail>()
            NoteDetailScreen(
                noteId = args.noteId,
                viewModel = sharedVm,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

