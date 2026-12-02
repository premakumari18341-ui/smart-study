package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SmartStudyDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertStudent(student: LocalStudentEntity): Long

    @Query("SELECT * FROM local_students WHERE LOWER(contact) = LOWER(:contact) LIMIT 1")
    suspend fun findStudentByContact(contact: String): LocalStudentEntity?

    @Query("SELECT * FROM local_students WHERE id = :id LIMIT 1")
    suspend fun findStudentById(id: Long): LocalStudentEntity?

    @Query("UPDATE local_students SET preferredLanguageName = :languageName, educationLevelId = :levelId WHERE id = :id")
    suspend fun updateStudentPreferences(id: Long, languageName: String, levelId: String)

    @Query(
        """
        UPDATE local_students 
        SET fullName = :fullName,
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
}
