package com.parth.focuslog.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

// Data access object with CRUD operations for StudySession
@Dao
interface StudySessionDao {

    // Stream all sessions ordered by most recent
    @Query("SELECT * FROM study_sessions ORDER BY timestamp DESC")
    fun getAll(): Flow<List<StudySession>>

    // Get a single session by id
    @Query("SELECT * FROM study_sessions WHERE id = :id")
    suspend fun getById(id: Long): StudySession?

    // Insert or replace a session, returns new row id
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: StudySession): Long

    // Update an existing session
    @Update
    suspend fun update(session: StudySession)

    // Delete a session
    @Delete
    suspend fun delete(session: StudySession)
}
