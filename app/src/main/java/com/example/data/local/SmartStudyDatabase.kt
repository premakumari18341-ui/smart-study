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
        EarnedTestPointEntity::class,
        StoryEntity::class,
        StoryLikeEntity::class,
        StoryReportEntity::class,
        SubmittedReelEntity::class,
        ReelLikeEntity::class,
        ReelBookmarkEntity::class,
        ReelReportEntity::class,
        BlockedCreatorEntity::class,
        PointTransactionEntity::class,
        ReelUnlockSessionEntity::class
    ],
    version = 4,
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
                    "smart_study_social_v4.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
