package com.parth.focuslog.data

import kotlinx.coroutines.flow.Flow

// Repository sits between ViewModel and DAO; useful for future data sources
class StudySessionRepository(private val dao: StudySessionDao) {

    // Observe all sessions as a Flow
    fun observeAll(): Flow<List<StudySession>> = dao.getAll()

    // CRUD wrappers
    suspend fun get(id: Long) = dao.getById(id)
    suspend fun add(session: StudySession) = dao.insert(session)
    suspend fun update(session: StudySession) = dao.update(session)
    suspend fun delete(session: StudySession) = dao.delete(session)
}
