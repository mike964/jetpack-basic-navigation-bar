package com.example.basicnavigationexample.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.basicnavigationexample.NoteDetail
import com.example.basicnavigationexample.bottomNavigation.BottomNavItem
import com.example.basicnavigationexample.bottomNavigation.SharedViewModel

@Composable
fun HomeScreen2(navController: NavHostController, vm: SharedViewModel) {
    val notes by vm.notes.collectAsState()
    /* UI for Home */

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
//                onClick = onAddNote
                onClick = {
                    navController.navigate(NoteDetail())
                }
            ) {
                Icon(Icons.Default.Add, "Add") }
        }
    ) { innerPadding  ->
        Column(   modifier = Modifier.padding(16.dp )) {
            Text(text = "Home Screen")
            Button(onClick = {
                navController.navigate(BottomNavItem.Search.route)
            }) {
                Text(text = "Go to Search")
            }
            LazyColumn( contentPadding = innerPadding,modifier = Modifier.padding(8.dp)) {
                items(notes) { note ->
                    Text(
                        text = note.title,
                        modifier = Modifier.fillMaxWidth().clickable {
//                        onNoteClick(note.id)
                        }.padding(8.dp)
                    )
                }
            }
        }
    }
}

