package com.example.basicnavigationexample.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.basicnavigationexample.NotesViewModel

@Composable
fun NotesListScreen(viewModel: NotesViewModel, onAddNote: () -> Unit, onNoteClick: (Int) -> Unit) {
    val notes by viewModel.notes.collectAsState()
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddNote) { Icon(Icons.Default.Add, "Add") }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(notes) { note ->
                Text(
                    text = note.title,
                    modifier = Modifier.fillMaxWidth().clickable { onNoteClick(note.id) }.padding(16.dp)
                )
            }
        }
    }
}
