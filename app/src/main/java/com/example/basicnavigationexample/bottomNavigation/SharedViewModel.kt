package com.example.basicnavigationexample.bottomNavigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.collections.plus

class SharedViewModel : ViewModel() {
    var count by mutableIntStateOf(0)
        private set
    fun increment() { count++ }
    fun decrement() { count-- }
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes = _notes.asStateFlow()

    init {
        // Load initial notes (e.g., from a repository or database)
        loadNotes()
    }

    private fun loadNotes() {
        // Example: fetch notes from a repository
        _notes.value = listOf(
            Note(1, "First Note", "This is the content.", System.currentTimeMillis()),
            Note(2, "Second Note", "More content here.", System.currentTimeMillis())
        )
    }

//    fun addNote(title: String, content: String) {
//        val newNote = Note(id = _notes.value.size, title = title, content = content, timestamp = System.currentTimeMillis())
//        _notes.value += newNote
//    }
    // Function to handle user actions, e.g., adding a note
    fun addNote(note: Note) {
        val currentList = _notes.value
        _notes.value = currentList + note
    }

    fun getNoteById(id: Int?) = _notes.value.find { it.id == id }
}

data class Note(val id: Int?, val title: String, val content: String , val timestamp: Long = System.currentTimeMillis())
