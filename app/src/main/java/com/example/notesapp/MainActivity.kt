package com.example.notesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.notesapp.data.Note
import com.example.notesapp.data.UserRepository
import com.example.notesapp.ui.screen.LoginScreen
import com.example.notesapp.ui.screen.RegisterScreen
import com.example.notesapp.ui.screen.NotesScreen
import com.example.notesapp.ui.theme.NotesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NotesAppTheme {
                NotesApp()
            }
        }
    }
}

@Composable
fun NotesApp() {
    val navController = rememberNavController()

    // state untuk daftar note
    var notes by remember { mutableStateOf<List<Note>>(emptyList()) }

    NavHost(navController = navController, startDestination = "login") {

        composable(route = "login") {
            LoginScreen(
                userRepository = UserRepository,
                onLoginSuccess = { navController.navigate("notes") },
                onRegisterClick = { navController.navigate("register") }
            )
        }

        composable(route = "register") {
            RegisterScreen(
                userRepository = UserRepository,
                onRegisterSuccess = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }

        composable(route = "notes") {
            NotesScreen(
                notes = notes,
                onAddNote = {
                    val newNote = Note(
                        id = notes.size + 1,
                        title = "Note ${notes.size + 1}",
                        content = "Isi note ${notes.size + 1}"
                    )
                    notes = notes + newNote
                },
                onEditNote = { editedNote ->
                    notes = notes.map {
                        if (it.id == editedNote.id) {
                            it.copy(
                                title = editedNote.title,   // replace langsung
                                content = editedNote.content
                            )
                        } else it
                    }
                },
                onDeleteNote = { note ->
                    notes = notes.filter { it.id != note.id }
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
    }
}
