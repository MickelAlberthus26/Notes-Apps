package com.example.notesapp.data

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

class NotesRepository {
    private val _notes = mutableStateListOf<Note>()
    val notes: SnapshotStateList<Note> = _notes
    private var nextId = 1

    /** Tambah catatan baru */
    fun addNote(title: String, content: String) {
        _notes.add(Note(nextId++, title.trim(), content.trim()))
    }

    /** Hapus catatan berdasarkan ID */
    fun deleteNote(id: Int) {
        _notes.removeAll { it.id == id }
    }

    /** Update catatan berdasarkan ID */
    fun updateNote(id: Int, newTitle: String, newContent: String) {
        _notes.find { it.id == id }?.apply {
            title = newTitle.trim()
            content = newContent.trim()
        }
    }

    /** Cari catatan berdasarkan ID */
    fun findNote(id: Int): Note? = _notes.find { it.id == id }
}
