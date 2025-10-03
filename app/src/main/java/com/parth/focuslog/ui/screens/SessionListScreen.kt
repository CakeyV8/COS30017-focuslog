package com.parth.focuslog.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.parth.focuslog.ui.SessionViewModel

/**
 * Shows the list of study sessions and a FAB to add a new one.
 * When FAB is tapped we call onEdit(-1L), which your NavHost
 * interprets as "create new" (it navigates to edit?id=-1).
 */
@Composable
fun SessionListScreen(
    vm: SessionViewModel,
    paddings: PaddingValues,
    onEdit: (Long) -> Unit
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { onEdit(-1L) }) {
                Icon(Icons.Filled.Add, contentDescription = "Add session")
            }
        }
    ) { inner ->
        // Merge Scaffold's content padding with paddings from the Nav Scaffold
        val contentPadding = PaddingValues(
            start = inner.calculateLeftPadding(layoutDirection = androidx.compose.ui.unit.LayoutDirection.Ltr),
            top = inner.calculateTopPadding(),
            end = inner.calculateRightPadding(layoutDirection = androidx.compose.ui.unit.LayoutDirection.Ltr),
            bottom = inner.calculateBottomPadding()
        )

        Box(
            modifier = Modifier
                .padding(paddings)      // padding from the top-level Scaffold in FocusNavHost
                .padding(contentPadding) // padding from this screen's Scaffold
                .fillMaxSize()
        ) {
            // TODO: Replace with your LazyColumn of sessions.
            Text(
                text = "No sessions yet. Tap + to add one.",
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}
