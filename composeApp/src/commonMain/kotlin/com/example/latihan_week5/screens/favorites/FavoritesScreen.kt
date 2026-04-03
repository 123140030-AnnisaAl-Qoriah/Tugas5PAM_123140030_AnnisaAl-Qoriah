package com.example.latihan_week5.screens.favorites


import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.latihan_week5.model.Note

@Composable
fun FavoritesScreen(notes: List<Note>, onNoteClick: (Int) -> Unit) {
    if (notes.isEmpty()) {
        Text("Belum ada catatan.")
    } else {
        LazyColumn {
            items(notes) { note ->
                ListItem(
                    headlineContent = { Text(note.title) },
                    supportingContent = {
                        Text(note.content.take(30) + if (note.content.length > 30) "..." else "")
                    },
                    modifier = Modifier.clickable { onNoteClick(note.id) }
                )
                Divider()
            }
        }
    }
}