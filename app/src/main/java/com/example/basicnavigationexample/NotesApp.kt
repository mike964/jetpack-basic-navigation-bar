package com.example.basicnavigationexample

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.basicnavigationexample.screens.NoteDetailScreen
import com.example.basicnavigationexample.screens.NotesListScreen

@Composable
fun NotesApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    // Scoping the ViewModel to the NavHost makes it shared across all screens
    val viewModel: NotesViewModel = viewModel()

    NavHost(navController = navController, startDestination = NotesList, modifier = modifier) {
        composable<NotesList> {
            NotesListScreen(
                viewModel = viewModel,
                onAddNote = { navController.navigate(NoteDetail()) },
                onNoteClick = { id -> navController.navigate(NoteDetail(id)) }
            )
        }
//        composable<NoteDetail> { backStackEntry ->
//            val args = backStackEntry.toRoute<NoteDetail>()
//            NoteDetailScreen(
//                noteId = args.noteId,
//                viewModel = viewModel,
//                onBack = { navController.popBackStack() }
//            )
//        }
    }
}