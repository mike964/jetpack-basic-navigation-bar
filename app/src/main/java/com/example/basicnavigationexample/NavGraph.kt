package com.example.basicnavigationexample

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.basicnavigationexample.screens.ScreenA
import com.example.basicnavigationexample.screens.ScreenB
import com.example.basicnavigationexample.screens.ScreenC


@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(navController, "A") {

        composable(route = "A") {
            ScreenA(navController)
        }
        composable(
//            route = "B/{name}/{age}",
            route ="B?name={name}&age={age}",
            arguments = listOf(
                navArgument(name = "name") {
                    type = NavType.StringType
                    defaultValue = ""
                },
                navArgument(name = "age") {
                    type = NavType.IntType
                    defaultValue = 0
                }
            )) { backStackEntry ->
            ScreenB(
                myName = backStackEntry.arguments?.getString("name"),
                myAge = backStackEntry.arguments?.getInt("age"), navController
            )
        }
        composable(route = "C") {
            ScreenC(navController)
        }
    }


}

