package com.parth.focuslog.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.parth.focuslog.data.StudySession
import com.parth.focuslog.ui.SessionViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun SessionListScreen(
    vm: SessionViewModel,
    paddings: PaddingValues,
    onEdit: (Long) -> Unit
) {
    val sessions by vm.sessions.collectAsState()
    if (sessions.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize().padding(paddings),
            contentAlignment = Alignment.Center
        ) {
            Text("No sessions yet. Tap + to add one.")
        }
    } else {
        LazyColumn(Modifier.fillMaxSize().padding(paddings)) {
            items(items = sessions, key = { it.id }) { s ->
                SessionRow(
                    s = s,
                    onClick = { onEdit(s.id) },
                    onDelete = { vm.delete(s) }
                )
                Divider()
            }
        }
    }
}

@Composable
private fun SessionRow(
    s: StudySession,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    val date = SimpleDateFormat("EEE, dd MMM yyyy HH:mm", Locale.getDefault())
        .format(Date(s.timestamp))
    ListItem(
        headlineContent = { Text(s.title, fontWeight = FontWeight.SemiBold) },
        supportingContent = {
            Text("$date  •  ${s.durationMinutes} min  •  ${s.tag}  •  ⭐${s.rating}")
        },
        modifier = Modifier
            .clickable { onClick() }
            .padding(horizontal = 8.dp),
        trailingContent = {
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, contentDescription = "Delete")
            }
        }
    )
}
