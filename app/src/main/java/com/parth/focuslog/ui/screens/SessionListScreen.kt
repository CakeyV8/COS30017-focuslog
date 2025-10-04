package com.parth.focuslog.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.parth.focuslog.ui.SessionViewModel
// import androidx.compose.runtime.livedata.observeAsState // <-- use this instead if vm.sessions is LiveData

@Composable
fun SessionListScreen(
    vm: SessionViewModel,
    paddings: PaddingValues,
    onEdit: (Long?) -> Unit
) {
    // If vm.sessions is a StateFlow/Flow<List<Session>>
    val sessions by vm.sessions.collectAsState(initial = emptyList())

    // If it's LiveData<List<Session>> instead, replace the line above with:
    // val sessions by vm.sessions.observeAsState(initial = emptyList())

    var selectedId by remember { mutableStateOf<Long?>(null) }
    val selected = sessions.find { s -> s.id == selectedId }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { onEdit(null) }) {
                Icon(Icons.Filled.Add, contentDescription = "Add")
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddings)
                .padding(innerPadding)
        ) {
            if (sessions.isEmpty()) {
                Text(
                    text = "No sessions yet. Tap + to add one.",
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(8.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(
                        items = sessions,
                        key = { s -> s.id ?: s.hashCode().toLong() }
                    ) { s ->
                        Card(
                            modifier = Modifier
                                .clickable { selectedId = s.id }
                                .padding(2.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            androidx.compose.foundation.layout.Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = s.title,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(text = "★ ${s.rating}")
                                // Add minutes back once we know the exact field:
                                // Text(text = "${s.<minutesField>} min")
                                s.tag.takeIf { tag -> tag.isNotBlank() }?.let { tag ->
                                    Text(text = "Tag: $tag")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (selected != null) {
        AlertDialog(
            onDismissRequest = { selectedId = null },
            confirmButton = {
                TextButton(onClick = {
                    selected.id?.let(onEdit)
                    selectedId = null
                }) { Text("Edit") }
            },
            dismissButton = {
                TextButton(onClick = { selectedId = null }) { Text("Close") }
            },
            title = { Text(selected.title) },
            text = {
                androidx.compose.foundation.layout.Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Rating: ${selected.rating}")
                    selected.tag.takeIf { t -> t.isNotBlank() }?.let { t -> Text("Tag: $t") }
                    selected.notes?.takeIf { n -> n.isNotBlank() }?.let { n -> Text("Notes:\n$n") }
                }
            }
        )
    }
}
