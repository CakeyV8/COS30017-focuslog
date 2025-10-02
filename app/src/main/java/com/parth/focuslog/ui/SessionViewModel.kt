package com.parth.focuslog.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.parth.focuslog.data.AppDatabase
import com.parth.focuslog.data.StudySession
import com.parth.focuslog.data.StudySessionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// Holds UI state and exposes CRUD methods to the UI.
// Uses Room via a Repository and Coroutines for background work.
class SessionViewModel(app: Application) : AndroidViewModel(app) {

    private val repo: StudySessionRepository
    val sessions: StateFlow<List<StudySession>>

    init {
        val dao = AppDatabase.get(app).studySessionDao()
        repo = StudySessionRepository(dao)

        // Expose all sessions as a hot StateFlow the UI can collect
        sessions = repo.observeAll().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )
    }

    // Insert or update depending on whether id is null/0
    fun addOrUpdate(
        id: Long?,
        title: String,
        timestamp: Long,
        duration: Int,
        tag: String,
        notes: String?,
        rating: Int
    ) {
        viewModelScope.launch {
            val s = StudySession(
                id = id ?: 0,
                title = title.trim(),
                timestamp = timestamp,
                durationMinutes = duration,
                tag = tag.trim(),
                notes = notes?.trim(),
                rating = rating
            )
            if (id == null || id == 0L) repo.add(s) else repo.update(s)
        }
    }

    fun delete(session: StudySession) {
        viewModelScope.launch { repo.delete(session) }
    }
}
