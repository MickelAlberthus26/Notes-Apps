package com.example.notesapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.notesapp.data.NotesRepository
import com.example.notesapp.data.UserRepository
import com.example.notesapp.ui.screen.AddNoteScreen
import com.example.notesapp.ui.screen.EditNoteScreen
import com.example.notesapp.ui.screen.LoginScreen
import com.example.notesapp.ui.screen.NotesScreen
import com.example.notesapp.ui.screen.RegisterScreen

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val NOTES = "notes"
    const val ADD = "add"
    const val EDIT = "edit/{noteId}"

    fun editRoute(noteId: Int) = "edit/$noteId"
}

@Composable
fun AppNavHost(
    navController: NavHostController,
    repository: NotesRepository
) {
    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        // Login
        composable(Routes.LOGIN) {
            LoginScreen(
                userRepository = UserRepository, // <-- WAJIB dikirim
                onLoginSuccess = {
                    navController.navigate(Routes.NOTES) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onRegisterClick = { navController.navigate(Routes.REGISTER) }
            )
        }

        // Register
        composable(Routes.REGISTER) {
            RegisterScreen(
                userRepository = UserRepository, // <-- WAJIB dikirim
                onRegisterSuccess = { navController.popBackStack() }, // balik ke Login
                onBack = { navController.popBackStack() }
            )
        }

        // Notes List
        composable(Routes.NOTES) {
            NotesScreen(
                notes = repository.notes,
                onAddNote = { navController.navigate(Routes.ADD) },
                onEditNote = { note -> navController.navigate(Routes.editRoute(note.id)) },
                onDeleteNote = { note -> repository.deleteNote(note.id) },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.NOTES) { inclusive = true }
                    }
                }
            )
        }

        // Add Note
        composable(Routes.ADD) {
            AddNoteScreen(
                repository = repository,
                onNoteAdded = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }

        // Edit Note
        composable(
            route = Routes.EDIT,
            arguments = listOf(navArgument("noteId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("noteId") ?: return@composable
            EditNoteScreen(
                noteId = id,
                repository = repository,
                onNoteUpdated = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
