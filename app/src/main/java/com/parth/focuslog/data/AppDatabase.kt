package com.parth.focuslog.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// The Room database holding the StudySession table and exposing the DAO
@Database(entities = [StudySession::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun studySessionDao(): StudySessionDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        // Singleton accessor so we only keep one DB instance in the app
        fun get(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "focuslog.db"
                )
                    .fallbackToDestructiveMigration() // dev-friendly: wipes on schema change
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
