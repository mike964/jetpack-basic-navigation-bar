package com.example.basicnavigationexample.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.basicnavigationexample.bottomNavigation.Note
import com.example.basicnavigationexample.bottomNavigation.SharedViewModel

@Composable
fun NoteDetailScreen(
    noteId: Int?,
//                     viewModel: NotesViewModel  ,
    viewModel: SharedViewModel,
    onBack: () -> Unit
) {
    val note = viewModel.getNoteById(noteId)
    var title by remember { mutableStateOf(note?.title ?: "") }
    var content by remember { mutableStateOf(note?.content ?: "") }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(value = title, onValueChange = { title = it }, label = { Text("Title") })
        TextField(value = content, onValueChange = { content = it }, label = { Text("Content") })
        Button(onClick = {
//            viewModel.addNote(title, content)
            viewModel.addNote(
                Note(
                    id = noteId, title, content, System.currentTimeMillis()
                )
            )
            onBack()
        }) { Text("Save Note") }
    }
}