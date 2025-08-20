package com.example.notesapp.data

data class User(val username: String, val password: String)

object UserRepository {
    private val users = mutableListOf<User>()

    /** Register user baru. Return false kalau username sudah dipakai */
    fun register(username: String, password: String): Boolean {
        if (users.any { it.username == username }) return false
        users.add(User(username, password))
        return true
    }

    /** Cek login */
    fun login(username: String, password: String): Boolean {
        return users.any { it.username == username && it.password == password }
    }
}
