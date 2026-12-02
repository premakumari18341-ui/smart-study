package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LocalStudentEntity::class,
        NoteBookmarkEntity::class,
        RecentNoteEntity::class,
        ChapterCompletionEntity::class,
        RecentChapterEntity::class,
        StudyTaskEntity::class,
        UploadedChapterEntity::class,
        EarnedTestPointEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class SmartStudyDatabase : RoomDatabase() {
    abstract fun smartStudyDao(): SmartStudyDao

    companion object {
        @Volatile
        private var INSTANCE: SmartStudyDatabase? = null

        fun getInstance(context: Context): SmartStudyDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SmartStudyDatabase::class.java,
                    "smart_study_phase2_v3.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
