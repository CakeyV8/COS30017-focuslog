package com.parth.focuslog.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Room entity representing one study session row in the database
@Entity(tableName = "study_sessions")
data class StudySession(
    @PrimaryKey(autoGenerate = true) val id: Long = 0, // primary key, auto-generated
    val title: String,              // session title
    val timestamp: Long,            // when the session happened (epoch millis)
    val durationMinutes: Int,       // length in minutes
    val tag: String,                // category/subject
    val notes: String?,             // optional notes
    val rating: Int                 // 1..5
)
