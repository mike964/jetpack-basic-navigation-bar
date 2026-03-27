package com.example.basicnavigationexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.basicnavigationexample.bottomNavigation.BottomNavigationBar
//import com.example.basicnavigationexample.bottomNavigation.MainScreen
import com.example.basicnavigationexample.bottomNavigation.NavigationGraph
import com.example.basicnavigationexample.ui.theme.BasicNavigationExampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BasicNavigationExampleTheme {
                val navController = rememberNavController()
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = { BottomNavigationBar(navController = navController) }) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )

                    // # Example 1 - Basic navigation
//                  NavGraph()
                    // # Example 2 - Notes with ViewModel & Navigation
//                    NotesApp(modifier = Modifier.padding(innerPadding))

                    // # Example 3 - Bottom navigation
                    // Pass the inner padding to the NavHost to ensure content is not obscured
                    NavigationGraph(navController = navController, innerPadding = innerPadding)
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    BasicNavigationExampleTheme {
//        Greeting("Android")
//    }
//}