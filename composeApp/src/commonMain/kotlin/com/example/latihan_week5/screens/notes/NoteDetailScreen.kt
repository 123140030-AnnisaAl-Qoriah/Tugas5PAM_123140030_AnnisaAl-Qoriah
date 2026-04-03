package com.example.latihan_week5.screens.notes

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.latihan_week5.model.Note

@Composable
fun NoteDetailScreen(
    note: Note?,
    onBack: () -> Unit,
    onEditClick: (Int) -> Unit,
    onToggleFavorite: (Int) -> Unit
) {
    if (note == null) {
        Text("Catatan tidak ditemukan")
        return
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(note.title, style = MaterialTheme.typography.headlineMedium)
            IconButton(onClick = { onToggleFavorite(note.id) }) {
                Icon(
                    imageVector = if (note.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (note.isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(note.content, style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.weight(1f))

        Row {
            OutlinedButton(onClick = onBack) { Text("Kembali") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { onEditClick(note.id) }) { Text("Edit") }
        }
    }
}