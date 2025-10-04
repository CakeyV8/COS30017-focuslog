@file:OptIn(ExperimentalMaterial3Api::class)

package com.parth.focuslog.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.parth.focuslog.data.StudySession
import com.parth.focuslog.ui.SessionViewModel

/**
 * Composable screen that displays a scrollable list of study sessions
 * retrieved from the [SessionViewModel].
 *
 * - Provides a FloatingActionButton to create a new session.
 * - Each session is shown inside an [ElevatedCard] with title, tag, duration,
 *   and rating.
 * - Includes actions to expand and show notes, edit a session, or delete it.
 *
 * @param vm ViewModel that exposes study session data and CRUD operations
 * @param paddings Padding values applied from parent Scaffold (system bars etc.)
 * @param onEdit Callback invoked when creating or editing a session
 */
@Composable
fun SessionListScreen(
    vm: SessionViewModel,
    paddings: PaddingValues,
    onEdit: (Long?) -> Unit
) {
    // Collect the list of StudySession objects as Compose state.
    // Any changes in the underlying Flow will recompose this UI.
    val sessions by vm.sessions.collectAsState(initial = emptyList())

    Scaffold(
        floatingActionButton = {
            // FAB allows user to create a new session.
            FloatingActionButton(onClick = { onEdit(null) }) {
                Icon(Icons.Filled.Edit, contentDescription = "New session")
            }
        }
    ) { inner ->
        // LazyColumn efficiently renders a scrollable list of sessions.
        LazyColumn(
            contentPadding = PaddingValues(
                start = 12.dp,
                end = 12.dp,
                top = paddings.calculateTopPadding() + 8.dp,
                // Ensure bottom padding accounts for navigation bars + FAB spacing.
                bottom = maxOf(paddings.calculateBottomPadding(), inner.calculateBottomPadding()) + 80.dp
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Render each StudySession in the list.
            items(
                items = sessions,
                key = { s: StudySession -> s.id } // Stable key for performance.
            ) { session: StudySession ->
                // Track whether notes are expanded for this session card.
                var expanded by remember(session.id) { mutableStateOf(false) }

                ElevatedCard(
                    onClick = { onEdit(session.id) }, // Click card = edit session.
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            // Left-hand column: title, metadata, and rating.
                            Column(Modifier.weight(1f)) {
                                Text(
                                    text = session.title.ifBlank { "Untitled" },
                                    style = MaterialTheme.typography.titleMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis // Prevent overflow in UI.
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    text = buildString {
                                        // Show tag if present, followed by duration.
                                        if (session.tag.isNotBlank()) append("${session.tag} • ")
                                        append("${session.durationMinutes} min")
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(Modifier.height(6.dp))
                                RatingRow(rating = session.rating)
                            }

                            // Right-hand row: expand, edit, delete icons.
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(onClick = { expanded = !expanded }) {
                                    Icon(
                                        imageVector = Icons.Filled.ChevronRight,
                                        contentDescription = "Expand",
                                        // Rotate chevron to indicate expanded state.
                                        modifier = Modifier.rotate(if (expanded) 90f else 0f)
                                    )
                                }
                                IconButton(onClick = { onEdit(session.id) }) {
                                    Icon(Icons.Filled.Edit, contentDescription = "Edit")
                                }
                                IconButton(onClick = { vm.delete(session) }) {
                                    Icon(Icons.Filled.Delete, contentDescription = "Delete")
                                }
                            }
                        }

                        // If expanded, show session notes below divider.
                        val notes = session.notes
                        if (expanded && !notes.isNullOrBlank()) {
                            Spacer(Modifier.height(8.dp))
                            Divider()
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = notes.orEmpty(),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Composable that displays a row of star icons representing a rating.
 *
 * @param rating Current rating value (0–5)
 * @param maxStars Maximum stars shown (default 5)
 */
@Composable
private fun RatingRow(rating: Int, maxStars: Int = 5) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(maxStars) { idx ->
            val filled = idx < rating
            Icon(
                imageVector = if (filled) Icons.Filled.Star else Icons.Outlined.StarBorder,
                contentDescription = null,
                tint = if (filled) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.width(6.dp))
        Text(
            text = "$rating/$maxStars",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
