package com.parth.focuslog.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallTopAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.parth.focuslog.R
import com.parth.focuslog.ui.SessionViewModel
import com.parth.focuslog.ui.screens.EditSessionScreen
import com.parth.focuslog.ui.screens.SessionListScreen

sealed class Dest(val route: String) {
    data object List : Dest("list")
    data object Edit : Dest("edit?sessionId={sessionId}")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FocusNavHost(vm: SessionViewModel) {
    val nav = rememberNavController()
    val backStack by nav.currentBackStackEntryAsState()

    Scaffold(
        topBar = { SmallTopAppBar(title = { Text("FocusLog") }) },
        floatingActionButton = {
            if (backStack?.destination?.route == Dest.List.route) {
                FloatingActionButton(onClick = { nav.navigate("edit?sessionId=-1") }) {
                    Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add_session))
                }
            }
        }
    ) { paddings ->
        NavHost(navController = nav, startDestination = Dest.List.route) {
            composable(Dest.List.route) {
                SessionListScreen(
                    vm = vm,
                    paddings = paddings,
                    onEdit = { id -> nav.navigate("edit?sessionId=$id") }
                )
            }
            composable(
                route = Dest.Edit.route,
                arguments = listOf(
                    navArgument("sessionId") { type = NavType.LongType; defaultValue = -1L }
                )
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getLong("sessionId") ?: -1L
                EditSessionScreen(vm = vm, sessionId = id, onDone = { nav.popBackStack() })
            }
        }
    }
}
