package com.parth.focuslog.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.parth.focuslog.ui.SessionViewModel
import com.parth.focuslog.ui.screens.EditSessionScreen
import com.parth.focuslog.ui.screens.SessionListScreen

// Define navigation route constants for reuse
private const val ROUTE_LIST = "list"
private const val ROUTE_EDIT = "edit?id={id}"

/**
 * Root navigation host for the FocusLog app.
 *
 * This Composable sets up the navigation graph using Jetpack Compose Navigation.
 * It manages transitions between the session list screen and the edit session screen.
 *
 * @param vm        Shared [SessionViewModel] providing session data and CRUD operations.
 * @param modifier  Optional modifier for parent layout adjustments.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FocusNavHost(
    vm: SessionViewModel,
    modifier: Modifier = Modifier
) {
    // Remember the NavController to manage navigation between destinations.
    val navController = rememberNavController()

    // Scaffold provides a consistent layout structure with a TopAppBar and content below.
    Scaffold(
        topBar = {
            // Show back button only if navigation stack is not empty.
            val canPop = navController.previousBackStackEntry != null
            CenterAlignedTopAppBar(
                title = { Text("FocusLog") },
                navigationIcon = {
                    if (canPop) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                }
            )
        }
    ) { paddings ->
        // The navigation host defines the available routes/screens in the app.
        NavHost(
            navController = navController,
            startDestination = ROUTE_LIST, // Entry point of the app (list of sessions).
            modifier = modifier.padding(paddings)
        ) {
            // --- Session List Screen ---
            composable(ROUTE_LIST) {
                SessionListScreen(
                    vm = vm,
                    paddings = paddings,
                    onEdit = { id: Long? ->
                        // When editing or creating a session, navigate to edit screen.
                        // Use -1L as a special marker meaning "new session".
                        navController.navigate("edit?id=${id ?: -1L}")
                    }
                )
            }

            // --- Edit Session Screen ---
            composable(
                route = ROUTE_EDIT,
                arguments = listOf(
                    navArgument("id") {
                        type = NavType.LongType   // Ensure `id` is treated as a Long.
                        defaultValue = -1L        // Default to -1 when no ID is provided.
                    }
                )
            ) { backStackEntry ->
                // Read the passed ID argument (or fallback to -1L).
                val raw = backStackEntry.arguments?.getLong("id") ?: -1L
                // Convert -1L to null to represent "new session".
                val sessionId: Long? = if (raw == -1L) null else raw

                // Show the edit screen, passing the ViewModel and the sessionId.
                // onDone navigates back to the list screen.
                EditSessionScreen(
                    vm = vm,
                    sessionId = sessionId,
                    onDone = { navController.popBackStack() }
                )
            }
        }
    }
}
