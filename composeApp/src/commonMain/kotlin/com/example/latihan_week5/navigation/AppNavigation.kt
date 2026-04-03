package com.example.latihan_week5.navigation
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.latihan_week5.screens.notes.*
import com.example.latihan_week5.screens.favorites.FavoritesScreen
import com.example.latihan_week5.screens.profile.ProfileScreen
import com.example.latihan_week5.viewmodel.NotesViewModel

@Composable
fun AppNavigation(viewModel: NotesViewModel = viewModel()) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Collect state dari ViewModel (Agar UI update otomatis saat data berubah)
    val notes by viewModel.notes.collectAsState()

    Scaffold(
        // 1. FLOATING ACTION BUTTON (Tombol +)
        floatingActionButton = {
            if (currentRoute == BottomNavItem.Notes.route) {
                FloatingActionButton(onClick = { navController.navigate(Screen.AddNote.route) }) {
                    Icon(Icons.Default.Add, contentDescription = "Add Note")
                }
            }
        },

        // 2. BOTTOM NAVIGATION BAR (Tab Notes, Favorites, Profile)
        bottomBar = {
            // Sembunyikan BottomNav jika berada di layar Detail, Add, atau Edit
            val bottomNavRoutes = listOf(
                BottomNavItem.Notes.route,
                BottomNavItem.Favorites.route,
                BottomNavItem.Profile.route
            )

            if (currentRoute in bottomNavRoutes) {
                NavigationBar {
                    val items = listOf(BottomNavItem.Notes, BottomNavItem.Favorites, BottomNavItem.Profile)
                    items.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->

        // 3. NAVHOST (Pengatur perpindahan layar)
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Notes.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            // --- TAB UTAMA (Bottom Nav) ---
            composable(BottomNavItem.Notes.route) {
                NoteListScreen(
                    notes = notes,
                    onNoteClick = { noteId -> navController.navigate(Screen.NoteDetail.createRoute(noteId)) }
                )
            }
            composable(BottomNavItem.Favorites.route) {
                // Filter notes yang isFavorite == true
                NoteListScreen(
                    notes = notes.filter { it.isFavorite },
                    onNoteClick = { noteId -> navController.navigate(Screen.NoteDetail.createRoute(noteId)) }
                )
            }
            composable(BottomNavItem.Profile.route) { ProfileScreen() }

            // --- LAYAR TAMBAHAN (Detail, Add, Edit) ---
            composable(Screen.AddNote.route) {
                AddNoteScreen(
                    onSave = { title, content ->
                        viewModel.addNote(title, content)
                        navController.popBackStack() // Kembali setelah simpan
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Screen.NoteDetail.route,
                arguments = listOf(navArgument("noteId") { type = NavType.IntType })
            ) { backStackEntry ->
                val noteId = backStackEntry.arguments?.getInt("noteId") ?: 0
                val note = notes.find { it.id == noteId } // Cari data note berdasarkan ID

                NoteDetailScreen(
                    note = note,
                    onBack = { navController.popBackStack() },
                    onEditClick = { id -> navController.navigate(Screen.EditNote.createRoute(id)) },
                    onToggleFavorite = { id -> viewModel.toggleFavorite(id) }
                )
            }

            composable(
                route = Screen.EditNote.route,
                arguments = listOf(navArgument("noteId") { type = NavType.IntType })
            ) { backStackEntry ->
                val noteId = backStackEntry.arguments?.getInt("noteId") ?: 0
                val note = notes.find { it.id == noteId }

                EditNoteScreen(
                    note = note,
                    onSave = { title, content ->
                        viewModel.updateNote(noteId, title, content)
                        navController.popBackStack() // Kembali ke detail setelah edit
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}