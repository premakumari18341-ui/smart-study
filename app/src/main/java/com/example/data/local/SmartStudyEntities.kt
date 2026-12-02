package com.example.data.local

import androidx.room.Entity
import androidx.room.Index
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
    val username: String = "",
    val displayName: String = fullName,
    val profilePhotoUri: String? = null,
    val avatarPresetId: String = "book_light",
    val bio: String = "",
    val showClassAndInterests: Boolean = true,
    val profileVisibilityName: String = "PUBLIC_STUDENTS",
    val storyVisibilityName: String = "PUBLIC_STUDENTS",
    val allowStoryViewCounts: Boolean = true,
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

@Entity(tableName = "student_stories")
data class StoryEntity(
    @PrimaryKey val id: String,
    val authorStudentId: Long,
    val authorUsername: String,
    val authorDisplayName: String,
    val authorClassLabel: String,
    val photoUri: String?,
    val caption: String,
    val stylePresetName: String,
    val musicTrackId: String?,
    val musicTrackTitle: String?,
    val musicArtist: String?,
    val musicSegmentStartSec: Int,
    val musicVolumePercent: Int,
    val createdAtMillis: Long,
    val expiresAtMillis: Long,
    val baseLikeCount: Int = 0,
    val viewCount: Int = 1,
    val visibilityName: String = "PUBLIC_STUDENTS",
    val isDemoContent: Boolean = false,
    val moderationStatusName: String = "APPROVED"
)

@Entity(tableName = "story_likes")
data class StoryLikeEntity(
    @PrimaryKey val storyId: String,
    val likedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "story_reports")
data class StoryReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val storyId: String,
    val reason: String,
    val reportedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "submitted_reels")
data class SubmittedReelEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val categoryName: String,
    val boardName: String,
    val levelId: String,
    val subject: String,
    val chapterId: String,
    val chapterTitle: String,
    val topic: String,
    val videoUri: String?,
    val subtitlesPreview: String,
    val sourceReference: String,
    val creatorStudentId: Long,
    val creatorUsername: String,
    val creatorDisplayName: String,
    val moderationStatusName: String = "PENDING_REVIEW",
    val baseLikeCount: Int = 0,
    val viewCount: Int = 0,
    val createdAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "reel_likes")
data class ReelLikeEntity(
    @PrimaryKey val reelId: String,
    val likedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "reel_bookmarks")
data class ReelBookmarkEntity(
    @PrimaryKey val reelId: String,
    val savedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "reel_reports")
data class ReelReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val reelId: String,
    val reason: String,
    val reportedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "blocked_creators")
data class BlockedCreatorEntity(
    @PrimaryKey val username: String,
    val blockedAtMillis: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "point_transactions",
    indices = [Index(value = ["referenceId"], unique = true)]
)
data class PointTransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val referenceId: String,
    val deltaPoints: Int,
    val description: String,
    val createdAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "reel_unlock_sessions")
data class ReelUnlockSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val reelId: String,
    val reelTitle: String,
    val pointsSpent: Int,
    val durationMinutes: Int,
    val unlockedAtMillis: Long,
    val expiresAtMillis: Long
)
