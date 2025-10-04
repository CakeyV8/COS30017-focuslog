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

private const val ROUTE_LIST = "list"
private const val ROUTE_EDIT = "edit?id={id}"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FocusNavHost(
    vm: SessionViewModel,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    Scaffold(
        topBar = {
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
        NavHost(
            navController = navController,
            startDestination = ROUTE_LIST,
            modifier = modifier.padding(paddings)
        ) {
            composable(ROUTE_LIST) {
                SessionListScreen(
                    vm = vm,
                    paddings = paddings,
                    onEdit = { id -> navController.navigate("edit?id=$id") } // use -1 for new
                )
            }

            composable(
                route = "edit?id={id}",
                arguments = listOf(
                    navArgument("id") {
                        type = NavType.LongType
                        defaultValue = -1L
                    }
                )
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getLong("id") ?: -1L
                EditSessionScreen(
                    vm = vm,                                    // <- make sure this is passed
                    sessionId = if (id == -1L) null else id,
                    onDone = { navController.popBackStack() }
                )
            }
        }
    }
}
