@file:OptIn(ExperimentalMaterial3Api::class)

package com.parth.focuslog.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Label
import androidx.compose.material.icons.automirrored.filled.Notes
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.parth.focuslog.data.StudySession
import com.parth.focuslog.ui.SessionViewModel
import kotlinx.coroutines.launch
import kotlin.math.max

@Composable
fun EditSessionScreen(
    vm: SessionViewModel,
    sessionId: Long?,
    onDone: () -> Unit
) {
    val sessions by vm.sessions.collectAsState(initial = emptyList())
    val existing = remember(sessions, sessionId) {
        sessions.firstOrNull { it.id == sessionId }
    }

    var title by rememberSaveable(existing?.id) { mutableStateOf(existing?.title.orEmpty()) }
    var tag by rememberSaveable(existing?.id) { mutableStateOf(existing?.tag.orEmpty()) }
    var minutesText by rememberSaveable(existing?.id) {
        mutableStateOf((existing?.durationMinutes ?: 0).coerceAtLeast(0).toString())
    }
    var rating by rememberSaveable(existing?.id) { mutableStateOf((existing?.rating ?: 3).coerceIn(1, 5)) }
    var notes by rememberSaveable(existing?.id) { mutableStateOf(existing?.notes.orEmpty()) }

    val scope = rememberCoroutineScope()
    val saveEnabled = title.isNotBlank() || notes.isNotBlank() || tag.isNotBlank() || (minutesText.toIntOrNull() ?: 0) > 0

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (existing == null) "New Session" else "Edit Session") },
                navigationIcon = {
                    IconButton(onClick = onDone) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            scope.launch {
                                val mins = minutesText.toIntOrNull() ?: 0
                                vm.addOrUpdate(
                                    id = existing?.id,
                                    title = title.trim(),
                                    timestamp = existing?.timestamp ?: System.currentTimeMillis(),
                                    duration = max(0, mins),
                                    tag = tag.trim(),
                                    notes = notes.trim(),
                                    rating = rating.coerceIn(1, 5)
                                )
                                onDone()
                            }
                        },
                        enabled = saveEnabled
                    ) {
                        Icon(Icons.Filled.Save, contentDescription = "Save")
                    }
                }
            )
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "FocusLog",
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            ElevatedCard(elevation = CardDefaults.elevatedCardElevation(2.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {

                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Title") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next),
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = tag,
                        onValueChange = { tag = it },
                        label = { Text("Tag") },
                        singleLine = true,
                        leadingIcon = { Icon(Icons.AutoMirrored.Filled.Label, contentDescription = null) },
                        keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next),
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = minutesText,
                        onValueChange = { minutesText = it.filter { ch -> ch.isDigit() }.take(4) },
                        label = { Text("Duration (minutes)") },
                        singleLine = true,
                        leadingIcon = { Icon(Icons.Filled.AccessTime, contentDescription = null) },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next
                        ),
                        trailingIcon = { Text("min", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Rating", style = MaterialTheme.typography.labelLarge)
                        StarChooser(rating = rating, onChange = { rating = it })
                    }

                    OutlinedTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = { Text("Notes") },
                        minLines = 4,
                        maxLines = 8,
                        leadingIcon = { Icon(Icons.AutoMirrored.Filled.Notes, contentDescription = null) },
                        keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                val mins = minutesText.toIntOrNull() ?: 0
                                vm.addOrUpdate(
                                    id = existing?.id,
                                    title = title.trim(),
                                    timestamp = existing?.timestamp ?: System.currentTimeMillis(),
                                    duration = max(0, mins),
                                    tag = tag.trim(),
                                    notes = notes.trim(),
                                    rating = rating.coerceIn(1, 5)
                                )
                                onDone()
                            }
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        val mins = minutesText.toIntOrNull() ?: 0
                        vm.addOrUpdate(
                            id = existing?.id,
                            title = title.trim(),
                            timestamp = existing?.timestamp ?: System.currentTimeMillis(),
                            duration = max(0, mins),
                            tag = tag.trim(),
                            notes = notes.trim(),
                            rating = rating.coerceIn(1, 5)
                        )
                        onDone()
                    },
                    enabled = saveEnabled,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Filled.Save, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Save")
                }
                OutlinedButton(
                    onClick = onDone,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancel")
                }
            }
        }
    }
}

@Composable
private fun StarChooser(
    rating: Int,
    onChange: (Int) -> Unit,
    maxStars: Int = 5
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(maxStars) { idx ->
            val filled = idx < rating
            IconButton(onClick = { onChange(idx + 1) }) {
                Icon(
                    imageVector = if (filled) Icons.Filled.Star else Icons.Outlined.StarBorder,
                    contentDescription = null,
                    tint = if (filled) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Text("$rating / $maxStars", color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
