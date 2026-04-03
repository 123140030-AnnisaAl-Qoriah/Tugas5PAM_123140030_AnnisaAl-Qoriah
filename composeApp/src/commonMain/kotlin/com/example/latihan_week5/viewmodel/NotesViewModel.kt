package com.example.latihan_week5.viewmodel


import androidx.lifecycle.ViewModel
import com.example.latihan_week5.model.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NotesViewModel : ViewModel() {
    // State penyimpanan catatan
    private val _notes = MutableStateFlow<List<Note>>(
        listOf(
            Note(1, "Halo KMP!", "Ini adalah catatan pertama saya di Compose Multiplatform."),
            Note(2, "Ide Aplikasi", "Bikin aplikasi manajemen keuangan.", isFavorite = true)
        )
    )
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    fun addNote(title: String, content: String) {
        val newId = (_notes.value.maxOfOrNull { it.id } ?: 0) + 1
        val newNote = Note(id = newId, title = title, content = content)
        _notes.update { it + newNote }
    }

    fun updateNote(id: Int, title: String, content: String) {
        _notes.update { currentNotes ->
            currentNotes.map { if (it.id == id) it.copy(title = title, content = content) else it }
        }
    }

    fun toggleFavorite(id: Int) {
        _notes.update { currentNotes ->
            currentNotes.map { if (it.id == id) it.copy(isFavorite = !it.isFavorite) else it }
        }
    }
}