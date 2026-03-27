package com.example.basicnavigationexample

import kotlinx.serialization.Serializable

@Serializable
object NotesList

@Serializable
data class NoteDetail(val noteId: Int? = null)