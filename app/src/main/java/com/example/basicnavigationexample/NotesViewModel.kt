package com.example.basicnavigationexample

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class NotesViewModel : ViewModel() {
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes = _notes.asStateFlow()

    fun addNote(title: String, content: String) {
        val newNote = Note(id = _notes.value.size, title = title, content = content)
        _notes.value += newNote
    }

    fun getNoteById(id: Int?) = _notes.value.find { it.id == id }
}

data class Note(val id: Int, val title: String, val content: String)
