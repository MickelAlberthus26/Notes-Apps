package com.example.notesapp.data

/**
 * Model data untuk catatan.
 *
 * @param id ID unik catatan
 * @param title Judul catatan
 * @param content Isi catatan
 */
data class Note(
    val id: Int,
    var title: String = "",
    var content: String = ""
)
