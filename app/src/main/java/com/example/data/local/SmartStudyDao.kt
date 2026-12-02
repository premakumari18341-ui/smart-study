package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface SmartStudyDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertStudent(student: LocalStudentEntity): Long

    @Query("SELECT * FROM local_students WHERE LOWER(contact) = LOWER(:contact) LIMIT 1")
    suspend fun findStudentByContact(contact: String): LocalStudentEntity?

    @Query("SELECT * FROM local_students WHERE LOWER(username) = LOWER(:username) AND id != :excludeId LIMIT 1")
    suspend fun findOtherStudentByUsername(username: String, excludeId: Long): LocalStudentEntity?

    @Query("SELECT * FROM local_students WHERE id = :id LIMIT 1")
    suspend fun findStudentById(id: Long): LocalStudentEntity?

    @Query("UPDATE local_students SET preferredLanguageName = :languageName, educationLevelId = :levelId WHERE id = :id")
    suspend fun updateStudentPreferences(id: Long, languageName: String, levelId: String)

    @Query(
        """
        UPDATE local_students 
        SET fullName = :fullName,
            displayName = :displayName,
            username = :username,
            profilePhotoUri = :profilePhotoUri,
            avatarPresetId = :avatarPresetId,
            bio = :bio,
            showClassAndInterests = :showClassAndInterests,
            profileVisibilityName = :profileVisibilityName,
            storyVisibilityName = :storyVisibilityName,
            allowStoryViewCounts = :allowStoryViewCounts,
            educationLevelId = :levelId,
            state = :state,
            district = :district,
            preferredLanguageName = :languageName,
            subjectsCsv = :subjectsCsv,
            examInterestsCsv = :examInterestsCsv,
            availableDeviceName = :deviceName
        WHERE id = :id
        """
    )
    suspend fun updateStudentProfile(
        id: Long,
        fullName: String,
        displayName: String,
        username: String,
        profilePhotoUri: String?,
        avatarPresetId: String,
        bio: String,
        showClassAndInterests: Boolean,
        profileVisibilityName: String,
        storyVisibilityName: String,
        allowStoryViewCounts: Boolean,
        levelId: String,
        state: String,
        district: String,
        languageName: String,
        subjectsCsv: String,
        examInterestsCsv: String,
        deviceName: String
    )

    @Query("SELECT noteId FROM note_bookmarks")
    fun observeBookmarkedNoteIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addBookmark(entity: NoteBookmarkEntity)

    @Query("DELETE FROM note_bookmarks WHERE noteId = :noteId")
    suspend fun removeBookmark(noteId: String)

    @Query("SELECT noteId FROM recent_notes ORDER BY openedAt DESC LIMIT 10")
    fun observeRecentNoteIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRecentNote(entity: RecentNoteEntity)

    @Query("SELECT chapterId FROM chapter_completions")
    fun observeCompletedChapterIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markChapterCompleted(entity: ChapterCompletionEntity)

    @Query("DELETE FROM chapter_completions WHERE chapterId = :chapterId")
    suspend fun markChapterIncomplete(chapterId: String)

    @Query("SELECT chapterId FROM recent_chapters ORDER BY openedAt DESC LIMIT 10")
    fun observeRecentChapterIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRecentChapter(entity: RecentChapterEntity)

    @Query("SELECT * FROM study_tasks ORDER BY isCompleted ASC, createdAt DESC")
    fun observeStudyTasks(): Flow<List<StudyTaskEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudyTask(task: StudyTaskEntity): Long

    @Query(
        """
        UPDATE study_tasks
        SET title = :title,
            subject = :subject,
            chapterTitle = :chapterTitle,
            goalTypeName = :goalTypeName,
            scheduledSlot = :scheduledSlot,
            durationMinutes = :durationMinutes,
            isDemoSeed = 0
        WHERE id = :taskId
        """
    )
    suspend fun updateStudyTaskDetails(
        taskId: Long,
        title: String,
        subject: String,
        chapterTitle: String,
        goalTypeName: String,
        scheduledSlot: String,
        durationMinutes: Int
    )

    @Query("UPDATE study_tasks SET isCompleted = :completed WHERE id = :taskId")
    suspend fun updateStudyTaskCompletion(taskId: Long, completed: Boolean)

    @Query("DELETE FROM study_tasks WHERE id = :taskId")
    suspend fun deleteStudyTask(taskId: Long)

    @Query("SELECT COUNT(*) FROM study_tasks")
    suspend fun countStudyTasks(): Int

    @Query("SELECT * FROM uploaded_chapters ORDER BY createdAt DESC")
    fun observeUploadedChapters(): Flow<List<UploadedChapterEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUploadedChapter(chapter: UploadedChapterEntity)

    @Query("DELETE FROM uploaded_chapters WHERE id = :chapterId")
    suspend fun deleteUploadedChapter(chapterId: String)

    @Query("SELECT * FROM earned_test_points")
    fun observeEarnedTestPoints(): Flow<List<EarnedTestPointEntity>>

    @Query("SELECT * FROM earned_test_points WHERE chapterId = :chapterId LIMIT 1")
    suspend fun getEarnedPointsForChapter(chapterId: String): EarnedTestPointEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertEarnedTestPointIfAbsent(entity: EarnedTestPointEntity): Long

    // --- STORIES ---
    @Query("SELECT * FROM student_stories ORDER BY createdAtMillis DESC")
    fun observeAllStories(): Flow<List<StoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStory(story: StoryEntity)

    @Query("DELETE FROM student_stories WHERE id = :storyId")
    suspend fun deleteStory(storyId: String)

    @Query("DELETE FROM student_stories WHERE expiresAtMillis <= :nowMillis")
    suspend fun deleteExpiredStories(nowMillis: Long)

    @Query("UPDATE student_stories SET viewCount = viewCount + 1 WHERE id = :storyId")
    suspend fun incrementStoryViewCount(storyId: String)

    @Query("SELECT storyId FROM story_likes")
    fun observeLikedStoryIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertStoryLike(like: StoryLikeEntity): Long

    @Query("DELETE FROM story_likes WHERE storyId = :storyId")
    suspend fun deleteStoryLike(storyId: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStoryReport(report: StoryReportEntity)

    // --- REELS & MODERATION ---
    @Query("SELECT * FROM submitted_reels ORDER BY createdAtMillis DESC")
    fun observeSubmittedReels(): Flow<List<SubmittedReelEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubmittedReel(reel: SubmittedReelEntity)

    @Query("UPDATE submitted_reels SET moderationStatusName = :statusName WHERE id = :reelId")
    suspend fun updateSubmittedReelStatus(reelId: String, statusName: String)

    @Query("DELETE FROM submitted_reels WHERE id = :reelId")
    suspend fun deleteSubmittedReel(reelId: String)

    @Query("SELECT reelId FROM reel_likes")
    fun observeLikedReelIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertReelLike(like: ReelLikeEntity): Long

    @Query("DELETE FROM reel_likes WHERE reelId = :reelId")
    suspend fun deleteReelLike(reelId: String)

    @Query("SELECT reelId FROM reel_bookmarks")
    fun observeBookmarkedReelIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReelBookmark(bookmark: ReelBookmarkEntity)

    @Query("DELETE FROM reel_bookmarks WHERE reelId = :reelId")
    suspend fun deleteReelBookmark(reelId: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReelReport(report: ReelReportEntity)

    @Query("SELECT username FROM blocked_creators")
    fun observeBlockedCreators(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBlockedCreator(entity: BlockedCreatorEntity)

    @Query("DELETE FROM blocked_creators WHERE username = :username")
    suspend fun removeBlockedCreator(username: String)

    // --- POINT LEDGER & 10-MIN REEL UNLOCK SESSIONS ---
    @Query("SELECT * FROM point_transactions ORDER BY createdAtMillis DESC")
    fun observePointTransactions(): Flow<List<PointTransactionEntity>>

    @Query("SELECT COALESCE(SUM(deltaPoints), 0) FROM point_transactions")
    suspend fun getCurrentQuizPointBalance(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPointTransactionIfUnique(tx: PointTransactionEntity): Long

    @Query("SELECT * FROM reel_unlock_sessions ORDER BY unlockedAtMillis DESC")
    fun observeReelUnlockSessions(): Flow<List<ReelUnlockSessionEntity>>

    @Query("SELECT * FROM reel_unlock_sessions WHERE reelId = :reelId AND expiresAtMillis > :nowMillis LIMIT 1")
    suspend fun findActiveReelUnlockSession(reelId: String, nowMillis: Long): ReelUnlockSessionEntity?

    @Transaction
    suspend fun trySpendPointsToUnlockReel(
        reelId: String,
        reelTitle: String,
        pointCost: Int,
        durationMinutes: Int,
        nowMillis: Long
    ): UnlockTransactionOutcome {
        val existingActive = findActiveReelUnlockSession(reelId, nowMillis)
        if (existingActive != null) {
            return UnlockTransactionOutcome.ALREADY_ACTIVE
        }
        val balance = getCurrentQuizPointBalance()
        if (balance < pointCost) {
            return UnlockTransactionOutcome.INSUFFICIENT_POINTS
        }
        val txRef = "unlock_${reelId}_${nowMillis}"
        val insertedTx = insertPointTransactionIfUnique(
            PointTransactionEntity(
                referenceId = txRef,
                deltaPoints = -pointCost,
                description = "Unlocked reel \"$reelTitle\" for $durationMinutes min",
                createdAtMillis = nowMillis
            )
        )
        if (insertedTx == -1L) {
            return UnlockTransactionOutcome.FAILED
        }
        val expiresAt = nowMillis + durationMinutes * 60_000L
        insertReelUnlockSession(
            ReelUnlockSessionEntity(
                reelId = reelId,
                reelTitle = reelTitle,
                pointsSpent = pointCost,
                durationMinutes = durationMinutes,
                unlockedAtMillis = nowMillis,
                expiresAtMillis = expiresAt
            )
        )
        return UnlockTransactionOutcome.SUCCESS
    }

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReelUnlockSession(session: ReelUnlockSessionEntity)

    // --- CLEAR LOCAL PROGRESS ---
    @Query("DELETE FROM note_bookmarks")
    suspend fun clearBookmarks()

    @Query("DELETE FROM recent_notes")
    suspend fun clearRecentNotes()

    @Query("DELETE FROM chapter_completions")
    suspend fun clearCompletions()

    @Query("DELETE FROM recent_chapters")
    suspend fun clearRecentChapters()

    @Query("DELETE FROM study_tasks")
    suspend fun clearStudyTasks()

    @Query("DELETE FROM earned_test_points")
    suspend fun clearEarnedPoints()

    @Query("DELETE FROM point_transactions")
    suspend fun clearPointTransactions()

    @Query("DELETE FROM reel_unlock_sessions")
    suspend fun clearReelUnlockSessions()
}

enum class UnlockTransactionOutcome {
    SUCCESS,
    ALREADY_ACTIVE,
    INSUFFICIENT_POINTS,
    FAILED
}
