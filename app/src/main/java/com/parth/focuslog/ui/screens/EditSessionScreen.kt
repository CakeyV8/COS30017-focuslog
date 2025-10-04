package com.parth.focuslog.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.parth.focuslog.ui.SessionViewModel
import java.util.Calendar

@Composable
fun EditSessionScreen(
    vm: SessionViewModel,
    sessionId: Long?,
    onDone: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var tag by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("60") }
    var notes by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf("4") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            singleLine = true
        )
        OutlinedTextField(
            value = tag,
            onValueChange = { tag = it },
            label = { Text("Tag") },
            singleLine = true
        )
        OutlinedTextField(
            value = duration,
            onValueChange = { duration = it.filter(Char::isDigit) },
            label = { Text("Duration (minutes)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )
        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            label = { Text("Notes") },
            minLines = 3
        )
        OutlinedTextField(
            value = rating,
            onValueChange = { rating = it.filter(Char::isDigit).take(1) },
            label = { Text("Rating (1–5)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {
                val dur = duration.toIntOrNull() ?: 0
                val rate = rating.toIntOrNull()?.coerceIn(1, 5) ?: 3
                val now = Calendar.getInstance().timeInMillis

                val safeTitle = title.trim().ifBlank { "Untitled" }
                val safeTag = tag.trim()
                val safeNotes: String? = notes.trim().ifBlank { null }

                vm.addOrUpdate(
                    id = sessionId,
                    title = safeTitle,
                    timestamp = now,
                    duration = dur,
                    tag = safeTag,
                    notes = safeNotes,
                    rating = rate
                )
                onDone()
            }) {
                Text("Save")
            }

            OutlinedButton(onClick = onDone) { Text("Cancel") }
        }
    }
}
