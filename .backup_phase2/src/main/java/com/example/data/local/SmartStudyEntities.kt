package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "local_students")
data class LocalStudentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val fullName: String,
    val age: Int,
    val contact: String,
    val passwordHash: String,
    val passwordSalt: String,
    val educationLevelId: String,
    val state: String,
    val district: String,
    val preferredLanguageName: String,
    val subjectsCsv: String,
    val examInterestsCsv: String,
    val availableDeviceName: String,
    val guardianConsentConfirmed: Boolean,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "note_bookmarks")
data class NoteBookmarkEntity(
    @PrimaryKey val noteId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "recent_notes")
data class RecentNoteEntity(
    @PrimaryKey val noteId: String,
    val openedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "chapter_completions")
data class ChapterCompletionEntity(
    @PrimaryKey val chapterId: String,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "recent_chapters")
data class RecentChapterEntity(
    @PrimaryKey val chapterId: String,
    val openedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "study_tasks")
data class StudyTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val subject: String,
    val chapterTitle: String = "",
    val goalTypeName: String,
    val scheduledSlot: String,
    val durationMinutes: Int,
    val isCompleted: Boolean = false,
    val isDemoSeed: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "uploaded_chapters")
data class UploadedChapterEntity(
    @PrimaryKey val id: String,
    val boardName: String,
    val levelId: String,
    val subject: String,
    val chapterNumber: Int,
    val titleEn: String,
    val titleHi: String,
    val topicTitle: String,
    val simpleExplanation: String,
    val definitions: String,
    val examples: String,
    val importantPoints: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "earned_test_points")
data class EarnedTestPointEntity(
    @PrimaryKey val chapterId: String,
    val pointsAwarded: Int,
    val bestPercentage: Int,
    val awardedAt: Long = System.currentTimeMillis()
)
